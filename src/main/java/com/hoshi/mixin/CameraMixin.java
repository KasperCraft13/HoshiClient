package com.hoshi.mixin;

import com.hoshi.modules.FreeCam;
import net.minecraft.class_1297;
import net.minecraft.class_1922;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_4184.class)
public abstract class CameraMixin {
   @Shadow
   private boolean field_18709;
   @Shadow
   private class_1297 field_18711;
   @Shadow
   private class_1922 field_18710;
   @Shadow
   private float field_47549;

   @Shadow
   protected abstract void method_19325(float var1, float var2);

   @Shadow
   protected abstract void method_19327(double var1, double var3, double var5);

   @Inject(method = "update", at = @At("HEAD"), cancellable = true)
   private void hoshi$freecamHead(class_1922 area, class_1297 focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
      if (FreeCam.active) {
         this.field_18709 = true;
         this.field_18710 = area;
         this.field_18711 = focusedEntity;
         this.field_47549 = tickDelta;
         this.method_19325(FreeCam.yaw, FreeCam.pitch);
         this.method_19327(FreeCam.camX, FreeCam.camY, FreeCam.camZ);
         ci.cancel();
      }
   }
}
