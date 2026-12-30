package xyz.poketech.dyeityourself.datagen;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import xyz.poketech.dyeityourself.datagen.client.DIYModelProvider;

@EventBusSubscriber
public class DIYDatagen {

	@SubscribeEvent
	public static void gatherData(GatherDataEvent.Client event) {
		event.createProvider(DIYModelProvider::new);
	}

}
