package xyz.poketech.dyeityourself.util;

import net.minecraft.util.RandomSource;
import xyz.poketech.dyeityourself.DyeItYourself;

public class RandomUtil {

    /**
     * @return a time in tick until the next dye drop based on the config
     */
    public static int getNextDye(RandomSource random) {
        int min = DyeItYourself.CONFIG.rngLowerBoundTime.get();
        int max = DyeItYourself.CONFIG.rngUpperBoundTime.get();

        if(min > max || max - min < 0) {
	        DyeItYourself.LOGGER.error("Tried to get a random next dye time but min > max, min = {} max = {}", min, max);
            return 0;
        }
        return random.nextInt(min, max);
    }

    public static int getDyeDropAmountSafe(RandomSource random) {
        int min =DyeItYourself.CONFIG.minDyeDrop.get();
        int max = DyeItYourself.CONFIG.maxDyeDrop.get();

        if(min > max || max - min < 0) {
	        DyeItYourself.LOGGER.error("Tried to get a random amount of dye but min > max, min = {} max = {}", min, max);
            return 0;
        }
        return random.nextInt(min, max + 1);
    }
}
