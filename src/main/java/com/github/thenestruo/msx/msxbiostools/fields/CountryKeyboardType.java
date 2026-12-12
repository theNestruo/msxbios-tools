package com.github.thenestruo.msx.msxbiostools.fields;

import com.github.thenestruo.msx.msxbiostools.support.MsxBiosViewer;
import com.github.thenestruo.msx.msxbiostools.support.Patcher;
import com.github.thenestruo.msx.msxbiostools.utils.Msx;

public class CountryKeyboardType extends MsxBiosViewer implements Patcher {

	public static final CountryKeyboardType INSTANCE = new CountryKeyboardType();

	public static final String KEY = "keyboard";
	public static final String PATCH_HELP = "Patch keyboard type: 0 (Jap), 1 (Int), 2 (Fre), 3 (UK), 4 (Ger), 5 (Rus), 6 (Spa), 7 (Swe)";

	@Override
	public String getKey() {
		return KEY;
	}

	@Override
	public String getHeader() {
		return "Keyboard type";
	}

	@Override
	public String getValue(byte[] bios) {

		final byte msxid2 = bios[Msx.MSXID2];
		return    (msxid2 & (byte) 0x0f) == (byte) 0x00 ? "Jap keyboard"
				: (msxid2 & (byte) 0x0f) == (byte) 0x01 ? "Int keyboard"
				: (msxid2 & (byte) 0x0f) == (byte) 0x02 ? "Fre keyboard"
				: (msxid2 & (byte) 0x0f) == (byte) 0x03 ? "UK keyboard"
				: (msxid2 & (byte) 0x0f) == (byte) 0x04 ? "Ger keyboard"
				: (msxid2 & (byte) 0x0f) == (byte) 0x05 ? "Rus keyboard"
				: (msxid2 & (byte) 0x0f) == (byte) 0x06 ? "Spa keyboard"
				: (msxid2 & (byte) 0x0f) == (byte) 0x07 ? "Swe keyboard"
				: "unknown keyboard (%02x)".formatted(msxid2 & (byte) 0x0f);
	}

	@Override
	public void patchValue(final byte[] bios, final String newValue) {

		switch (newValue) {
		case "0":
			bios[Msx.MSXID2] = (byte) (bios[Msx.MSXID2] & 0x0f | 0x00);
			return;

		case "1":
			bios[Msx.MSXID2] = (byte) (bios[Msx.MSXID2] & 0x0f | 0x01);
			return;

		case "2":
			bios[Msx.MSXID2] = (byte) (bios[Msx.MSXID2] & 0x0f | 0x02);
			return;

		case "3":
			bios[Msx.MSXID2] = (byte) (bios[Msx.MSXID2] & 0x0f | 0x03);
			return;

		case "4":
			bios[Msx.MSXID2] = (byte) (bios[Msx.MSXID2] & 0x0f | 0x04);
			return;

		case "5":
			bios[Msx.MSXID2] = (byte) (bios[Msx.MSXID2] & 0x0f | 0x05);
			return;

		case "6":
			bios[Msx.MSXID2] = (byte) (bios[Msx.MSXID2] & 0x0f | 0x06);
			return;

		case "7":
			bios[Msx.MSXID2] = (byte) (bios[Msx.MSXID2] & 0x0f | 0x07);
			return;

		default:
			throw new IllegalArgumentException("Invalid keyboard value: " + newValue);
		}
	}
}
