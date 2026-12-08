package net.ceiboteam.lastsign.item;

import net.ceiboteam.lastsign.LastSignMod;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LastSignMod.MODID);

    public static final DeferredItem<Item> BATTERY = ITEMS.register("battery",
            () -> new Item(new Item.Properties()));





    public static void register(IEventBus eventBuss) {
        ITEMS.register(eventBuss);
    }
}
