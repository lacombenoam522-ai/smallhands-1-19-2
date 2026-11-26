package net.sallylabs;

import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModLoadingContext;

public class SmallhandsClient {
	public static void init() {
		SmallhandsConfig.load();
		ModLoadingContext.get().registerExtensionPoint(
			ConfigScreenHandler.ConfigScreenFactory.class,
			() -> new ConfigScreenHandler.ConfigScreenFactory((mc, parent) -> new SmallhandsConfigScreen(parent))
		);
	}
}
