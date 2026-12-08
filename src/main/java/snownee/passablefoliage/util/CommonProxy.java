package snownee.passablefoliage.util;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.CommonLifecycleEvents;
import snownee.kiwi.Mod;
import snownee.passablefoliage.PassableFoliage;

@Mod(PassableFoliage.ID)
public class CommonProxy implements ModInitializer {

	@Override
	public void onInitialize() {
		CommonLifecycleEvents.TAGS_LOADED.register((_, _) -> {
			PassableFoliage.tagsLoaded();
		});
	}

}
