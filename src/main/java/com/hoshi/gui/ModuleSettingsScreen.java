package com.hoshi.gui;

import com.hoshi.modules.AutoDripstone;
import com.hoshi.modules.Fly;
import com.hoshi.modules.Module;
import com.hoshi.modules.NoPush;
import com.hoshi.modules.XRay;
import com.hoshi.modules.Zmianki;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class ModuleSettingsScreen extends class_437 {
   private final class_437 back;
   private final Module module;
   private static final int X = 40;
   private static final int Y = 36;
   private static final int W = 280;
   private static final int ROW = 26;
   private static final class_2248[] ORES = new class_2248[]{
      class_2246.field_10442,
      class_2246.field_29029,
      class_2246.field_10212,
      class_2246.field_29027,
      class_2246.field_10571,
      class_2246.field_29026,
      class_2246.field_22109,
      class_2246.field_10013,
      class_2246.field_10090,
      class_2246.field_10080,
      class_2246.field_10418,
      class_2246.field_27120
   };
   private boolean sliding;

   public ModuleSettingsScreen(class_437 back, Module module) {
      super(class_2561.method_43470(module.getName()));
      this.back = back;
      this.module = module;
   }

   public void method_25394(class_332 ctx, int mx, int my, float delta) {
      int rows = this.count();
      ctx.method_25294(32, 8, 328, 36 + rows * 26 + 48, -267382764);
      ctx.method_25294(32, 8, 328, 30, -523995104);
      ctx.method_51433(this.field_22793, this.module.getName(), 40, 16, -1, false);
      if (this.module instanceof Zmianki) {
         this.drawSlider(ctx);
      } else if (this.module instanceof Fly f) {
         this.modes(ctx, f.mode.name(), Fly.Mode.values());
      } else if (this.module instanceof AutoDripstone a) {
         this.modes(ctx, a.mode.name(), AutoDripstone.Mode.values());
      } else if (this.module instanceof NoPush n) {
         this.tog(ctx, 0, "Woda", n.water);
         this.tog(ctx, 1, "Gracze", n.players);
         this.tog(ctx, 2, "Bloki", n.blocks);
      } else if (this.module instanceof XRay) {
         for (int i = 0; i < ORES.length; i++) {
            this.tog(ctx, i, this.name(ORES[i]), XRay.ORES.contains(ORES[i]));
         }
      }

      int y = 36 + rows * 26 + 10;
      boolean hover = mx >= 40 && mx <= 320 && my >= y && my <= y + 22;
      ctx.method_25294(40, y, 320, y + 22, hover ? -533054908 : -1071504856);
      ctx.method_51433(this.field_22793, "Wroc", 48, y + 7, -1, false);
   }

   private void drawSlider(class_332 ctx) {
      int y = 36;
      ctx.method_25294(40, y, 320, y + 70, -1071504856);
      ctx.method_51433(this.field_22793, "Procent: " + Zmianki.targetPercent + "%", 50, y + 10, -1, false);
      int barX = 54;
      int barY = y + 36;
      int barW = 252;
      ctx.method_25294(barX, barY, barX + barW, barY + 8, -14013898);
      int fill = (int)(barW * (Zmianki.targetPercent / 100.0F));
      ctx.method_25294(barX, barY, barX + fill, barY + 8, -7639809);
      int knob = barX + Math.max(0, fill - 4);
      ctx.method_25294(knob, barY - 4, knob + 10, barY + 12, -3623169);
      ctx.method_51433(this.field_22793, "0%", barX, barY + 16, -6645084, false);
      ctx.method_51433(this.field_22793, "100%", barX + barW - 24, barY + 16, -6645084, false);
      ctx.method_51433(this.field_22793, "przeciagnij suwak", 50, y + 58, -6645084, false);
   }

   private void modes(class_332 ctx, String cur, Enum<?>[] values) {
      for (int i = 0; i < values.length; i++) {
         this.tog(ctx, i, values[i].name(), values[i].name().equals(cur));
      }
   }

   private void tog(class_332 ctx, int i, String label, boolean on) {
      int y = 36 + i * 26;
      ctx.method_25294(40, y, 320, y + 22, on ? -1071748310 : -1071504856);
      ctx.method_51433(this.field_22793, (on ? "ON  " : "OFF ") + label, 48, y + 7, -1, false);
   }

   private String name(class_2248 b) {
      String s = b.method_63499();
      int i = s.lastIndexOf(46);
      return i < 0 ? s : s.substring(i + 1);
   }

   private int count() {
      if (this.module instanceof Zmianki) {
         return 3;
      } else if (this.module instanceof Fly) {
         return Fly.Mode.values().length;
      } else if (this.module instanceof AutoDripstone) {
         return AutoDripstone.Mode.values().length;
      } else if (this.module instanceof NoPush) {
         return 3;
      } else {
         return this.module instanceof XRay ? ORES.length : 1;
      }
   }

   private void applySlider(double mx) {
      int barX = 54;
      int barW = 252;
      float t = (float)((mx - barX) / barW);
      if (t < 0.0F) {
         t = 0.0F;
      }

      if (t > 1.0F) {
         t = 1.0F;
      }

      Zmianki.targetPercent = Math.max(1, Math.round(t * 100.0F));
   }

   public boolean method_25402(double mx, double my, int button) {
      if (this.module instanceof Zmianki) {
         int barY = 72;
         if (my >= barY - 6 && my <= barY + 16 && mx >= 50.0 && mx <= 310.0) {
            this.sliding = true;
            this.applySlider(mx);
            return true;
         }
      } else {
         for (int i = 0; i < this.count(); i++) {
            if (this.hit(mx, my, i)) {
               if (this.module instanceof Fly f) {
                  f.mode = Fly.Mode.values()[i];
               } else if (this.module instanceof AutoDripstone a) {
                  a.mode = AutoDripstone.Mode.values()[i];
               } else if (this.module instanceof NoPush n) {
                  if (i == 0) {
                     n.water = !n.water;
                  }

                  if (i == 1) {
                     n.players = !n.players;
                  }

                  if (i == 2) {
                     n.blocks = !n.blocks;
                  }
               } else if (this.module instanceof XRay x) {
                  x.toggle(ORES[i]);
               }

               return true;
            }
         }
      }

      int y = 36 + this.count() * 26 + 10;
      if (mx >= 40.0 && mx <= 320.0 && my >= y && my <= y + 22) {
         this.method_25419();
         return true;
      } else {
         return super.method_25402(mx, my, button);
      }
   }

   public boolean method_25403(double mx, double my, int button, double dx, double dy) {
      if (this.sliding && this.module instanceof Zmianki) {
         this.applySlider(mx);
         return true;
      } else {
         return super.method_25403(mx, my, button, dx, dy);
      }
   }

   public boolean method_25406(double mx, double my, int button) {
      this.sliding = false;
      return super.method_25406(mx, my, button);
   }

   private boolean hit(double mx, double my, int i) {
      int y = 36 + i * 26;
      return mx >= 40.0 && mx <= 320.0 && my >= y && my <= y + 22;
   }

   public void method_25419() {
      if (this.field_22787 != null) {
         this.field_22787.method_1507(this.back);
      }
   }

   public boolean method_25421() {
      return false;
   }
}
