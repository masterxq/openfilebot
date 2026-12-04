package org.openfilebot.mediainfo;

import com.sun.jna.IntegerType;
import com.sun.jna.Native;

/**
 * Native {@code size_t} (32 bit or 64 bit depending on the platform).
 *
 * Mapping {@code size_t} parameters to Java {@code int} is not safe: on Windows x64 the upper 32 bits of an {@code int} argument are zero-extended, so {@code -1} arrives as {@code 0x00000000FFFFFFFF} instead of {@code (size_t) -1}.
 */
public class SizeT extends IntegerType {

	public static final SizeT ZERO = new SizeT(0);

	/**
	 * {@code (size_t) -1}
	 */
	public static final SizeT MAX = new SizeT(-1);

	public SizeT() {
		this(0);
	}

	public SizeT(long value) {
		super(Native.SIZE_T_SIZE, value, true);
	}

}
