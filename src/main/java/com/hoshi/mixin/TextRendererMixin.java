package com.hoshi.mixin;

import com.hoshi.modules.NameProtect;
import net.minecraft.class_327;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(class_327.class)
public class TextRendererMixin {
   @ModifyVariable(
      method = "drawInternal(Ljava/lang/String;FFIZLorg/joml/Matrix4f;Lnet/minecraft/client/render/VertexConsumerProvider;Lnet/minecraft/client/font/TextRenderer$TextLayerType;IIZ)I",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0,
      require = 0
   )
   private String hoshi$drawString(String text) {
      try {
         return NameProtect.replace(text);
      } catch (Throwable t) {
         return text;
      }
   }
}
