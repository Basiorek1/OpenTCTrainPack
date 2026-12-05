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
import trainaddon.client.render.locomotive.diseal.Model754;
import trainaddon.common.library.Info;

import java.util.ArrayList;

public class EntityLocoDiesel754 extends DieselTrain {

    // klakson, jazda, postoj - na razie dzwieki z FoxTC
    public static final SoundRecord Sound = new SoundRecord(EntityLocoDiesel754.class,
            "tc:chme3_horn", 0.8F,
            "tc:chme3_run", 0.6F, 20,
            "tc:chme3_idle", 0.5F, 20,
            false, " ", 0);

    @Override
    public SoundRecord getSoundRecord() { return Sound; }

    public EntityLocoDiesel754(World world) {
        super(world, Traincraft.traincraftRegistry.getTrainRecord(EntityLocoDiesel754.class).getTankCapacity(),
                LiquidManager.dieselFilter());
        setupTextureDescription();
    }

    // kolejnosc = kolejnosc skinow w rejestracji: Skin16, Skin17, ...
    public void setupTextureDescription() {
        InsertTexture(0, "ČD");   // Skin16
    }

    // miejsca: (id, wzdluz, wysokosc, w bok, rola, kabina)
    // 0 = koniec od strony wozka-hitboxa, -4.5 = koniec od strony glownego hitboxa (setBogieLocoPosition(-4.5))
    // dwie kabiny - maszynista wybiera miejsce w menu siedzen (R / przycisk Seats)
    @Override
    protected SeatDefinition[] getSeatDefinitions() {
        return new SeatDefinition[] {
                new SeatDefinition("driver_a", -4.2F, 0.15F, 0.0F, SeatRole.DRIVER, "cab_a"),
                new SeatDefinition("driver_b", -0.3F, 0.15F, 0.0F, SeatRole.DRIVER, "cab_b")
        };
    }

    @Override
    public String transportCountry() { return "CZ"; }

    @Override
    public String getInventoryName() { return "ČD 754"; }

    // odstep przy sprzeganiu (od skrajnych hitboxow)
    @Override
    public float getOptimalDistance(EntityMinecart cart) { return 0.4F; }

    @Override
    public void onRenderInsertRecord() {
        Traincraft.traincraftRegistry.RegisterRollingStockModel(new TrainRenderRecord(Info.modID,
                EntityLocoDiesel754.class, new Model754(),
                "754_",
                new float[]{-2.2F, 0.14F, 0F},
                new float[]{0F, 0F, 180F},
                null,
                "smoke",
                new ArrayList<double[]>() {{
                    add(new double[]{1.6D, 1.3D, 0.0D});   // wydech: (wzdluz, wysokosc, bok)
                }},
                null, null, 5, 0) {
            @Override
            public ResourceLocation getTextureFile(String colorAsString) {
                String texturePath = "";
                switch (colorAsString.toLowerCase()) {
                    case "skin16":
                        texturePath = "textures/trains/Locomotives/Diesel/754_/754_CD";
                        break;
                }
                texturePath += ".png";
                return new ResourceLocation(Info.modID, texturePath);
            }
        });
    }
}