package com.additional_jewelry.fabric;

import com.additional_jewelry.fabric.compat.CompatFeatures;
import net.additional_jewelry.AdditionalJewelry;
import net.additional_jewelry.items.AdditionalGems;
import net.additional_jewelry.items.AdditionalJewelryItems;
import net.additional_jewelry.items.Group;
import net.additional_jewelry.village.VillagerTrades;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.registry.RegistryEntryAddedCallback;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.object.builder.v1.trade.TradeOfferHelper;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.jewelry.items.Gems;
import net.jewelry.items.JewelryItem;
import net.jewelry.village.JewelryVillagers;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.village.VillagerProfession;

public final class FabricMod implements ModInitializer {
    @Override
    public void onInitialize() {
        CompatFeatures.init();
        AdditionalJewelry.init();
        AdditionalJewelry.registerItems();
        registerVillagers();
        registerBuiltinResourcePack();

        ItemGroupEvents.modifyEntriesEvent(Group.ADDITIONAL_JEWELRY_KEY).register((content) -> {
            for (var entry : AdditionalGems.all) {
                content.add(entry.item());
            }
            for (var entry : AdditionalJewelryItems.all) {
                if (entry.item() != null) {
                    content.add(entry.item());
                }
            }
        });

        ItemGroupEvents.modifyEntriesEvent(net.jewelry.items.Group.GEMS_KEY).register((content) -> {
            content.addAfter(Gems.tanzanite.item(), AdditionalGems.aquamarine.item(), AdditionalGems.malachite.item());
        });
    }

    private static void registerVillagers() {
        var jeweler = Identifier.of("jewelry", JewelryVillagers.JEWELER);
        Registries.VILLAGER_PROFESSION.getOrEmpty(jeweler).ifPresentOrElse(FabricMod::addJewelerTrades, () ->
                RegistryEntryAddedCallback.event(Registries.VILLAGER_PROFESSION).register((rawId, id, profession) -> {
                    if (id.equals(jeweler)) {
                        addJewelerTrades(profession);
                    }
                }));
    }

    private static void addJewelerTrades(VillagerProfession profession) {
        VillagerTrades.createTrades().forEach((tier, factories) ->
                TradeOfferHelper.registerVillagerOffers(profession, tier, list -> list.addAll(factories)));
    }

    private static void registerBuiltinResourcePack() {
        FabricLoader.getInstance().getModContainer(AdditionalJewelry.MOD_ID).ifPresent(modContainer -> {
            ResourceManagerHelper.registerBuiltinResourcePack(
                    Identifier.of(AdditionalJewelry.MOD_ID, "jewelry_changes"),
                    modContainer,
                    ResourcePackActivationType.ALWAYS_ENABLED
            );
        });
    }
}
