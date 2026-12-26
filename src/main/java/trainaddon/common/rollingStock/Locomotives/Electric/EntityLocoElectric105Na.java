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
import trainaddon.client.render.locomotive.electric.Model105Na;
import trainaddon.common.library.Info;

public class EntityLocoElectric105Na extends ElectricTrain {

    // dzwonek/klakson, jazda, postoj - na razie dzwieki z FoxTC
    public static final SoundRecord Sound = new SoundRecord(EntityLocoElectric105Na.class,
            "tc:eu07_horn", 0.8F,
            "tc:vl10_idle", 0.2F, 50,
            "tc:vl10_idle", 0.2F, 50,
            false, " ", 0);

    @Override
    public SoundRecord getSoundRecord() { return Sound; }

    public EntityLocoElectric105Na(World world) {
        super(world);
        setupTextureDescription();
    }

    // folder z teksturami
    private static final String TEX_DIR = "textures/trains/Locomotives/Electric/105Na_/";

    // {nazwa w grze, nazwa pliku w folderze 105Na bez .png}
    // kazda linijka = 1 malowanie (Skin16, Skin17, ...)
    // NOWE DOPISUJ TYLKO NA KONCU
    private static final String[][] TEXTURES = {
            {"Warszawa", "105Na_Warszawa"},
            {"Elbląg",   "105Na_Elblag"},
            {"Gdańsk",   "105Na_Gdansk"},
            {"Kraków",   "105Na_Krakow"},
            {"Śląsk",   "105Na_Slask"},
            {"Wrocław 1",   "105Na_Wroclaw1"},
            {"Wrocław 2",   "105Na_Wroclaw2"},
            {"Szczecin 1",   "105Na_Szczecin1"},
            {"Szczecin 2",   "105Na_Szczecin2"},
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

    // miejsca: (id, wzdluz pojazdu, wysokosc, w bok, rola)
    // hitboxy stoja nad czopami wozkow: 0 = wozek-hitbox, -3.7 = glowny hitbox
    // WYMAGA w rejestracji: .setBogieLocoPosition(-3.7)
    @Override
    protected SeatDefinition[] getSeatDefinitions() {
        return new SeatDefinition[] {
                new SeatDefinition("driver",      -5.15F, -0.25F,  0.0F, SeatRole.DRIVER),
                new SeatDefinition("passenger_1", -3.35F, -0.25F,  0.3F, SeatRole.PASSENGER),
                new SeatDefinition("passenger_2", -3.35F, -0.25F, -0.3F, SeatRole.PASSENGER),
                new SeatDefinition("passenger_3", -1.55F, -0.25F,  0.3F, SeatRole.PASSENGER),
                new SeatDefinition("passenger_4", -1.55F, -0.25F, -0.3F, SeatRole.PASSENGER),
                new SeatDefinition("passenger_5",  0.25F, -0.25F,  0.3F, SeatRole.PASSENGER),
                new SeatDefinition("passenger_6",  0.25F, -0.25F, -0.3F, SeatRole.PASSENGER)
        };
    }

    @Override
    public String transportCountry() { return "PL"; }

    @Override
    public String getInventoryName() { return "Konstal 105Na"; }

    // odstep przy sprzeganiu: hitboxy sa ok. 1.75 bloku od czola, wiec 0.4 + 1.75
    @Override
    public float getOptimalDistance(EntityMinecart cart) { return 2.15F; }

    // zasieg sprzegania palikiem (domyslnie optimal + 2.4) - wiekszy, zeby dwa 105Na sie lapaly
    @Override
    public float getLinkageDistance(EntityMinecart cart) { return 6.0F; }

    // vmax dziala tez w ukrotnieniu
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

    @Override
    public void onRenderInsertRecord() {
        Traincraft.traincraftRegistry.RegisterRollingStockModel(new TrainRenderRecord(Info.modID,
                EntityLocoElectric105Na.class, new Model105Na(),
                "105Na_",
                new float[]{-1.85F, 0.14F, 0F},   // polowa rozstawu czopow (3.7 / 2)
                new float[]{0F, 0F, 180F},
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