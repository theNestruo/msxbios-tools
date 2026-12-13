@ECHO ON

SETLOCAL

SET INPUT_JP_FILE=./bios/reference/National_CF_3000.rom

SET FONT_SC0_INT=./charset/custom/SCREEN0-INT.bin
SET FONT_SC0_JAP=./charset/custom/SCREEN0-JAP.bin
SET FONT_SC1_JAP=./charset/custom/SCREEN1-JAP.bin

SET KEY_VALUE_SC0=color[20][0]load[22]cas:[22][0]bload[22]cas:[22][0]cload[0]run[d][0]color 15,4,4[d][0]run[22]cas:[22][d][0]bload[22]cas:[22],r[d][0]cload[d][0][c]run[d]
SET KEY_VALUE_SC1=color[20][0]load[22]cas:[22][0]bload[22]cas:[22][0]cload[0]run[d][0]color 15,4,7[d][0]run[22]cas:[22][d][0]bload[22]cas:[22],r[d][0]cload[d][0][c]run[d]

SET OUTPUT_PATH=./bios/custom/
mkdir %OUTPUT_PATH%

@REM Custom dev-friendly JP BIOS
java -jar target\msxbiostools.jar patch %INPUT_JP_FILE% %OUTPUT_PATH%BIOS_custom_JP.rom 	--font=%FONT_SC1_JAP% --delay=1            --KEY="%KEY_VALUE_SC1%"
java -jar target\msxbiostools.jar patch %INPUT_JP_FILE% %OUTPUT_PATH%BIOS_custom_JP_SC0.rom --font=%FONT_SC0_JAP% --delay=1 --SCREEN=0 --KEY="%KEY_VALUE_SC0%"

@REM Custom dev-friendly INT BIOS
java -jar target\msxbiostools.jar patch %INPUT_JP_FILE% %OUTPUT_PATH%BIOS_custom_INT_50Hz_SC1_kanas.rom --frequency=50 --BASIC=1 --charset=1 --font=%FONT_SC1_JAP% --delay=1            --KEY="KEY_VALUE_SC1"
java -jar target\msxbiostools.jar patch %INPUT_JP_FILE% %OUTPUT_PATH%BIOS_custom_INT_50Hz_SC1.rom       --frequency=50 --BASIC=1 --charset=1 --font=%FONT_SC1_INT% --delay=1            --KEY="%KEY_VALUE_SC1%"
java -jar target\msxbiostools.jar patch %INPUT_JP_FILE% %OUTPUT_PATH%BIOS_custom_INT_50Hz.rom           --frequency=50 --BASIC=1 --charset=1 --font=%FONT_SC0_INT% --delay=1 --SCREEN=0 --KEY="%KEY_VALUE_SC0%"

@REM Custom dev-friendly INT/60Hz BIOS
java -jar target\msxbiostools.jar patch %INPUT_JP_FILE% %OUTPUT_PATH%BIOS_custom_INT_60Hz_SC1_kanas.rom --BASIC=1 --charset=1 --font=%FONT_SC1_JAP% --delay=1            --KEY="%KEY_VALUE_SC1%"
java -jar target\msxbiostools.jar patch %INPUT_JP_FILE% %OUTPUT_PATH%BIOS_custom_INT_60Hz_SC1.rom       --BASIC=1 --charset=1 --font=%FONT_SC1_INT% --delay=1            --KEY="%KEY_VALUE_SC1%"
java -jar target\msxbiostools.jar patch %INPUT_JP_FILE% %OUTPUT_PATH%BIOS_custom_INT_60Hz.rom           --BASIC=1 --charset=1 --font=%FONT_SC0_INT% --delay=1 --SCREEN=0 --KEY="%KEY_VALUE_SC0%"

@REM Sony HB-11 with Sony Serif & Sony Broadway fonts
java -jar target\msxbiostools.jar patch ./bios/reference/Sony_HB_11.rom  %OUTPUT_PATH%BIOS_JP_Sony_HB_11_serif.rom     --font=./charset/SonyHitBit/hb-f1ii_firmware3.rom.000014DB.bin
java -jar target\msxbiostools.jar patch ./bios/reference/Sony_HB_11.rom  %OUTPUT_PATH%BIOS_JP_Sony_HB_11_broadway.rom  --font=./charset/SonyHitBit/hb-11_firmware_2.rom.00003000.bin

@REM Sony HB-20P with Sony Serif & Sony Broadway fonts
java -jar target\msxbiostools.jar patch ./bios/reference/Sony_HB_20P.rom %OUTPUT_PATH%BIOS_ES_Sony_HB_20P_serif.rom    --font=./charset/SonyHitBit/hb-f1ii_firmware3.rom.000014DB.bin
java -jar target\msxbiostools.jar patch ./bios/reference/Sony_HB_20P.rom %OUTPUT_PATH%BIOS_ES_Sony_HB_20P_broadway.rom --font=./charset/SonyHitBit/hb-11_firmware_2.rom.00003000.bin
