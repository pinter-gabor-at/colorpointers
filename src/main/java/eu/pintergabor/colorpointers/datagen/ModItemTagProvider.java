package eu.pintergabor.colorpointers.datagen;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

import eu.pintergabor.colorpointers.Global;
import eu.pintergabor.colorpointers.main.Main;
import org.jspecify.annotations.NonNull;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.world.item.Item;


public class ModItemTagProvider extends TagsProvider<Item> {

	@SuppressWarnings("unused")
	public ModItemTagProvider(
		final @NonNull PackOutput output,
		final @NonNull CompletableFuture<HolderLookup.Provider> lookup
	) {
		super(output, Registries.ITEM, lookup, Global.MODID);
	}

	@Override
	protected void addTags(final HolderLookup.@NonNull Provider provider) {
		Arrays.stream(Main.arrowMarks)
			.forEach(mark ->
				tag(Main.ARROW_MARK_ITEM_TAG).add(mark.item.key()));
	}
}
