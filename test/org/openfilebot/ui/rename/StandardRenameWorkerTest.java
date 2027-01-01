package org.openfilebot.ui.rename;

import static java.util.Arrays.*;
import static org.junit.Assert.*;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;

import org.openfilebot.StandardRenameAction;
import org.openfilebot.ui.rename.RenameAction.StandardRenameWorker;

public class StandardRenameWorkerTest {

	@Rule
	public TemporaryFolder folder = new TemporaryFolder();

	private final List<String> messages = new ArrayList<String>();
	private final List<String> progress = new ArrayList<String>();

	private Map<File, File> rename(int... sizes) throws Exception {
		Map<File, File> renameMap = new LinkedHashMap<File, File>();
		for (int i = 0; i < sizes.length; i++) {
			File file = folder.newFile("a" + i);
			Files.write(file.toPath(), new byte[sizes[i]]);
			renameMap.put(file, new File("b" + i));
		}

		Map<File, File> renameLog = new LinkedHashMap<File, File>();
		new StandardRenameWorker(renameMap, renameLog, StandardRenameAction.MOVE).call(messages::add, (done, total) -> progress.add(done + "/" + total), () -> false);

		for (int i = 0; i < sizes.length; i++) {
			assertFalse(new File(folder.getRoot(), "a" + i).exists());
			assertEquals(sizes[i], new File(folder.getRoot(), "b" + i).length());
		}
		assertEquals(renameMap, renameLog);
		return renameLog;
	}

	@Test
	public void progressIsWeightedByFileSize() throws Exception {
		rename(10, 30, 60);
		assertEquals(asList("1 of 3: a0", "2 of 3: a1", "3 of 3: a2"), messages);
		assertEquals(asList("10/100", "40/100", "100/100"), progress);
	}

	@Test
	public void emptyFiles() throws Exception {
		rename(0, 0);
		assertEquals(asList("1 of 2: a0", "2 of 2: a1"), messages);
		assertEquals(asList(), progress);
	}

}
