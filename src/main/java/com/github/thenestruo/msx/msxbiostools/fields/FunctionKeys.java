package com.github.thenestruo.msx.msxbiostools.fields;

import java.util.Arrays;

import com.github.thenestruo.msx.msxbiostools.support.MsxBiosViewer;
import com.github.thenestruo.msx.msxbiostools.support.Patcher;

/**
 * FunctionKeys
 */
public class FunctionKeys extends MsxBiosViewer implements Patcher {

	public static final FunctionKeys INSTANCE = new FunctionKeys();

	public static final String KEY = "KEY";
	public static final String PATCH_HELP = "Function keys";

	private static final int BASE_ADDRESS = 0x13A9;
	private static final int KEYS_COUNT = 10;
	private static final int KEY_LENGTH = 16;

	@Override
	public String getKey() {
		return KEY;
	}

	@Override
	public String getHeader() {
		return "Function keys";
	}

	@Override
	public String getPatchHelp() {
		return PATCH_HELP;
	}

	@Override
	public String getValue(byte[] bios) {

		final StringBuilder value = new StringBuilder();
		for (int i = 0; i < KEYS_COUNT * KEY_LENGTH; i++) {
			final byte c = bios[BASE_ADDRESS + i];
			if ((c >= 0x20) & (c < 0x7f)) {
				value.append((char) c);
			} else {
				value.append('[').append(Integer.toHexString((int) c)).append(']');
			}
		}
		return value.toString();
	}

	@Override
	public void patchValue(final byte[] bios, final String newValue) {

		final byte[] newBytes = this.parseValue(newValue);
		for (int i = 0, j = BASE_ADDRESS, n = newBytes.length; i < n; i++, j++) {
			bios[j] = newBytes[i];
		}
	}

	private byte[] parseValue(final String value) {

		final int n = value.length();
		final int m = KEYS_COUNT * KEY_LENGTH;
        final byte[] bytes = new byte[m];
		Arrays.fill(bytes, (byte) 0x00);

		for (int i = 0, j = 0; i < n && j < m; i++) {
            final char c = value.charAt(i);
			byte b = (byte) c;

            if (c == '[') {
                final int end = value.indexOf(']', i);
                if (end > i) {
                    b = (byte) Integer.parseInt(value.substring(i + 1, end), 16);
                    i = end;
                }
            }

			bytes[j++] = b;

			if (b == (byte) 0x00) {
				j = ((j / KEY_LENGTH) + 1) * KEY_LENGTH;
			}
        }
        return bytes;
	}
}
