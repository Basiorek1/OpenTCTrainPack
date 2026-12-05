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
import trainaddon.client.render.locomotive.electric.Model104E_Wiadra_Polowki;
import trainaddon.common.library.Info;

public class EntityLocoElectric104E_Wiadra_Polowki extends ElectricTrain {
    public static final SoundRecord Sound = new SoundRecord(EntityLocoElectric104E_Wiadra_Polowki.class,
            Info.modID + ":104e_horn", 0.8F,
            Info.modID + ":104e_run", 0.4F, 50,
            Info.modID + ":104e_idle", 0.3F, 50,
            false, " ", 0);

    @Override
    public SoundRecord getSoundRecord() { return Sound; }

    public EntityLocoElectric104E_Wiadra_Polowki(World world) {
        super(world);
        setupTextureDescription();
    }

    public void setupTextureDescription() {
        InsertTexture(0, "PKP Rodzyn");
        InsertTexture(1, "SSKL");
        InsertTexture(2, "Railjet");
        InsertTexture(3, "SP Cargo");
        InsertTexture(4, "PKP Cargo");
    }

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
    // 0 = koniec od strony wozka-hitboxa, -4.6 = koniec od strony glownego hitboxa (SPRAWDZ swoja wartosc setBogieLocoPosition)
    // dwie kabiny - maszynista wybiera miejsce w menu siedzen (R / przycisk Seats)
    @Override
    protected SeatDefinition[] getSeatDefinitions() {
        return new SeatDefinition[] {
                new SeatDefinition("driver_a", -4.6F, 0.0F, 0.0F, SeatRole.DRIVER, "cab_a"),
                new SeatDefinition("driver_b", -0.3F, 0.0F, 0.0F, SeatRole.DRIVER, "cab_b")
        };
    }

    @Override
    public String transportCountry() { return "PL"; }

    @Override
    public String getInventoryName() { return "PKP 104E_Wiadra_Polowki"; }

    @Override
    public float getOptimalDistance(EntityMinecart cart) { return 0.5F; }

    @Override
    public void onRenderInsertRecord() {
        Traincraft.traincraftRegistry.RegisterRollingStockModel(new TrainRenderRecord(Info.modID,
                EntityLocoElectric104E_Wiadra_Polowki.class, new Model104E_Wiadra_Polowki(),
                "104E_Wiadra_Polowki_",
                new float[]{-2.3F, 0.14F, 0F},
                new float[]{0F, 180F, 180F},
                null) {
            @Override
            public ResourceLocation getTextureFile(String colorAsString) {
                String texturePath = "";
                switch (colorAsString.toLowerCase()) {
                    case "skin16":
                        texturePath = "textures/trains/Locomotives/Electric/104E_Wiadra_Polowki_/104E_Wiadra_Polowki_Rodzyn";
                        break;
                    case "skin17":
                        texturePath = "textures/trains/Locomotives/Electric/104E_Wiadra_Polowki_/104E_Wiadra_Polowki_SSKL";
                        break;
                    case "skin18":
                        texturePath = "textures/trains/Locomotives/Electric/104E_Wiadra_Polowki_/104E_Wiadra_Polowki_Railjet";
                        break;
                    case "skin19":
                        texturePath = "textures/trains/Locomotives/Electric/104E_Wiadra_Polowki_/104E_Wiadra_Polowki_SPCARGO";
                        break;
                    case "skin20":
                        texturePath = "textures/trains/Locomotives/Electric/104E_Wiadra_Polowki_/104E_Wiadra_Polowki_PKPCARGO";
                        break;
                }
                texturePath += ".png";
                return new ResourceLocation(Info.modID, texturePath);
            }
        });
    }
}