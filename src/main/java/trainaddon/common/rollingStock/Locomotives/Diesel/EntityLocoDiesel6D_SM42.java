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
import trainaddon.client.render.locomotive.diseal.Model6D;
import trainaddon.common.library.Info;

import java.util.ArrayList;

public class EntityLocoDiesel6D_SM42 extends DieselTrain {

    // klakson, jazda, postoj - na razie dzwieki z FoxTC
    public static final SoundRecord Sound = new SoundRecord(EntityLocoDiesel6D_SM42.class,
            "tc:chme3_horn", 0.8F,
            "tc:chme3_run", 0.6F, 20,
            "tc:chme3_idle", 0.5F, 20,
            false, " ", 0);

    @Override
    public SoundRecord getSoundRecord() { return Sound; }

    public EntityLocoDiesel6D_SM42(World world) {
        super(world, Traincraft.traincraftRegistry.getTrainRecord(EntityLocoDiesel6D_SM42.class).getTankCapacity(),
                LiquidManager.dieselFilter());
        setupTextureDescription();
    }

    // kolejnosc = kolejnosc skinow w rejestracji: Skin16, Skin17, ...
    public void setupTextureDescription() {
        InsertTexture(0, "SM42-907");   // Skin16
    }

    // miejsca: (id, wzdluz, wysokosc, w bok, rola, kabina)
    // 0 = koniec od strony wozka-hitboxa, -3.4 = koniec od strony glownego hitboxa
    // SM42 ma jedna kabine w srodku z dwoma pulpitami - zmiana miejsca: R / przycisk Seats
    @Override
    protected SeatDefinition[] getSeatDefinitions() {
        return new SeatDefinition[] {
                new SeatDefinition("driver_a", -0.9F, 0.15F, 0.3F, SeatRole.DRIVER, "cab_a"),
                new SeatDefinition("driver_b", -0.2F, 0.15F, -0.3F, SeatRole.DRIVER, "cab_b")
        };
    }

    @Override
    public String transportCountry() { return "PL"; }

    @Override
    public String getInventoryName() { return "PKP 6D SM42"; }

    // odstep przy sprzeganiu (od skrajnych hitboxow)
    @Override
    public float getOptimalDistance(EntityMinecart cart) { return 0.4F; }

    @Override
    public void onRenderInsertRecord() {
        Traincraft.traincraftRegistry.RegisterRollingStockModel(new TrainRenderRecord(Info.modID,
                EntityLocoDiesel6D_SM42.class, new Model6D(),
                "6D_",
                new float[]{-2.23F, 0.14F, 0F},   // -1.7 (polowa rozstawu hitboxow) - 0.53 (model nie jest wysrodkowany)
                new float[]{0F, 180F, 180F},
                null,
                "smoke",
                new ArrayList<double[]>() {{
                    add(new double[]{2.26D, 1.4D, 0.0D});   // wydech na dachu: (wzdluz, wysokosc, bok)
                }},
                null, null, 5, 0) {
            @Override
            public ResourceLocation getTextureFile(String colorAsString) {
                String texturePath = "";
                switch (colorAsString.toLowerCase()) {
                    case "skin16":
                        texturePath = "textures/trains/Locomotives/Diesel/6D_/6D_SM42-907";
                        break;
                }
                texturePath += ".png";
                return new ResourceLocation(Info.modID, texturePath);
            }
        });
    }
}
