package trainaddon.common.rollingStock.Wagons.Passenger;

import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import train.client.render.register.TrainRenderRecord;
import train.common.Traincraft;
import train.common.api.AbstractPassengerCar;
import train.common.seats.SeatDefinition;
import train.common.seats.SeatRole;
import trainaddon.client.render.rollingstock.passenger.ModelBdhpumn;
import trainaddon.common.library.Info;

public class EntityPassengerBdhpumn extends AbstractPassengerCar {

    private static final String TEX_DIR = "textures/trains/Wagons/Passenger/Bdhpumn_/";

    // {nazwa malowania w grze, nazwa pliku .png bez rozszerzenia}
    // kazda linijka = 1 malowanie (Skin16, Skin17, ...)
    // NOWE DOPISUJ TYLKO NA KONCU
    private static final String[][] TEXTURES = {
            {"PKP", "Bdhpumn_PKP"},          // Skin16
            {"PKP - koniec składu", "Bdhpumn_PKP_koniec"},   // Skin17
            {"Przewozy Regionalne", "Bdhpumn_PREG"},         // Skin18
            {"Przewozy Regionalne - koniec składu", "Bdhpumn_PREG_koniec"},  // Skin19
    };

    // lista skinow do rejestracji: Skin16, Skin17, ... (tworzy sie sama)
    public static final String[] SKINS = new String[TEXTURES.length];
    static {
        for (int i = 0; i < SKINS.length; i++) {
            SKINS[i] = "Skin" + (16 + i);
        }
    }

    public EntityPassengerBdhpumn(World world) {
        super(world);
        setupTextureDescription();
    }

    // kolejnosc = kolejnosc SKINS
    public void setupTextureDescription() {
        for (int i = 0; i < TEXTURES.length; i++) {
            InsertTexture(i, TEXTURES[i][0]);
        }
    }

    // miejsca: (id, wzdluz wagonu, wysokosc, w bok, rola)
    // jak w 111A: w bok ma odwrocony znak (model obrocony 180 st.)
    // dolny pokład: wysokosc -0.26, gorny pokład: wysokosc 0.68
    @Override
    protected SeatDefinition[] getSeatDefinitions() {
        return new SeatDefinition[] {
                // dolny poklad, strona A
                new SeatDefinition("dol_a1", -1.41F, -0.26F,  0.44F, SeatRole.PASSENGER),
                new SeatDefinition("dol_a2", -0.84F, -0.26F,  0.44F, SeatRole.PASSENGER),
                new SeatDefinition("dol_a3", -0.47F, -0.26F,  0.44F, SeatRole.PASSENGER),
                new SeatDefinition("dol_a4",  0.03F, -0.26F,  0.44F, SeatRole.PASSENGER),
                new SeatDefinition("dol_a5",  0.41F, -0.26F,  0.44F, SeatRole.PASSENGER),
                new SeatDefinition("dol_a6",  0.91F, -0.26F,  0.44F, SeatRole.PASSENGER),
                new SeatDefinition("dol_a7",  1.53F, -0.26F,  0.44F, SeatRole.PASSENGER),
                // dolny poklad, strona B
                new SeatDefinition("dol_b1", -1.41F, -0.26F, -0.44F, SeatRole.PASSENGER),
                new SeatDefinition("dol_b2", -0.91F, -0.26F, -0.44F, SeatRole.PASSENGER),
                new SeatDefinition("dol_b3", -0.47F, -0.26F, -0.44F, SeatRole.PASSENGER),
                new SeatDefinition("dol_b4",  0.03F, -0.26F, -0.44F, SeatRole.PASSENGER),
                new SeatDefinition("dol_b5",  0.47F, -0.26F, -0.44F, SeatRole.PASSENGER),
                new SeatDefinition("dol_b6",  0.97F, -0.26F, -0.44F, SeatRole.PASSENGER),
                new SeatDefinition("dol_b7",  1.53F, -0.26F, -0.44F, SeatRole.PASSENGER),
                // gorny poklad, strona A
                new SeatDefinition("gora_a1", -1.72F, 0.68F,  0.31F, SeatRole.PASSENGER),
                new SeatDefinition("gora_a2", -1.22F, 0.68F,  0.31F, SeatRole.PASSENGER),
                new SeatDefinition("gora_a3", -0.84F, 0.68F,  0.31F, SeatRole.PASSENGER),
                new SeatDefinition("gora_a4", -0.34F, 0.68F,  0.31F, SeatRole.PASSENGER),
                new SeatDefinition("gora_a5",  0.03F, 0.68F,  0.31F, SeatRole.PASSENGER),
                new SeatDefinition("gora_a6",  0.53F, 0.68F,  0.31F, SeatRole.PASSENGER),
                new SeatDefinition("gora_a7",  0.91F, 0.68F,  0.31F, SeatRole.PASSENGER),
                new SeatDefinition("gora_a8",  1.41F, 0.68F,  0.31F, SeatRole.PASSENGER),
                new SeatDefinition("gora_a9",  1.97F, 0.68F,  0.31F, SeatRole.PASSENGER),
                // gorny poklad, strona B
                new SeatDefinition("gora_b1", -1.72F, 0.68F, -0.31F, SeatRole.PASSENGER),
                new SeatDefinition("gora_b2", -1.22F, 0.68F, -0.31F, SeatRole.PASSENGER),
                new SeatDefinition("gora_b3", -0.84F, 0.68F, -0.31F, SeatRole.PASSENGER),
                new SeatDefinition("gora_b4", -0.34F, 0.68F, -0.31F, SeatRole.PASSENGER),
                new SeatDefinition("gora_b5",  0.03F, 0.68F, -0.31F, SeatRole.PASSENGER),
                new SeatDefinition("gora_b6",  0.53F, 0.68F, -0.31F, SeatRole.PASSENGER),
                new SeatDefinition("gora_b7",  0.91F, 0.68F, -0.31F, SeatRole.PASSENGER),
                new SeatDefinition("gora_b8",  1.41F, 0.68F, -0.31F, SeatRole.PASSENGER),
                new SeatDefinition("gora_b9",  1.97F, 0.68F, -0.31F, SeatRole.PASSENGER)
        };
    }

    @Override
    public String transportCountry() { return "PL"; }

    // odstep przy sprzegu = ok. polowa dlugosci wagonu ze zderzakami
    @Override
    public float getOptimalDistance(EntityMinecart cart) {
        if (cart instanceof train.common.api.Locomotive) {
            return 5.2F;   // przy lokomotywie (sprawdzone z EP09)
        }
        return 4.95F;      // przy wagonach (np. 111A)
    }

    @Override
    public void onRenderInsertRecord() {
        Traincraft.traincraftRegistry.RegisterRollingStockModel(new TrainRenderRecord(Info.modID,
                EntityPassengerBdhpumn.class, new ModelBdhpumn(),
                "Bdhpumn_",
                new float[]{0F, 0.14F, 0F},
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
