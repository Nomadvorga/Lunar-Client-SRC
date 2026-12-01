/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  lombok.Generated
 */
package com.moonsworth.lunar.client.util;

import com.google.common.collect.ImmutableList;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.ORROHCOIIRHIHRRRICICIHOOCIOIRO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.client.util.HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO;
import java.io.File;
import java.lang.reflect.Type;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import lombok.Generated;

public class COIRICIRIIORIRCORHOHICHOHHHRHO {
    final static public String CORRHRORRHOCIICCHHOCRRIHRCRCCC = System.getProperty("os.name");
    final static public String RCRCOCIHCCICHICROHICIIOIOHOORC = System.getProperty("os.version");
    final static public String CHHRRIHHCIHRCRIIOHIORRRRHRCIRR = HRRHHHIIHHOCIRCHHIHIOIRIIRCRCO.firstNonNull(System.getenv("PROCESSOR_ARCHITECTURE"), System.getProperty("os.arch"));
    final static public boolean ROICCHCIICCCCRRIHCIHHHRHOIIIHC = Objects.equals(System.getProperty("java.awt.headless"), "true");
    final static public long IIRHIOHOCIIRRCOOHIORCOOIRHICRH = System.currentTimeMillis();
    final static public Path ICHOOOCCHHRORHOROIRRRCOHCCCCOO = Paths.get(System.getProperty("lunar.dataDir", System.getProperty("user.home") + File.separator + ".lunarclient"), new String[0]);
    final static public Path IHHIRHROHIOOCOOHOCCHORHRIOCORH = ICHOOOCCHHRORHOROIRRRCOHCCCCOO.resolve("game-cache");
    final static public Path RHICHRRIRRCHOHOHRIIHHRCCOCIIOO = ICHOOOCCHHRORHOROIRRRCOHCCCCOO.resolve("launcher-cache");
    final static public Path OCHROIOIHOCCOORCOCHRHHHIROOOHC = ICHOOOCCHHRORHOROIRRRCOHCCCCOO.resolve("textures").resolve("assets").resolve("lunar");
    final static public Path RICRRHIIHIIIHICOHIOOOCHIIRHIIC = ICHOOOCCHHRORHOROIRRRCOHCCCCOO.resolve("jit").resolve("assets").resolve("lunar-jit");
    final static public Path OCCOCIOCCCCROROCRHCORRICHHCORR = ICHOOOCCHHRORHOROIRRRCOHCCCCOO.resolve("offline").resolve("multiver");
    final static public Path CRCRROIOICHICRRRHRRHRIRROCORHH = OCCOCIOCCCCROROCRHCORRICHHCORR.resolve("hypixel").resolve("skyblock");
    final static public Path CRHCOCOIHROCHHIOOHCOIOHCHHICIR = IHHIRHROHIOOCOOHOCCHORHRIOCORH.resolve("blog-post-images");
    final static public Path IOORIOOCORORRHHCHIHOHHRCICHRRR = IHHIRHROHIOOCOOHOCCHORHRIOCORH.resolve("avatar");
    final static public Path IIOHCICIOCIHRCIHROOORCCHHIIOCH = IHHIRHROHIOOCOOHOCCHORHRIOCORH.resolve("covers");
    final static public Path OCCHHHCHOCRCROIIIORRROOIHOCHCH = IHHIRHROHIOOCOOHOCCHORHRIOCORH.resolve("imgsrc");
    final static public String ICHIIROIIIOOROHCIIRROHRHHCOORC = "RpEJNT11YK7VjO07Z75cV8iEybS1DXSnhbsIeGP84Azp7xMsAY9oxcS7ZuVhMISv";
    final static public String HIHHCIOOROOCIOIHRICIIHROOIIIHR = "https://api.klipy.com/api/v1/RpEJNT11YK7VjO07Z75cV8iEybS1DXSnhbsIeGP84Azp7xMsAY9oxcS7ZuVhMISv/gifs";
    final static public int HOCRRCIHCCRHHORORIOICCCCROOCRO = 24;
    static public String RIIICHIRORRRIIIIHIOIOHCOOROHHO = "https://resourcepacks.gg";
    final static public Gson HHRIOCCICHIOHOHCRRCIOOCCHCOICI = new GsonBuilder().registerTypeAdapter((Type)((Object)CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class), new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO()).registerTypeAdapter((Type)((Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class), new com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO()).registerTypeAdapter((Type)((Object)LocalDate.class), new com.moonsworth.lunar.client.RCRCIRCCHIIHOCCRRICHICCCRHRHIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC()).create();
    final static public Gson IIHRHHIIIIIICIIHORICCRIHHIIRCC = new GsonBuilder().setPrettyPrinting().registerTypeAdapter((Type)((Object)CRRRHIIOROHIIOHRHHHRHOHIHCROHC.class), new OOCOIOIHCHOOHHROIHHRIRHIOCCOHO()).registerTypeAdapter((Type)((Object)CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.class), new com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO()).registerTypeAdapter((Type)((Object)LocalDate.class), new com.moonsworth.lunar.client.RCRCIRCCHIIHOCCRRICHICCCRHRHIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC()).create();
    final static public Random OICRCOCICHHORHRCIRIIORCORRCIRI = ThreadLocalRandom.current();
    final static public File OCRCHRCCOHHRCHHHCHIORHRIHROHHI;
    final static public File RCRCHOHCRCIIROCRCIROORIHIOIIHR;
    private final static List<String> RCROCCCHIORIRHIIHHRORCRCRRHOCI;
    static public boolean IHHIHCHOCOCIHCOCOHRRRHRORHOOCI;
    static public boolean OCOIOIROIRCIHIOOIOCICCCROHIHCR;
    static public boolean CROIIORRHHRHRRICHHCIORICHCCHCO;
    static public boolean ROHRHIROIIHORCOHRRCOCORIRHICCI;
    static public String CIHIRHCOCHHCORRRHHHIRHROIOHHCH;

    public COIRICIRIIORIRCORHOHICHOHHHRHO() {
        super();
    }

    public static void bootstrap() {
    }

    @Generated
    public static List<String> CIRCIHHROHICCCHCIRHCOICRHOOORH() {
        return RCROCCCHIORIRHIIHHRORCRCRRHOCI;
    }

    static {
        RCROCCCHIORIRHIIHHRORCRCRRHOCI = ImmutableList.of((Object)"assets/lunar-jit/cosmetics/", (Object)"assets/lunar-jit/sprays/", (Object)"assets/lunar/jit_index", (Object)"assets/lunar/cosmetics.json", (Object)"assets/lunar/dev_cosmetics.json", (Object)"assets/lunar/sprays.json", (Object)"assets/lunar/jams", (Object)"assets/lunar/misc/", (Object)"assets/lunar/emotes/", (Object)"assets/lunar/sprays", (Object)"assets/lunar/particles/", (Object)"assets/lunar/badges", (Object[])new String[]{"assets/lunar/geckolib_cosmetics/", "assets/lunar/cosmetics/", "assets/lunar/dev_cosmetics/", "assets/lunar/icons/hypixel", "assets/lunar/icons/alerts", "assets/lunar/icons/features/appleskin_icons", "assets/lunar/textures/bedwars_height_limit", "assets/lunar/textures/bedwars_coloured_beds"});
        IHHIHCHOCOCIHCOCOHRRRHRORHOOCI = com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCOCCHHCIHIHCRIIIHHCOIRRHCHORC.equalsIgnoreCase("master");
        OCOIOIROIRCIHIOOIOCICCCROHIHCR = com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCOCCHHCIHIHCRIIIHHCOIRRHCHORC.equalsIgnoreCase("dev");
        CROIIORRHHRHRRICHHCIORICHCCHCO = com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.HCOCCHHCIHIHCRIIIHHCOIRRHCHORC.equalsIgnoreCase("beta");
        ROHRHIROIIHORCOHRRCOCORIRHICCI = !com.moonsworth.lunar.client.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.RIOHICOHHCOICORRHIRICCOOCIICHC || !IHHIHCHOCOCIHCOCOHRRRHRORHOOCI;
        CIHIRHCOCHHCORRRHHHIRHROIOHHCH = "https://medal.tv/lunar";
        Path path = ICHOOOCCHHRORHOROIRRRCOHCCCCOO.resolve("settings");
        OCRCHRCCOHHRCHHHCHIORHRIHROHHI = path.resolve("game").toFile();
        RCRCHOHCRCIIROCRCIROORIHIOIIHR = path.resolve("game-backup").toFile();
    }
}

