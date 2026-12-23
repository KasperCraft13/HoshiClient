package com.hoshi.mixin;

import com.hoshi.modules.NameProtect;
import com.mojang.authlib.GameProfile;
import net.minecraft.class_2561;
import net.minecraft.class_640;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_640.class)
public abstract class PlayerListEntryMixin {
   @Shadow
   public abstract GameProfile method_2966();

   @Inject(method = {"getDisplayName", "method_2971"}, at = @At("RETURN"), cancellable = true, require = 0)
   private void hoshi$displayName(CallbackInfoReturnable<class_2561> cir) {
      if (NameProtect.active) {
         try {
            class_2561 t = (class_2561)cir.getReturnValue();
            String base;
            if (t != null) {
               base = t.getString();
            } else {
               base = this.method_2966().getName();
            }

            if (base == null) {
               return;
            }

            String n = NameProtect.replace(base);
            if (n != null && !n.equals(base)) {
               cir.setReturnValue(class_2561.method_43470(n));
            }
         } catch (Throwable var5) {
         }
      }
   }
}
