package com.hoshi.gui;

import com.hoshi.modules.NameProtect;
import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class NameProtectSettingsScreen extends class_437 {
   private final class_437 back;
   private String buf;
   private static final int X = 40;
   private static final int Y = 40;
   private static final int W = 260;
   private static final int ROW = 26;

   public NameProtectSettingsScreen(class_437 back) {
      super(class_2561.method_43470("NameProtect"));
      this.back = back;
      this.buf = NameProtect.fakeName != null ? NameProtect.fakeName : "Player";
   }

   public void method_25394(class_332 ctx, int mx, int my, float delta) {
      ctx.method_25294(0, 0, this.field_22789, this.field_22790, -872415232);
      ctx.method_25294(32, 32, 308, 190, -300871407);
      ctx.method_51433(this.field_22793, "NameProtect", 40, 38, 16777215, false);
      ctx.method_51433(this.field_22793, "Fake name:", 40, 66, 11184810, false);
      ctx.method_25294(40, 90, 300, 106, -14540254);
      ctx.method_51433(this.field_22793, this.buf + "_", 44, 92, 5636095, false);
      ctx.method_51433(this.field_22793, "Type + ENTER to save", 40, 118, 8947848, false);
      ctx.method_51433(this.field_22793, "Also: config/hoshi-nameprotect.txt", 40, 144, 6710886, false);
      super.method_25394(ctx, mx, my, delta);
   }

   public boolean method_25404(int key, int scancode, int modifiers) {
      if (key == 256) {
         this.method_25419();
         return true;
      } else if (key == 257 || key == 335) {
         this.save();
         return true;
      } else if (key == 259 && !this.buf.isEmpty()) {
         this.buf = this.buf.substring(0, this.buf.length() - 1);
         return true;
      } else {
         return super.method_25404(key, scancode, modifiers);
      }
   }

   public boolean method_25400(char chr, int modifiers) {
      if (chr >= ' ' && chr < 127 && this.buf.length() < 16) {
         this.buf = this.buf + chr;
         return true;
      } else {
         return super.method_25400(chr, modifiers);
      }
   }

   private void save() {
      if (this.buf == null || this.buf.isBlank()) {
         this.buf = "Player";
      }

      NameProtect.fakeName = this.buf.trim();

      try {
         Path f = FabricLoader.getInstance().getConfigDir().resolve("hoshi-nameprotect.txt");
         Files.createDirectories(f.getParent());
         Files.writeString(f, NameProtect.fakeName);
      } catch (Exception var2) {
      }

      if (this.field_22787 != null && this.field_22787.field_1724 != null) {
         this.field_22787.field_1724.method_7353(class_2561.method_43470("[NameProtect] saved: " + NameProtect.fakeName), false);
      }

      this.method_25419();
   }

   public void method_25419() {
      this.field_22787.method_1507(this.back);
   }

   public boolean method_25421() {
      return false;
   }
}
