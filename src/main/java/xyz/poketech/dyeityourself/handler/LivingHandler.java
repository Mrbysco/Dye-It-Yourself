package xyz.poketech.dyeityourself.handler;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.Containers;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.sheep.Sheep;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import xyz.poketech.dyeityourself.DyeItYourself;
import xyz.poketech.dyeityourself.ai.EatFlowerGoal;
import xyz.poketech.dyeityourself.util.RandomUtil;

@EventBusSubscriber(modid = DyeItYourself.MODID)
public class LivingHandler {

    public static final String NEXT_DYE_KEY = "nextDye";

    @SubscribeEvent
    public static void onEntityEnterWorld(EntityJoinLevelEvent event) {
        //Sync the sheep color on the client
        if (event.getEntity() instanceof Sheep sheep) {
	        if (!event.getLevel().isClientSide()) {
                sheep.goalSelector.addGoal(5, new EatFlowerGoal(sheep));
            }
        }
    }

    @SubscribeEvent
    public static void onLivingUpdate(EntityTickEvent.Pre event) {
        Entity entity = event.getEntity();
        if (!entity.level().isClientSide() && DyeItYourself.CONFIG.doDropDye.get() && entity instanceof Sheep sheep) {
            RandomSource random = entity.getRandom();
            CompoundTag data = sheep.getPersistentData();

            if (data.contains(NEXT_DYE_KEY)) {
                int nextDye = data.getIntOr(NEXT_DYE_KEY, 0);
                if (nextDye == 1) {
                    //Spawn a random amount of dye
                    int count = RandomUtil.getDyeDropAmountSafe(random);
                    if (count != 0) {
                        ItemStack dyeStack = new ItemStack(Items.DYE.pick(sheep.getColor()), count);
                        Containers.dropItemStack(sheep.level(), sheep.getX(), sheep.getY(), sheep.getZ(), dyeStack);

                        //Play the chicken egg sound
                        float pitch = (sheep.getRandom().nextFloat() - sheep.getRandom().nextFloat()) * 0.2F + 1.0F;
                        sheep.playSound(SoundEvents.CHICKEN_EGG, 1.0F, pitch);
                    }

                    //Set new dye
                    data.putInt(NEXT_DYE_KEY, RandomUtil.getNextDye(random));
                } else {
                    data.putInt(NEXT_DYE_KEY, --nextDye);
                }
            } else {
                data.putInt(NEXT_DYE_KEY, RandomUtil.getNextDye(random));
            }
        }
    }
}
