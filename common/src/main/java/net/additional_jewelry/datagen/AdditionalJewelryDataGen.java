package net.additional_jewelry.datagen;

import com.mrpg_lib.datagen.ConditionalJson;
import net.additional_jewelry.items.AdditionalJewelryItems;
import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.data.server.recipe.CookingRecipeJsonBuilder;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Predicate;

public class AdditionalJewelryDataGen implements DataGeneratorEntrypoint {
    @Override
    public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
        pack.addProvider(LangGenerator::new);
        pack.addProvider(AdditionalJewelryRecipeProvider::new);
        pack.addProvider(ModelProvider::new);
        pack.addProvider((output, registries) -> ConditionalJson.wrap(output, new UnsmeltGenerator(output, registries), UnsmeltGenerator.conditionalRules()));
        pack.addProvider(ItemTagGenerator::new);
        pack.addProvider(AdditionalGemCutGenerator::new);
    }

    public static class UnsmeltGenerator extends FabricRecipeProvider {
        public UnsmeltGenerator(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
            super(output, registriesFuture);
        }

        public static int UNSMELT_TIME = 300;

        static ConditionalJson.Rules conditionalRules() {
            var rules = ConditionalJson.rules();
            for (var entry : AdditionalJewelryItems.all) {
                if (entry.requiredMod() == null || entry.item() == null) {
                    continue;
                }
                Item output = meltsToGold(entry) ? Items.GOLD_NUGGET : meltsToNetherite(entry) ? Items.NETHERITE_SCRAP : null;
                if (output == null) {
                    continue;
                }
                for (var method : new String[]{"smelting", "blasting"}) {
                    var id = Identifier.of(entry.id().getNamespace(),
                            Registries.ITEM.getId(output).getPath() + "_from_" + method + "_" + entry.id().getPath());
                    rules.add("recipe", id, entry.requiredMod());
                    rules.add("advancement/recipes/misc", id, entry.requiredMod());
                }
            }
            return rules;
        }

        private static boolean meltsToGold(AdditionalJewelryItems.Entry entry) {
            return entry.tier() == 2 && !entry.id().getPath().contains("rage");
        }

        private static boolean meltsToNetherite(AdditionalJewelryItems.Entry entry) {
            return entry.id().getPath().contains("netherite");
        }

        private static List<ItemConvertible> itemsMatching(Predicate<AdditionalJewelryItems.Entry> filter) {
            return AdditionalJewelryItems.all.stream()
                    .filter(entry -> entry.item() != null && filter.test(entry))
                    .map(entry -> (ItemConvertible) entry.item())
                    .toList();
        }

        @Override
        public void generate(RecipeExporter exporter) {
            disassemble(exporter, List.of(AdditionalJewelryItems.driptstone_necklace.item), Items.POINTED_DRIPSTONE);
            disassemble(exporter, List.of(AdditionalJewelryItems.cactea_ring.item), Items.GREEN_DYE);
            disassemble(exporter, List.of(AdditionalJewelryItems.rage_ring.item), Items.IRON_NUGGET);
            disassemble(exporter, List.of(AdditionalJewelryItems.rage_necklace.item), Items.IRON_NUGGET);
            disassemble(exporter, itemsMatching(UnsmeltGenerator::meltsToGold), Items.GOLD_NUGGET);
            disassemble(exporter, itemsMatching(UnsmeltGenerator::meltsToNetherite), Items.NETHERITE_SCRAP);
        }

        private static void disassemble(RecipeExporter exporter, List<ItemConvertible> items, Item output) {
            for (ItemConvertible input : items) {
                Identifier inputId = Registries.ITEM.getId(input.asItem());
                String outputPath = Registries.ITEM.getId(output).getPath();
                CookingRecipeJsonBuilder.createSmelting(Ingredient.ofItems(input), RecipeCategory.MISC, output, 0.1f, UNSMELT_TIME)
                        .group("disassemble")
                        .criterion(hasItem(input), conditionsFromItem(input))
                        .offerTo(exporter, Identifier.of(inputId.getNamespace(), outputPath + "_from_smelting_" + inputId.getPath()));
                CookingRecipeJsonBuilder.createBlasting(Ingredient.ofItems(input), RecipeCategory.MISC, output, 0.1f, UNSMELT_TIME / 2)
                        .group("disassemble")
                        .criterion(hasItem(input), conditionsFromItem(input))
                        .offerTo(exporter, Identifier.of(inputId.getNamespace(), outputPath + "_from_blasting_" + inputId.getPath()));
            }
        }
    }
}
