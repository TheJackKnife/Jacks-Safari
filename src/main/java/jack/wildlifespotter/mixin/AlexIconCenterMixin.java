package jack.wildlifespotter.mixin;

import com.github.alexthe666.alexsmobs.client.render.AMItemstackRenderer;
import com.github.alexthe666.alexsmobs.client.render.compat.MultiBufferSource;
import com.github.alexthe666.alexsmobs.misc.AMCompat;
import com.mojang.blaze3d.vertex.PoseStack;
import jack.wildlifespotter.compat.EmfCompat;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Pseudo
@Mixin(targets = "com.github.alexthe666.alexsmobs.client.render.AMItemstackRenderer", remap = false)
public abstract class AlexIconCenterMixin {
    @Unique
    private static boolean wildlifespotter$ours;

    @Inject(method = "renderByItem", at = @At("HEAD"), remap = false, require = 0)
    private void wildlifespotter$markIcon(
        ItemStack stack, ItemDisplayContext context, PoseStack poseStack, MultiBufferSource buffers, int light, int overlay, CallbackInfo ci
    ) {
        CompoundTag tag = AMCompat.getTag(stack);
        wildlifespotter$ours = tag != null && tag.contains("WildlifeSpotter");
    }

    @Redirect(
        method = "renderByItem",
        remap = false,
        require = 0,
        at = @At(
            value = "INVOKE",
            target = "Lcom/github/alexthe666/alexsmobs/client/render/AMItemstackRenderer;drawEntityOnScreen(Lcom/mojang/blaze3d/vertex/PoseStack;Lcom/github/alexthe666/alexsmobs/client/render/compat/MultiBufferSource;IIFZDDDFFLnet/minecraft/world/entity/Entity;)V"
        )
    )
    private void wildlifespotter$centre(
        PoseStack poseStack,
        MultiBufferSource buffers,
        int posX,
        int posY,
        float scale,
        boolean follow,
        double xRot,
        double yRot,
        double zRot,
        float mouseX,
        float mouseY,
        Entity entity
    ) {
        if (wildlifespotter$ours && entity != null) {
            EmfCompat.keepFullAnimationDetail(entity);
            float lift = (1.0F - scale * entity.getBbHeight()) / 2.0F;
            if (lift > 0.0F) {
                poseStack.translate(0.0F, -lift, 0.0F);
            }
        }

        AMItemstackRenderer.drawEntityOnScreen(poseStack, buffers, posX, posY, scale, follow, xRot, yRot, zRot, mouseX, mouseY, entity);
    }
}
