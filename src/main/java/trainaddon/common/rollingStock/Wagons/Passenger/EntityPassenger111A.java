package trainaddon.common.rollingStock.Wagons.Passenger;

import net.minecraft.entity.item.EntityMinecart;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import train.client.render.register.TrainRenderRecord;
import train.common.Traincraft;
import train.common.api.AbstractPassengerCar;
import train.common.seats.SeatDefinition;
import train.common.seats.SeatRole;
import trainaddon.client.render.rollingstock.passenger.Model111A;
import trainaddon.common.library.Info;

/**
 * Wagon pasazerski 111A - jedno entity na srodku (jak EN57s / wagony ICE).
 */
public class EntityPassenger111A extends AbstractPassengerCar {

    private static final String TEX_DIR = "textures/trains/Wagons/Passenger/111A_/";

    // {nazwa malowania w grze, nazwa pliku .png bez rozszerzenia}
    // kazda linijka = 1 malowanie (Skin16, Skin17, ...)
    // NOWE DOPISUJ TYLKO NA KONCU
    private static final String[][] TEXTURES = {
            {"PKP Intercity", "111A-PKPIC1"},
            {"PKP Intercity - koniec składu", "111A-PKPIC1-Koniec"},
            {"PKP Zielone", "111A-Zielony1"},
            {"PKP Zielone - koniec składu", "111A-Zielony1-Koniec"},
            {"PKP Intercity MOD", "111A-PKPICMOD"},
            {"PKP Intercity MOD - koniec składu", "111A-PKPICMOD-Koniec"},
            {"PKP Zielone MOD", "111A-ZielonyMOD"},
            {"PKP Zielone MOD - koniec składu", "111A-ZielonyMOD-Koniec"},
            {"PKP Oliwkowe 1", "111A-Oliwkowy1"},
            {"PKP Oliwkowe 1 - koniec składu", "111A-Oliwkowy1-Koniec"},
            {"PKP Oliwkowe 2", "111A-Oliwkowy2"},
            {"PKP Oliwkowe 2 - koniec składu", "111A-Oliwkowy2-Koniec"},
            {"SSKL | RMF FM", "111A-RMF"},
            {"SSKL | RMF FM - koniec składu", "111A-RMF-Koniec"},
            {"MO [FIKCJA]", "111A-MO"},
            {"MO [FIKCJA] - koniec składu", "111A-MO-Koniec"},
    };

    // lista skinow do rejestracji: Skin16, Skin17, ... (tworzy sie sama)
    public static final String[] SKINS = new String[TEXTURES.length];
    static {
        for (int i = 0; i < SKINS.length; i++) {
            SKINS[i] = "Skin" + (16 + i);
        }
    }

    public EntityPassenger111A(World world) {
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
    // jedno entity: 0 = srodek wagonu, po jednym miejscu na kazdy z 9 przedzialow
    // w bok: -0.2 = srodek przedzialu (model obrocony 180 st., os odwrocona)
    // wysokosc: -0.25 = glowa na wysokosci luster
    @Override
    protected SeatDefinition[] getSeatDefinitions() {
        return new SeatDefinition[] {
                new SeatDefinition("przedzial_1", -2.8F, -0.18F, -0.2F, SeatRole.PASSENGER),
                new SeatDefinition("przedzial_2", -2.1F, -0.18F, -0.2F, SeatRole.PASSENGER),
                new SeatDefinition("przedzial_3", -1.4F, -0.18F, -0.2F, SeatRole.PASSENGER),
                new SeatDefinition("przedzial_4", -0.7F, -0.18F, -0.2F, SeatRole.PASSENGER),
                new SeatDefinition("przedzial_5",  0.0F, -0.18F, -0.2F, SeatRole.PASSENGER),
                new SeatDefinition("przedzial_6",  0.7F, -0.18F, -0.2F, SeatRole.PASSENGER),
                new SeatDefinition("przedzial_7",  1.4F, -0.18F, -0.2F, SeatRole.PASSENGER),
                new SeatDefinition("przedzial_8",  2.1F, -0.18F, -0.2F, SeatRole.PASSENGER),
                new SeatDefinition("przedzial_9",  2.8F, -0.18F, -0.2F, SeatRole.PASSENGER)
        };
    }

    @Override
    public String transportCountry() { return "PL"; }

    // odstep przy sprzegu = ok. polowa dlugosci wagonu (od zderzaka do srodka)
    @Override
    public float getOptimalDistance(EntityMinecart cart) { return 4.25F; }

    @Override
    public void onRenderInsertRecord() {
        Traincraft.traincraftRegistry.RegisterRollingStockModel(new TrainRenderRecord(Info.modID,
                EntityPassenger111A.class, new Model111A(),
                "111A_",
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