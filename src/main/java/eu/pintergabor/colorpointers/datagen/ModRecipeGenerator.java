package eu.pintergabor.colorpointers.datagen;

import eu.pintergabor.colorpointers.Global;
import eu.pintergabor.colorpointers.items.ArrowMarkItem;
import eu.pintergabor.colorpointers.main.Main;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.Contract;
import org.jspecify.annotations.NonNull;

import net.minecraft.advancements.Advancement;
import net.minecraft.core.registries.MultiRegistryBootstrap;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;


public final class ModRecipeGenerator extends RecipeProvider {

	public ModRecipeGenerator(
		final BootstrapContext<Recipe<?>> recipes,
		final BootstrapContext<Advancement> advancements
	) {
		super(recipes, advancements);
	}

	@Contract(value = " -> new", pure = true)
	public static @NonNull MultiRegistryBootstrap create() {
		return RecipeProvider.asBootstrap(ModRecipeGenerator::new);
	}

	/**
	 * Generate primary {@link ArrowMarkItem} recipes.
	 *
	 * @param arrowItem The recipe for this item.
	 * @param carpet    Same color carpet item.
	 */
	private void generateArrowMarkItemRecipe(Item arrowItem, Item carpet) {
		shaped(RecipeCategory.MISC, arrowItem, 2)
			.pattern(" /")
			.pattern("C ")
			.define('/', Items.ARROW)
			.define('C', carpet)
			.unlockedBy(getHasName(Items.ARROW), has(Items.ARROW))
			.save(output);
	}

	/**
	 * Generate {@link ArrowMarkItem} repaint recipes.
	 *
	 * @param arrowItem The recipe for this item.
	 * @param dye       Same color DyeTag.
	 */
	private void paintArrowMarkItemRecipe(Item arrowItem, TagKey<Item> dye) {
		shapeless(RecipeCategory.MISC, arrowItem)
			.requires(Main.ARROW_MARK_ITEM_TAG)
			.requires(dye)
			.unlockedBy(getHasName(Items.ARROW), has(Items.ARROW))
			.save(output, Global.modName(getSimpleRecipeName(arrowItem) + "_dye"));
	}

	@Override
	public void buildRecipes() {
		for (int i = 0; i < Main.arrowMarks.length; i++) {
			generateArrowMarkItemRecipe(
				Main.arrowMarks[i].item.get(),
				Main.arrowMarkColors[i].carpet);
			paintArrowMarkItemRecipe(
				Main.arrowMarks[i].item.get(),
				Main.arrowMarkColors[i].dyeTagKey);
		}
	}
}
