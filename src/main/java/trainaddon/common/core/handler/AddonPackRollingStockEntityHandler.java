package trainaddon.common.core.handler;

import train.common.Traincraft;
import train.common.library.EnumTrainType;
import train.common.library.register.TrainRecord;
import trainaddon.common.FoxTCAddonPack;
import trainaddon.common.library.AddonRollingStockItems;
import trainaddon.common.rollingStock.Locomotives.Diesel.*;
import trainaddon.common.rollingStock.Locomotives.Electric.*;
import trainaddon.common.rollingStock.Wagons.Freight.EntityFreight412W;
import trainaddon.common.rollingStock.Wagons.Passenger.EntityPassenger111A;
import trainaddon.common.rollingStock.Wagons.Passenger.EntityPassenger6B_EN57;
import trainaddon.common.rollingStock.Locomotives.Electric.EntityLocoElectricAEI_E_EU06;
import trainaddon.common.rollingStock.Locomotives.Electric.EntityLocoElectric4Ep_EP07P;
import trainaddon.common.rollingStock.Wagons.Passenger.EntityPassengerBdhpumn;

public class AddonPackRollingStockEntityHandler
{
    private Object Instance()
    {
        return FoxTCAddonPack.instance;
    }

    public AddonPackRollingStockEntityHandler()
    {
        // ===== Lokomotywy elektryczne =====

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecartET42_A.item,
                new TrainRecord("PKP ET42-A", EntityLocoElectric112E_A.class, AddonRollingStockItems.minecartET42_A.item,
                        EnumTrainType.Electric, 8.2, new String[]{"Skin16", "Skin17", "Skin18", "Skin19", "Skin20", "Skin21", "Skin22", "Skin23", "Skin24", "Skin25", "Skin26", "Skin27"}, 12)
                        .setMHP(3290).setMaxSpeed(100).setFuelConsumption(25)
                        .setHeatingTime(170).setAccelerationRate(0.7).setBrakeRate(0.9).setBogieLocoPosition(-3.85),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecartET42_B.item,
                new TrainRecord("PKP ET42-B", EntityLocoElectric112E_B.class, AddonRollingStockItems.minecartET42_B.item,
                        EnumTrainType.Electric, 8.2, new String[]{"Skin16", "Skin17", "Skin18", "Skin19", "Skin20", "Skin21", "Skin22", "Skin23", "Skin24", "Skin25", "Skin26", "Skin27"}, 12)
                        .setMHP(3290).setMaxSpeed(100).setFuelConsumption(25)
                        .setHeatingTime(170).setAccelerationRate(0.7).setBrakeRate(0.9).setBogieLocoPosition(-3.85),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecartEP09_Wiadra_Polowki.item,
                new TrainRecord("PKP EP09 Wiadra połówki", EntityLocoElectric104E_Wiadra_Polowki.class, AddonRollingStockItems.minecartEP09_Wiadra_Polowki.item,
                        EnumTrainType.Electric, 8.35, EntityLocoElectric104E_Wiadra_Polowki.SKINS, 12)
                        .setMHP(3915).setMaxSpeed(160).setFuelConsumption(25)
                        .setHeatingTime(170).setAccelerationRate(0.7).setBrakeRate(0.9).setBogieLocoPosition(-4.7),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecart4E_EU07.item,
                new TrainRecord("PKP 4E EU07", EntityLocoElectric4E_EU07.class, AddonRollingStockItems.minecart4E_EU07.item,
                        EnumTrainType.Electric, 8, new String[]{"Skin16", "Skin17", "Skin18", "Skin19", "Skin20", "Skin21", "Skin22", "Skin23", "Skin24", "Skin25", "Skin26", "Skin27", "Skin28", "Skin29", "Skin30", "Skin31", "Skin32", "Skin33", "Skin34", "Skin35", "Skin36", "Skin37", "Skin38", "Skin39", "Skin40", "Skin41", "Skin42", "Skin43"}, 12)
                        .setMHP(2700).setMaxSpeed(125).setFuelConsumption(25)
                        .setHeatingTime(170).setAccelerationRate(0.7).setBrakeRate(0.9).setBogieLocoPosition(-4.3),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecart4E_EP07.item,
                new TrainRecord("PKP 4E EP07", EntityLocoElectric4E_EP07.class, AddonRollingStockItems.minecart4E_EP07.item,
                        EnumTrainType.Electric, 8, EntityLocoElectric4E_EP07.SKINS, 12)
                        .setMHP(2700).setMaxSpeed(125).setFuelConsumption(25)
                        .setHeatingTime(170).setAccelerationRate(0.7).setBrakeRate(0.9).setBogieLocoPosition(-4.3),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecartEP08.item,
                new TrainRecord("PKP EP08", EntityLocoElectricEP08.class, AddonRollingStockItems.minecartEP08.item,
                        EnumTrainType.Electric, 8, new String[]{"Skin16", "Skin17", "Skin18", "Skin19", "Skin20", "Skin21", "Skin22", "Skin23", "Skin24", "Skin25", "Skin26", "Skin27", "Skin28", "Skin29", "Skin30", "Skin31"}, 12)
                        .setMHP(2700).setMaxSpeed(140).setFuelConsumption(25)
                        .setHeatingTime(170).setAccelerationRate(0.7).setBrakeRate(0.9).setBogieLocoPosition(-4.3),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecart303E_EU07.item,
                new TrainRecord("PKP 303E EU07", EntityLocoElectric303E_EU07.class, AddonRollingStockItems.minecart303E_EU07.item,
                        EnumTrainType.Electric, 8.3, EntityLocoElectric303E_EU07.SKINS, 12)
                        .setMHP(2700).setMaxSpeed(125).setFuelConsumption(25)
                        .setHeatingTime(170).setAccelerationRate(0.7).setBrakeRate(0.9).setBogieLocoPosition(-4.3),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecart303E_EP07.item,
                new TrainRecord("PKP 303E EP07", EntityLocoElectric303E_EP07.class, AddonRollingStockItems.minecart303E_EP07.item,
                        EnumTrainType.Electric, 8.3, EntityLocoElectric303E_EP07.SKINS, 12)
                        .setMHP(2700).setMaxSpeed(125).setFuelConsumption(25)
                        .setHeatingTime(170).setAccelerationRate(0.7).setBrakeRate(0.9).setBogieLocoPosition(-4.3),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecartSM31.item,
                new TrainRecord("PKP SM31", EntityLocoDiesel411D.class, AddonRollingStockItems.minecartSM31.item,
                        EnumTrainType.Diesel, 11.6, new String[]{"Skin16", "Skin17", "Skin18", "Skin19", "Skin20", "Skin21"}, 12)
                        .setMHP(1200).setMaxSpeed(80).setFuelConsumption(25)
                        .setHeatingTime(1000).setAccelerationRate(0.6).setBrakeRate(0.9)
                        .setBogieLocoPosition(-4.95).setTankCapacity(5000),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecart412W_Eaos.item,
                new TrainRecord("PKP 412W Eaos", EntityFreight412W.class, AddonRollingStockItems.minecart412W_Eaos.item,
                        EnumTrainType.Gondola, 2.0, EntityFreight412W.SKINS, 12)
                        .setCargoCapacity(54),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecartEN57rarb.item,
                new TrainRecord("PKP EN57ra/rb", EntityLocoElectric5B_EN57.class, AddonRollingStockItems.minecartEN57rarb.item,
                        EnumTrainType.Electric, 4.2, new String[]{"Skin16", "Skin17", "Skin18", "Skin19", "Skin20", "Skin21", "Skin22", "Skin23", "Skin24", "Skin25", "Skin26", "Skin27"}, 12)
                        .setMHP(800).setMaxSpeed(110).setFuelConsumption(25)
                        .setHeatingTime(170).setAccelerationRate(0.6).setBrakeRate(0.9).setBogieLocoPosition(-7.2),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecartEN57s.item,
                new TrainRecord("PKP EN57s", EntityPassenger6B_EN57.class, AddonRollingStockItems.minecartEN57s.item,
                        EnumTrainType.Passenger, 4.2, new String[]{"Skin16", "Skin17", "Skin18", "Skin19", "Skin20", "Skin21"}, 12),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecartET41_A.item,
                new TrainRecord("PKP ET41-A", EntityLocoElectric203E_A.class, AddonRollingStockItems.minecartET41_A.item,
                        EnumTrainType.Electric, 8.4, new String[]{"Skin16"}, 12)
                        .setMHP(2700).setMaxSpeed(100).setFuelConsumption(25)
                        .setHeatingTime(170).setAccelerationRate(0.6).setBrakeRate(0.9).setBogieLocoPosition(-4.3),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecartET41_B.item,
                new TrainRecord("PKP ET41-B", EntityLocoElectric203E_B.class, AddonRollingStockItems.minecartET41_B.item,
                        EnumTrainType.Electric, 8.4, new String[]{"Skin16"}, 12)
                        .setMHP(2700).setMaxSpeed(100).setFuelConsumption(25)
                        .setHeatingTime(170).setAccelerationRate(0.6).setBrakeRate(0.9).setBogieLocoPosition(-4.3),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecartSU46.item,
                new TrainRecord("PKP SU46", EntityLocoDiesel303D.class, AddonRollingStockItems.minecartSU46.item,
                        EnumTrainType.Diesel, 10.5, new String[]{"Skin16"}, 12)
                        .setMHP(2250).setMaxSpeed(120).setFuelConsumption(25)
                        .setHeatingTime(170).setAccelerationRate(0.6).setBrakeRate(0.9)
                        .setTankCapacity(6000).setBogieLocoPosition(-8.2),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecart111A.item,
                new TrainRecord("PKP 111A", EntityPassenger111A.class, AddonRollingStockItems.minecart111A.item,
                        EnumTrainType.Passenger, 4.0, EntityPassenger111A.SKINS, 12),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecartAEI_E_EU06.item,
                new TrainRecord("PKP AEI E EU06", EntityLocoElectricAEI_E_EU06.class, AddonRollingStockItems.minecartAEI_E_EU06.item,
                        EnumTrainType.Electric, 8, new String[]{"Skin16", "Skin17", "Skin18", "Skin19", "Skin20", "Skin21", "Skin22"}, 12)
                        .setMHP(2700).setMaxSpeed(125).setFuelConsumption(25)
                        .setHeatingTime(170).setAccelerationRate(0.7).setBrakeRate(0.9).setBogieLocoPosition(-4.3),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecart4Ep_EP07P.item,
                new TrainRecord("PKP 4Ep EP07P", EntityLocoElectric4Ep_EP07P.class, AddonRollingStockItems.minecart4Ep_EP07P.item,
                        EnumTrainType.Electric, 8, EntityLocoElectric4Ep_EP07P.SKINS, 12)
                        .setMHP(2700).setMaxSpeed(125).setFuelConsumption(25)
                        .setHeatingTime(170).setAccelerationRate(0.7).setBrakeRate(0.9).setBogieLocoPosition(-4.3),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecart754.item,
                new TrainRecord("ČD 754", EntityLocoDiesel754.class, AddonRollingStockItems.minecart754.item,
                        EnumTrainType.Diesel, 7.4, new String[]{"Skin16"}, 12)
                        .setMHP(1800).setMaxSpeed(100).setFuelConsumption(20).setTankCapacity(4000)
                        .setHeatingTime(170).setAccelerationRate(0.6).setBrakeRate(0.9).setBogieLocoPosition(-4.5),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecart105Na.item,
                new TrainRecord("Konstal 105Na", EntityLocoElectric105Na.class, AddonRollingStockItems.minecart105Na.item,
                        EnumTrainType.Electric, 1.7, EntityLocoElectric105Na.SKINS, 12)
                        .setMHP(270).setMaxSpeed(70).setFuelConsumption(10)
                        .setHeatingTime(60).setAccelerationRate(0.8).setBrakeRate(0.9).setBogieLocoPosition(-3.7),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecart6D_SM42.item,
                new TrainRecord("PKP 6D SM42", EntityLocoDiesel6D_SM42.class, AddonRollingStockItems.minecart6D_SM42.item,
                        EnumTrainType.Diesel, 7.2, EntityLocoDiesel6D_SM42.SKINS, 12)
                        .setMHP(800).setMaxSpeed(90).setFuelConsumption(15).setTankCapacity(3000)
                        .setHeatingTime(150).setAccelerationRate(0.5).setBrakeRate(0.9).setBogieLocoPosition(-3.4),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecart101D_SU42.item,
                new TrainRecord("PKP 101D SU42", EntityLocoDiesel101D_SU42.class, AddonRollingStockItems.minecart101D_SU42.item,
                        EnumTrainType.Diesel, 7.4, EntityLocoDiesel101D_SU42.SKINS, 12)
                        .setMHP(800).setMaxSpeed(90).setFuelConsumption(15).setTankCapacity(3000)
                        .setHeatingTime(150).setAccelerationRate(0.5).setBrakeRate(0.9).setBogieLocoPosition(-3.4),
                Instance()
        );

        Traincraft.traincraftRegistry.RegisterRollingStockEntity(
                AddonRollingStockItems.minecartBdhpumn.item,
                new TrainRecord("Görlitz 88 / Bmnopux / Bdhpumn", EntityPassengerBdhpumn.class, AddonRollingStockItems.minecartBdhpumn.item,
                        EnumTrainType.Passenger, 4.0, EntityPassengerBdhpumn.SKINS, 12),
                Instance()
        );
    }
}