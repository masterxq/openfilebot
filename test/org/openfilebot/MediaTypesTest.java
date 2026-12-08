package org.openfilebot;

import static java.util.Collections.*;
import static org.junit.Assert.*;
import static org.openfilebot.MediaTypes.*;

import java.io.File;
import java.util.Locale;

import org.junit.Test;

import org.openfilebot.media.AutoDetection;

public class MediaTypesTest {

	@Test
	public void audiobookIsAudio() {
		assertTrue(AUDIO_FILES.accept(new File("book.m4b")));
		assertTrue(AUDIO_FILES.accept(new File("BOOK.M4B")));
		assertFalse(VIDEO_FILES.accept(new File("book.m4b")));
		assertEquals("audio/mp4", getMediaType("m4b"));
	}

	@Test
	public void existingAudioAndVideoTypes() {
		assertTrue(AUDIO_FILES.accept(new File("song.mp3")));
		assertTrue(AUDIO_FILES.accept(new File("song.m4a")));
		assertTrue(AUDIO_FILES.accept(new File("song.flac")));
		assertFalse(VIDEO_FILES.accept(new File("song.m4a")));
		assertTrue(VIDEO_FILES.accept(new File("movie.mp4")));
		assertTrue(VIDEO_FILES.accept(new File("movie.m4v")));
		assertFalse(AUDIO_FILES.accept(new File("movie.m4v")));
	}

	@Test
	public void autoDetectionTreatsAudiobookAsMusic() {
		File book = new File("audiobooks/Pride and Prejudice.m4b");
		AutoDetection detection = new AutoDetection(singleton(book), false, Locale.ENGLISH);

		assertTrue(detection.isMusic(book));
	}

}
