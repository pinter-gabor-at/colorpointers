package eu.pintergabor.colorpointers.datagen;

import java.util.Arrays;
import java.util.concurrent.CompletableFuture;

import eu.pintergabor.colorpointers.Global;
import eu.pintergabor.colorpointers.main.Main;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.jspecify.annotations.NonNull;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;


public final class ModBlockTagProvider extends BlockTagsProvider {

	public ModBlockTagProvider(
		final @NonNull PackOutput output,
		final @NonNull CompletableFuture<HolderLookup.Provider> lookup
	) {
		super(output, lookup, Global.MODID);
	}

	@Override
	protected void addTags(final HolderLookup.@NonNull Provider arg) {
		Arrays.stream(Main.arrowMarks)
			.forEach(mark ->
				tag(Main.ARROW_MARK_BLOCK_TAG).add(mark.block.key()));
	}
}
