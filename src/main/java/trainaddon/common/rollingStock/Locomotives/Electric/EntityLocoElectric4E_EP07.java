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
import trainaddon.client.render.locomotive.electric.Model4E;
import trainaddon.common.library.Info;

public class EntityLocoElectric4E_EP07 extends ElectricTrain {

    public static final SoundRecord Sound = new SoundRecord(EntityLocoElectric4E_EP07.class,
            Info.modID + ":4e_horn", 0.8F,
            Info.modID + ":4e_run", 0.4F, 50,
            Info.modID + ":4e_idle", 0.3F, 50,
            false, " ", 0);

    @Override
    public SoundRecord getSoundRecord() { return Sound; }

    // folder z teksturami
    private static final String TEX_DIR = "textures/trains/Locomotives/Electric/4E_/";

    // {nazwa w grze, nazwa pliku w folderze 4E_ bez .png}
    // kazda linijka = 1 malowanie (Skin16, Skin17, ...)
    // NOWE DOPISUJ TYLKO NA KONCU
    private static final String[][] TEXTURES = {
            {"EP07-201", "4E_EP07-201"},
            {"EP07-174 2016", "4E_EP07-174_16"},
            {"PKP Denaturat", "4E_EP07_Denaturat"},
            {"PKP Denaturat ZEZ", "4E_EP07_Denaturat_ZEZ"},
            {"PKP Intercity 1", "4E_EP07_PKPIC1"},
            {"PKP Intercity 1 Pomarańczowy pas", "4E_EP07_PKPIC1_Pom"},
            {"PKP Intercity 1 ZEZ", "4E_EP07_PKPIC1_ZEZ"},
            {"PKP Intercity 1 TV", "4E_EP07_PKPIC1TV"},
            {"PKP Intercity 2", "4E_EP07_PKPIC2"},
            {"PKP Intercity 2 ZEZ", "4E_EP07_PKPIC2_ZEZ"},
            {"PKP Intercity 2 TV", "4E_EP07_PKPIC2TV"},
            {"PKP Intercity 3", "4E_EP07_PKPIC3"},
            {"PKP Intercity 3 ZEZ", "4E_EP07_PKPIC3_ZEZ"},
            {"PKP Intercity 3 TV", "4E_EP07_PKPIC3TV"},
            {"PKP Intercity 4", "4E_EP07_PKPIC4"},
            {"PKP Intercity 4 ZEZ", "4E_EP07_PKPIC4_ZEZ"},
            {"PKP Intercity 4 TV", "4E_EP07_PKPIC4TV"},
            {"SSKL ZEZ", "4E_EP07_SSKL_ZEZ"},
    };

    // lista skinow do rejestracji: Skin16, Skin17, ... (tworzy sie sama)
    public static final String[] SKINS = new String[TEXTURES.length];
    static {
        for (int i = 0; i < SKINS.length; i++) {
            SKINS[i] = "Skin" + (16 + i);
        }
    }

    public EntityLocoElectric4E_EP07(World world) {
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
    // 0 = koniec od strony wozka-hitboxa, -4.3 = koniec od strony glownego hitboxa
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
    public String getInventoryName() { return "PKP 4E EP07"; }

    @Override
    public float getOptimalDistance(EntityMinecart cart) { return 0.4F; }

    @Override
    public void onRenderInsertRecord() {
        Traincraft.traincraftRegistry.RegisterRollingStockModel(new TrainRenderRecord(Info.modID,
                EntityLocoElectric4E_EP07.class, new Model4E(),
                "4E_",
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