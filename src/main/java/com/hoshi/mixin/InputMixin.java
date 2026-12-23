package com.hoshi.mixin;

import com.hoshi.modules.FreeCam;
import net.minecraft.class_743;
import net.minecraft.class_744;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_743.class)
public class InputMixin extends class_744 {
   @Inject(method = "tick", at = @At("TAIL"))
   private void hoshi$blockMove(CallbackInfo ci) {
      if (FreeCam.active) {
         this.field_3905 = 0.0F;
         this.field_3907 = 0.0F;
      }
   }
}
