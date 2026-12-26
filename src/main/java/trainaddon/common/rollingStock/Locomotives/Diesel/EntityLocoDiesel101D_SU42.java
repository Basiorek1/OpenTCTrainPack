package trainaddon.common.rollingStock.Locomotives.Diesel;

import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import train.client.render.register.TrainRenderRecord;
import train.common.Traincraft;
import train.common.api.DieselTrain;
import train.common.api.LiquidManager;
import train.common.library.sounds.SoundRecord;
import train.common.seats.SeatDefinition;
import train.common.seats.SeatRole;
import trainaddon.client.render.locomotive.diseal.Model101D;
import trainaddon.common.library.Info;

import java.util.ArrayList;

public class EntityLocoDiesel101D_SU42 extends DieselTrain {

    // klakson, jazda, postoj - na razie dzwieki z FoxTC
    public static final SoundRecord Sound = new SoundRecord(EntityLocoDiesel101D_SU42.class,
            "tc:chme3_horn", 0.8F,
            "tc:chme3_run", 0.6F, 20,
            "tc:chme3_idle", 0.5F, 20,
            false, " ", 0);

    @Override
    public SoundRecord getSoundRecord() { return Sound; }

    public EntityLocoDiesel101D_SU42(World world) {
        super(world, Traincraft.traincraftRegistry.getTrainRecord(EntityLocoDiesel101D_SU42.class).getTankCapacity(),
                LiquidManager.dieselFilter());
        setupTextureDescription();
    }

    // folder z teksturami
    private static final String TEX_DIR = "textures/trains/Locomotives/Diesel/101D_/";

    // {nazwa w grze, nazwa pliku w folderze 101D_ bez .png}
    // kazda linijka = 1 malowanie (Skin16, Skin17, ...)
    // NOWE DOPISUJ TYLKO NA KONCU
    private static final String[][] TEXTURES = {
            {"SU42-518", "101D_SU42-518"},
    };

    // lista skinow do rejestracji: Skin16, Skin17, ... (tworzy sie sama)
    public static final String[] SKINS = new String[TEXTURES.length];
    static {
        for (int i = 0; i < SKINS.length; i++) {
            SKINS[i] = "Skin" + (16 + i);
        }
    }

    // kolejnosc = kolejnosc SKINS
    public void setupTextureDescription() {
        for (int i = 0; i < TEXTURES.length; i++) {
            InsertTexture(i, TEXTURES[i][0]);
        }
    }

    // miejsca: (id, wzdluz, wysokosc, w bok, rola)
    // w SU42 (jak SM42) os jest odwrocona: bardziej na minusie = blizej krotkiej maski
    // maszynista na prawym fotelu w kabinie
    @Override
    protected SeatDefinition[] getSeatDefinitions() {
        return new SeatDefinition[] {
                new SeatDefinition("driver", -2.9F, 0.25F, -0.3F, SeatRole.DRIVER)
        };
    }

    @Override
    public String transportCountry() { return "PL"; }

    @Override
    public String getInventoryName() { return "PKP 101D SU42"; }

    // odstep przy sprzeganiu (od skrajnych hitboxow)
    @Override
    public float getOptimalDistance(EntityMinecart cart) { return 1.35F; }

    @Override
    public void onRenderInsertRecord() {
        Traincraft.traincraftRegistry.RegisterRollingStockModel(new TrainRenderRecord(Info.modID,
                EntityLocoDiesel101D_SU42.class, new Model101D(),
                "101D_",
                new float[]{-2.23F, 0.14F, 0F},   // -1.7 (polowa rozstawu hitboxow) - 0.53 (model nie jest wysrodkowany)
                new float[]{0F, 180F, 180F},
                null,
                "smoke",
                new ArrayList<double[]>() {{
                    add(new double[]{1.14D, 1.4D, 0.0D});   // wydech przy kabinie: (wzdluz, wysokosc, bok)
                }},
                null, null, 5, 0) {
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
