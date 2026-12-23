package com.hoshi.mixin;

import com.hoshi.modules.XRay;
import net.minecraft.class_1920;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5819;
import net.minecraft.class_776;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_776.class)
public class BlockRenderMixin {
   @Inject(method = "renderBlock", at = @At("HEAD"), cancellable = true)
   private void hoshi$xray(
      class_2680 state, class_2338 pos, class_1920 world, class_4587 matrices, class_4588 vertexConsumer, boolean cull, class_5819 random, CallbackInfo ci
   ) {
      if (XRay.active && !XRay.ORES.contains(state.method_26204())) {
         ci.cancel();
      }
   }
}
