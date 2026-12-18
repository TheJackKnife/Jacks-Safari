package jack.wildlifespotter.compat;

import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class EmfCompat {
    private static final boolean PRESENT = FabricLoader.getInstance().isModLoaded("entity_model_features");
    private static final Logger LOG = LoggerFactory.getLogger("Wildlife Spotting");
    private static boolean failed;
    private static boolean announced;

    private EmfCompat() {
    }

    public static void keepFullAnimationDetail(Entity entity) {
        if (!PRESENT || failed || entity == null) {
            return;
        }

        try {
            LocalPlayer player = Minecraft.getInstance().player;
            if (player == null) {
                return;
            }

            entity.setPos(player.getX(), player.getY(), player.getZ());
            entity.setOldPosAndRot();
            if (!announced) {
                announced = true;
                LOG.info("Entity Model Features found: advancement icon mobs are kept at full animation detail");
            }
        } catch (Throwable t) {
            failed = true;
            LOG.warn("Could not keep advancement icon mobs at full animation detail: " + t);
        }
    }
}
