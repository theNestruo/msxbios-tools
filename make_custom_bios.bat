@ECHO OFF

SETLOCAL

SET INPUT_JP_FILE=./bios/reference/National_CF_3000.rom

SET FONT_SC0_INT=./charset/custom/SCREEN0-INT.bin
SET FONT_SC0_JAP=./charset/custom/SCREEN0-JAP.bin
SET FONT_SC1_JAP=./charset/custom/SCREEN1-JAP.bin
SET FONT_SONY_SERIF_JAP=./charset/SonyHitBit/hb-f1ii_firmware3.rom.000014DB.bin
SET FONT_SONY_BROADWAY_JAP=./charset/SonyHitBit/hb-11_firmware_2.rom.00003000.bin

SET KEY_VALUE_SC0=color[20][0]load[22]cas:[22][0]bload[22]cas:[22][0]cload[0]run[d][0]color 15,4,4[d][0]run[22]cas:[22][d][0]bload[22]cas:[22],r[d][0]cload[d][0][c]run[d]
SET KEY_VALUE_SC1=color[20][0]load[22]cas:[22][0]bload[22]cas:[22][0]cload[0]run[d][0]color 15,4,7[d][0]run[22]cas:[22][d][0]bload[22]cas:[22],r[d][0]cload[d][0][c]run[d]
SET COPYRIGHT_VALUE=[28]c[29][20]1983[2d]2026[20]by[20]Microsoft

SET OUTPUT_PATH=./bios/custom/
mkdir .\bios\custom\

@REM National CF-3000 BIOS
@REM + dev-friendly
@REM + custom font
java -jar target\msxbiostools.jar patch ^
    %INPUT_JP_FILE% ^
	%OUTPUT_PATH%BIOS_custom_JP.rom ^
    --font=%FONT_SC1_JAP% ^
    --delay=1 ^
    --KEY="%KEY_VALUE_SC1%"

@REM Sony HB-11 BIOS
@REM + dev-friendly
@REM + Sony Serif font
java -jar target\msxbiostools.jar patch ^
    ./bios/reference/Sony_HB_11.rom ^
	%OUTPUT_PATH%BIOS_JP_Sony_HB_11_serif.rom ^
	--delay=1 --KEY="%KEY_VALUE_SC1%" ^
    --font=%FONT_SONY_SERIF_JAP%

@REM ... + Sony Broadway font
java -jar target\msxbiostools.jar patch ^
    %OUTPUT_PATH%BIOS_JP_Sony_HB_11_serif.rom ^
	%OUTPUT_PATH%BIOS_JP_Sony_HB_11_broadway.rom ^
    --font=%FONT_SONY_BROADWAY_JAP%

@REM Sony HB-20P BIOS
@REM + dev-friendly
@REM + Sony Serif font
java -jar target\msxbiostools.jar patch ^
    ./bios/reference/Sony_HB_20P.rom ^
	%OUTPUT_PATH%BIOS_ES_Sony_HB_20P_serif.rom ^
	--delay=1 --KEY="%KEY_VALUE_SC1%" ^
	--font=%FONT_SONY_SERIF_JAP%

@REM ... + Sony Broadway font
java -jar target\msxbiostools.jar patch ^
    %OUTPUT_PATH%BIOS_ES_Sony_HB_20P_serif.rom ^
    %OUTPUT_PATH%BIOS_ES_Sony_HB_20P_broadway.rom ^
	--font=%FONT_SONY_BROADWAY_JAP%

@REM Reference BIOS (National CF-3000)
@REM + JAP to INT
@REM + dev-friendly
@REM + custom font (JAP)
java -jar target\msxbiostools.jar patch ^
    %INPUT_JP_FILE% ^
    %OUTPUT_PATH%BIOS_custom_INT_60Hz_SC1_kanas.rom ^
    --BASIC=1 --charset=1 ^
    --delay=1 --KEY="%KEY_VALUE_SC1%" --copyright="%COPYRIGHT_VALUE%" ^
    --font=%FONT_SC1_JAP%

@REM ... + SCREEN 0
java -jar target\msxbiostools.jar patch ^
    %OUTPUT_PATH%BIOS_custom_INT_60Hz_SC1_kanas.rom ^
	%OUTPUT_PATH%BIOS_custom_INT_60Hz_SC0_kanas.rom ^
	--SCREEN=0 --KEY="%KEY_VALUE_SC0%" ^
	--font=%FONT_SC0_JAP%

@REM ... + custom font (INT)
java -jar target\msxbiostools.jar patch ^
    %OUTPUT_PATH%BIOS_custom_INT_60Hz_SC0_kanas.rom ^
    %OUTPUT_PATH%BIOS_custom_INT_60Hz_SC0.rom ^
	--font=%FONT_SC0_INT%

@REM ... + 50Hz
java -jar target\msxbiostools.jar patch ^
    %OUTPUT_PATH%BIOS_custom_INT_60Hz_SC1_kanas.rom ^
	%OUTPUT_PATH%BIOS_custom_INT_50Hz_SC1_kanas.rom ^
	--frequency=50

java -jar target\msxbiostools.jar patch ^
    %OUTPUT_PATH%BIOS_custom_INT_60Hz_SC0_kanas.rom ^
	%OUTPUT_PATH%BIOS_custom_INT_50Hz_SC0_kanas.rom ^
    --frequency=50

java -jar target\msxbiostools.jar patch ^
    %OUTPUT_PATH%BIOS_custom_INT_60Hz_SC0.rom ^
	%OUTPUT_PATH%BIOS_custom_INT_50Hz_SC0.rom ^
    --frequency=50
