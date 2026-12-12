package com.github.thenestruo.msx.msxbiostools.fields;

import com.github.thenestruo.msx.msxbiostools.support.MsxBiosViewer;
import com.github.thenestruo.msx.msxbiostools.support.Patcher;
import com.github.thenestruo.msx.msxbiostools.utils.Msx;

public class CountryBasicVersion extends MsxBiosViewer implements Patcher {

	public static final CountryBasicVersion INSTANCE = new CountryBasicVersion();

	public static final String KEY = "BASIC";
	public static final String PATCH_HELP = "Patch BASIC version: 0 (Jap), 1 (Int)";

	@Override
	public String getKey() {
		return KEY;
	}

	@Override
	public String getHeader() {
		return "BASIC version";
	}

	@Override
	public String getPatchHelp() {
		return PATCH_HELP;
	}

	@Override
	public String getValue(byte[] bios) {

		final byte msxid2 = bios[Msx.MSXID2];
		return    (msxid2 & (byte) 0xf0) == (byte) 0x00 ? "Jap BASIC"
				: (msxid2 & (byte) 0xf0) == (byte) 0x10 ? "Int BASIC"
				: "unknown BASIC (%02x)".formatted((byte) (msxid2 & (byte) 0xf0));
	}

	@Override
	public void patchValue(final byte[] bios, final String newValue) {

		switch (newValue) {
		case "0":
			bios[Msx.MSXID2] = (byte) (bios[Msx.MSXID2] & 0xf0 | 0x00);
			return;

		case "1":
			bios[Msx.MSXID2] = (byte) (bios[Msx.MSXID2] & 0xf0 | 0x10);
			return;

		default:
			throw new IllegalArgumentException("Invalid BASIC value: " + newValue);
		}
	}
}
