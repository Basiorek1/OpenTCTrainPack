package trainaddon.common.library;

import net.minecraft.item.Item;
import train.common.library.TypeOfRollingStock;

import static train.common.library.TypeOfRollingStock.*;

/**
 * Enum class for the Rolling stock item
 * DO NOT ADD OTHER ITEMS BESIDES ROLLING STOCK ITEMS HERE
 */
public enum AddonRollingStockItems
{
    minecartET42_A("ET42-A-icon", ELECTRIC, 20),
    minecartET42_B("ET42-B-icon", ELECTRIC, 20),
    minecartEP09_Wiadra_Polowki("EP09_wiadra_polowki-icon", ELECTRIC, 20),
    minecart4E_EU07("4E-EU07-icon", ELECTRIC, 20),
    minecart4E_EP07("4E-EP07-icon", ELECTRIC, 20),
    minecartEP08("4E-EP08-icon", ELECTRIC, 20),
    minecart303E_EU07("303E-EU07-icon", ELECTRIC, 20),
    minecart303E_EP07("303E-EP07-icon", ELECTRIC, 20),
    minecartSM31("411D-SM31-icon", DIESEL, 20),
    minecart412W_Eaos("412W-icon", FREIGHT, 10),
    minecartEN57rarb("5B-EN57-Ra-icon", ELECTRIC, 20),
    minecartEN57s("6B-EN57s-icon", PASSENGER, 10),
    minecartET41_A("203E-ET41-A-icon", ELECTRIC, 20),
    minecartET41_B("203E-ET41-B-icon", ELECTRIC, 20),
    minecartSU46("311D-SU46-icon", DIESEL, 20),
    minecart111A("111A-icon", PASSENGER, 10),
    minecartAEI_E_EU06("AEIE-EU06-icon", ELECTRIC, 20),
    minecart4Ep_EP07P("4Ep-EP07P-icon", ELECTRIC, 20),
    minecart754("754-icon", DIESEL, 20),
    minecart105Na("105Na-icon", ELECTRIC, 20),
    minecart6D_SM42("6D-SM42-icon", DIESEL, 20),
    minecart101D_SU42("101D-SU42-icon", DIESEL, 20),
    minecartBdhpumn("Bdhpumn-icon", PASSENGER, 10),
    ;


    AddonRollingStockItems(String iconName, train.common.library.TypeOfRollingStock typeOfRollingStock, int amountForEmerald)
    {
        this.iconName = iconName;
        TypeOfRollingStock = typeOfRollingStock;
        this.amountForEmerald = (byte) amountForEmerald;
        ItemName = this.name();
    }

    AddonRollingStockItems(String itemName, String iconName, train.common.library.TypeOfRollingStock typeOfRollingStock, int amountForEmerald)
    {
        this.iconName = iconName;
        TypeOfRollingStock = typeOfRollingStock;
        this.amountForEmerald = (byte) amountForEmerald;
        ItemName = itemName;
    }

    AddonRollingStockItems(String iconName, TypeOfRollingStock typeOfRollingStock)
    {
        this.iconName = iconName;
        TypeOfRollingStock = typeOfRollingStock;
        this.amountForEmerald = -1;
        ItemName = this.name();
    }

    AddonRollingStockItems(String itemName, String iconName, TypeOfRollingStock typeOfRollingStock)
    {
        this.iconName = iconName;
        TypeOfRollingStock = typeOfRollingStock;
        this.amountForEmerald = -1;
        ItemName = itemName;
    }

    public Item item;
    public final String iconName;
    public final TypeOfRollingStock TypeOfRollingStock;

    public final String ItemName;

    public byte amountForEmerald;
}