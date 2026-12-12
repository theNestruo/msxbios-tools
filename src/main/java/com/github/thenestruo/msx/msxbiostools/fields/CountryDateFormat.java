package com.github.thenestruo.msx.msxbiostools.fields;

import com.github.thenestruo.msx.msxbiostools.support.MsxBiosViewer;
import com.github.thenestruo.msx.msxbiostools.support.Patcher;
import com.github.thenestruo.msx.msxbiostools.utils.Msx;

public class CountryDateFormat extends MsxBiosViewer implements Patcher {

	public static final CountryDateFormat INSTANCE = new CountryDateFormat();

	public static final String KEY = "dateformat";
	public static final String PATCH_HELP = "Patch date format: 0 (Y-M-D), 1 (M-D-Y), 2 (D-M-Y)";

	@Override
	public String getKey() {
		return KEY;
	}

	@Override
	public String getHeader() {
		return "Date format";
	}

	@Override
	public String getPatchHelp() {
		return PATCH_HELP;
	}

	@Override
	public String getValue(byte[] bios) {

		final byte msxid1 = bios[Msx.MSXID1];
		return    (msxid1 & (byte) 0x70) == (byte) 0x00 ? "Y-M-D"
				: (msxid1 & (byte) 0x70) == (byte) 0x10 ? "M-D-Y"
				: (msxid1 & (byte) 0x70) == (byte) 0x20 ? "D-M-Y"
				: "unknown dateformat (%02x)".formatted(msxid1 & (byte) 0x70);
	}

	@Override
	public void patchValue(final byte[] bios, final String newValue) {

		switch (newValue) {
		case "0":
			bios[Msx.MSXID1] = (byte) (bios[Msx.MSXID1] & 0xf0 | 0x00);
			return;

		case "1":
			bios[Msx.MSXID1] = (byte) (bios[Msx.MSXID1] & 0xf0 | 0x10);
			return;

		case "2":
			bios[Msx.MSXID1] = (byte) (bios[Msx.MSXID1] & 0xf0 | 0x20);
			return;

		default:
			throw new IllegalArgumentException("Invalid dateformat value: " + newValue);
		}
	}
}
