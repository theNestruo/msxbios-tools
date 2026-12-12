package com.github.thenestruo.msx.msxbiostools.fields;

import com.github.thenestruo.msx.msxbiostools.support.MsxBiosViewer;
import com.github.thenestruo.msx.msxbiostools.support.Patcher;
import com.github.thenestruo.msx.msxbiostools.utils.Msx;

public class CountryCharacterSet extends MsxBiosViewer implements Patcher {

	public static final CountryCharacterSet INSTANCE = new CountryCharacterSet();

	public static final String KEY = "charset";
	public static final String PATCH_HELP = "Patch character set: 0 (Jap), 1 (Int), 2 (Kor)";

	@Override
	public String getKey() {
		return KEY;
	}

	@Override
	public String getHeader() {
		return "Character set";
	}

	@Override
	public String getValue(byte[] bios) {

		final byte msxid1 = bios[Msx.MSXID1];
		return    (msxid1 & (byte) 0x0f) == (byte) 0x00 ? "Jap charset"
				: (msxid1 & (byte) 0x0f) == (byte) 0x01 ? "Int charset"
				: (msxid1 & (byte) 0x0f) == (byte) 0x02 ? "Kor charset"
				: "unknown charset (%02x)".formatted(msxid1 & (byte) 0x0f);
	}

	@Override
	public void patchValue(final byte[] bios, final String newValue) {

		switch (newValue) {
		case "0":
			bios[Msx.MSXID1] = (byte) (bios[Msx.MSXID1] & 0x0f | 0x00);
			return;

		case "1":
			bios[Msx.MSXID1] = (byte) (bios[Msx.MSXID1] & 0x0f | 0x01);
			return;

		case "2":
			bios[Msx.MSXID1] = (byte) (bios[Msx.MSXID1] & 0x0f | 0x02);
			return;

		default:
			throw new IllegalArgumentException("Invalid charset value: " + newValue);
		}
	}
}
