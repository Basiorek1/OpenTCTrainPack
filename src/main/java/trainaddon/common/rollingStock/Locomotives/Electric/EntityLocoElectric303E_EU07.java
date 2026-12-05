package trainaddon.common.rollingStock.Locomotives.Electric;

import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import train.client.render.register.TrainRenderRecord;
import train.common.Traincraft;
import train.common.api.ElectricTrain;
import train.common.api.SpeedHandler;
import train.common.library.sounds.SoundRecord;
import train.common.seats.SeatDefinition;
import train.common.seats.SeatRole;
import trainaddon.client.render.locomotive.electric.Model303E;
import trainaddon.common.library.Info;

public class EntityLocoElectric303E_EU07 extends ElectricTrain {

    public static final SoundRecord Sound = new SoundRecord(EntityLocoElectric303E_EU07.class,
            Info.modID + ":303e_horn", 0.8F,
            Info.modID + ":303e_run", 0.4F, 50,
            Info.modID + ":303e_idle", 0.3F, 50,
            false, " ", 0);

    @Override
    public SoundRecord getSoundRecord() { return Sound; }

    // folder z teksturami
    private static final String TEX_DIR = "textures/trains/Locomotives/Electric/303E_/";

    // {nazwa w grze, nazwa pliku w folderze 303E_ bez .png}
    // kazda linijka = 1 malowanie (Skin16, Skin17, ...)
    // NOWE DOPISUJ TYLKO NA KONCU
    private static final String[][] TEXTURES = {
            {"PKP Cargo 1",           "303E_EU07_PKPC"},
            {"PKP Cargo 1 TV",        "303E_EU07_PKPC_TV"},
            {"PKP Cargo 1 ZEZ",       "303E_EU07_PKPC_ZEZ"},
            {"PKP Cargo 2",           "303E_EU07_PKPC2"},
            {"PKP Cargo 2 TV",        "303E_EU07_PKPC2_TV"},
            {"PKP Cargo 2 ZEZ",       "303E_EU07_PKPC2_ZEZ"},
            {"PKP Intercity 1",       "303E_EU07_PKPIC1"},
            {"PKP Intercity 1 Olkol", "303E_EU07_PKPIC1_Olkol"},
            {"PKP Intercity 1 TV",    "303E_EU07_PKPIC1_TV"},
            {"PKP Intercity 1 ZEZ",   "303E_EU07_PKPIC1_ZEZ"},
            {"PKP Intercity 2",       "303E_EU07_PKPIC2"},
            {"PKP Intercity 2 Olkol", "303E_EU07_PKPIC2_Olkol"},
            {"PKP Intercity 2 TV",    "303E_EU07_PKPIC2_TV"},
            {"PKP Intercity 2 ZEZ",   "303E_EU07_PKPIC2_ZEZ"},
            {"PKP Intercity 3",       "303E_EU07_PKPIC3"},
            {"PKP Intercity 3 Olkol", "303E_EU07_PKPIC3_Olkol"},
            {"PKP Intercity 3 TV",    "303E_EU07_PKPIC3_TV"},
            {"PKP Intercity 3 ZEZ",   "303E_EU07_PKPIC3_ZEZ"},
            {"PKP Intercity 4",       "303E_EU07_PKPIC4"},
            {"PKP Intercity 4 Olkol", "303E_EU07_PKPIC4_Olkol"},
            {"PKP Intercity 4 TV",    "303E_EU07_PKPIC4_TV"},
            {"PKP Intercity 4 ZEZ",   "303E_EU07_PKPIC4_ZEZ"},
            {"Captrain",              "303E_EU07_CAPTRAIN"},
            {"Ecco Rail",             "303E_EU07_ECCO"},
            {"LTG Cargo",             "303E_EU07_LTG"},
            {"SKPL",                  "303E_EU07_SKPL"},
            {"SP Cargo",              "303E_EU07_SPCARGO"},
            {"SP Cargo ZEZ",          "303E_EU07_SPCARGO_ZEZ"},
            {"SSKL",                  "303E_EU07_SSKL"},
    };

    // lista skinow do rejestracji: Skin16, Skin17, ... (tworzy sie sama)
    public static final String[] SKINS = new String[TEXTURES.length];
    static {
        for (int i = 0; i < SKINS.length; i++) {
            SKINS[i] = "Skin" + (16 + i);
        }
    }

    public EntityLocoElectric303E_EU07(World world) {
        super(world);
        setupTextureDescription();
    }

    // kolejnosc = kolejnosc SKINS
    public void setupTextureDescription() {
        for (int i = 0; i < TEXTURES.length; i++) {
            InsertTexture(i, TEXTURES[i][0]);
        }
    }

    // limit vmax takze w ukrotnieniu
    @Override
    public void limitSpeedOnTCRail() {
        super.limitSpeedOnTCRail();
        if (canBePulled) {
            float max = SpeedHandler.handleSpeed(getMaxSpeed(), maxSpeed, this);
            double v = Math.sqrt(motionX * motionX + motionZ * motionZ);
            if (v > max) {
                motionX *= max / v;
                motionZ *= max / v;
            }
        }
    }

    // miejsca: (id, wzdluz, wysokosc, w bok, rola, kabina)
    // 0 = koniec od strony wozka-hitboxa, -4.3 = koniec od strony glownego hitboxa (setBogieLocoPosition(-4.3))
    // dwie kabiny - maszynista wybiera miejsce w menu siedzen (R / przycisk Seats)
    @Override
    protected SeatDefinition[] getSeatDefinitions() {
        return new SeatDefinition[] {
                new SeatDefinition("driver_a", -4.0F, 0.15F, 0.0F, SeatRole.DRIVER, "cab_a"),
                new SeatDefinition("driver_b", -0.3F, 0.15F, 0.0F, SeatRole.DRIVER, "cab_b")
        };
    }

    @Override
    public String transportCountry() { return "PL"; }

    @Override
    public String getInventoryName() { return "PKP 303E EU07"; }

    @Override
    public float getOptimalDistance(EntityMinecart cart) { return 0.4F; }

    @Override
    public void onRenderInsertRecord() {
        Traincraft.traincraftRegistry.RegisterRollingStockModel(new TrainRenderRecord(Info.modID,
                EntityLocoElectric303E_EU07.class, new Model303E(),
                "303E_",
                new float[]{-1.65F, 0.14F, 0F},
                new float[]{0F, 180F, 180F},
                null) {
            @Override
            public ResourceLocation getTextureFile(String colorAsString) {
                String s = colorAsString == null ? "" : colorAsString.toLowerCase();
                int skin = 16;
                if (s.startsWith("skin")) {
                    try {
                        skin = Integer.parseInt(s.substring(4));
                    } catch (NumberFormatException ignored) { }
                } else if (s.equals("empty")) {
                    skin = 100;   // FoxTC zamienia Skin100 na "Empty"
                } else if (s.equals("full")) {
                    skin = 101;   // FoxTC zamienia Skin101 na "Full"
                }
                int index = skin - 16;
                if (index < 0 || index >= TEXTURES.length) index = 0;

                return new ResourceLocation(Info.modID, TEX_DIR + TEXTURES[index][1] + ".png");
            }
        });
    }
}