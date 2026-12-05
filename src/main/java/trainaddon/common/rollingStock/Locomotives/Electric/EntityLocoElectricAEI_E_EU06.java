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

public class EntityLocoElectricAEI_E_EU06 extends ElectricTrain {

    public static final SoundRecord Sound = new SoundRecord(EntityLocoElectricAEI_E_EU06.class,
            Info.modID + ":4e_horn", 0.8F,
            Info.modID + ":4e_run", 0.4F, 50,
            Info.modID + ":4e_idle", 0.3F, 50,
            false, " ", 0);

    @Override
    public SoundRecord getSoundRecord() { return Sound; }

    public EntityLocoElectricAEI_E_EU06(World world) {
        super(world);
        setupTextureDescription();
    }

    // kolejnosc = kolejnosc skinow w rejestracji: Skin16, Skin17, ...
    public void setupTextureDescription() {
        InsertTexture(0, "EU06 PKP Oliwkowe");   // Skin16
        InsertTexture(1, "EU06 PKP Szpinak");
        InsertTexture(2, "EU06 PKP Zielone");
        InsertTexture(3, "EU06 PKP Żółte czoło");
        InsertTexture(4, "EU06 PKP Żółte czoło 2");
        InsertTexture(5, "EU06 PKP Żółte czoło 3");
        InsertTexture(6, "EU06 PKP Żółte czoło 4");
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
    public String transportCountry() { return "UK"; }

    @Override
    public String getInventoryName() { return "PKP AEI E EU06"; }

    @Override
    public float getOptimalDistance(EntityMinecart cart) { return 0.4F; }

    @Override
    public void onRenderInsertRecord() {
        Traincraft.traincraftRegistry.RegisterRollingStockModel(new TrainRenderRecord(Info.modID,
                EntityLocoElectricAEI_E_EU06.class, new Model4E(),
                "4E_",
                new float[]{-1.65F, 0.14F, 0F},
                new float[]{0F, 180F, 180F},
                null) {
            @Override
            public ResourceLocation getTextureFile(String colorAsString) {
                String texturePath = "";
                switch (colorAsString.toLowerCase()) {
                    case "skin16":
                        texturePath = "textures/trains/Locomotives/Electric/4E_/EU06_Oliwkowe";
                        break;
                    case "skin17":
                        texturePath = "textures/trains/Locomotives/Electric/4E_/EU06_Szpinak";
                        break;
                    case "skin18":
                        texturePath = "textures/trains/Locomotives/Electric/4E_/EU06_Zielone";
                        break;
                    case "skin19":
                        texturePath = "textures/trains/Locomotives/Electric/4E_/EU06_Zolte_Czolo";
                        break;
                    case "skin20":
                        texturePath = "textures/trains/Locomotives/Electric/4E_/EU06_Zolte_Czolo_2";
                        break;
                    case "skin21":
                        texturePath = "textures/trains/Locomotives/Electric/4E_/EU06_Zolte_Czolo_3";
                        break;
                    case "skin22":
                        texturePath = "textures/trains/Locomotives/Electric/4E_/EU06_Zolte_Czolo_4";
                        break;
                }
                texturePath += ".png";
                return new ResourceLocation(Info.modID, texturePath);
            }
        });
    }
}