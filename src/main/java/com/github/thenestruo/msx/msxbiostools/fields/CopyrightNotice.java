package com.github.thenestruo.msx.msxbiostools.fields;

import java.util.Arrays;

import com.github.thenestruo.msx.msxbiostools.support.MsxBiosViewer;
import com.github.thenestruo.msx.msxbiostools.support.Patcher;

/**
 * Copyright
 */
public class CopyrightNotice extends MsxBiosViewer implements Patcher {

	public static final CopyrightNotice INSTANCE = new CopyrightNotice();

	public static final String KEY = "copyright";
	public static final String PATCH_HELP = "Copyright notice";

	private static final int BASE_ADDRESS = 0x7efd;
	private static final int LENGTH = 27;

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
		for (int i = 0; i < LENGTH; i++) {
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
		for (int i = 0, j = BASE_ADDRESS; i < LENGTH; i++, j++) {
			bios[j] = newBytes[i];
		}
	}

	private byte[] parseValue(final String value) {

		final int n = value.length();
		final byte[] bytes = new byte[LENGTH];
		Arrays.fill(bytes, (byte) 0x20);

		for (int i = 0, j = 0; i < n && j < LENGTH; i++) {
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
        }
        return bytes;
	}
}
