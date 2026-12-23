package com.hoshi.gui;

import com.hoshi.modules.Esp;
import com.hoshi.modules.Module;
import com.hoshi.modules.Tracers;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_437;

public class ClickGui extends class_437 {
   private static final String[] CATS = new String[]{"Combat", "Movement", "Visual", "Player", "Misc"};
   private static final String[] ICONS = new String[]{"!", ">>", "*", "+", "#"};
   private static final Set<String> SETTINGS = Set.of(
      "ESP",
      "Tracers",
      "XRay",
      "Fly",
      "AutoDripstone",
      "NoPush",
      "Zmianki",
      "ItemESP",
      "BlockESP",
      "AutoLog",
      "AutoEscape",
      "AutoTrap",
      "AutoTotem",
      "NameProtect"
   );
   private static int x = 60;
   private static int y = 36;
   private static final int W = 520;
   private static final int H = 360;
   private static final int ROW = 28;
   private static final int VISIBLE = 9;
   private int cat;
   private int scroll;
   private int dragX;
   private int dragY;
   private boolean drag;
   private float open = 0.2F;
   private final List<Module> shown = new ArrayList<>();

   public ClickGui() {
      super(class_2561.method_43470("Hoshi"));
   }

   private String categoryOf(Module m) {
      String n = m.getName();

      return switch (n) {
         case "KillAura", "AutoLog", "AutoTrap", "AutoTotem", "AutoEscape" -> "Combat";
         case "Fly", "NoFall", "NoPush" -> "Movement";
         case "ESP", "Tracers", "XRay", "ItemESP", "BlockESP", "LogoutSpots", "JumpCircles", "NameTags", "Fullbright", "Trails", "ChinaHat", "TargetHUD", "ArmorHUD", "Keystrokes", "Coords", "Breadcrumbs", "LowHP", "LookBlock", "FreeCam" -> "Visual";
         case "Friends", "FriendsModule", "NoFriendDamage", "Spotify", "Zmianki", "NameProtect" -> "Player";
         case "AutoDripstone" -> "Misc";
         default -> {
            String l = n.toLowerCase(Locale.ROOT);
            yield !l.contains("esp") && !l.contains("hud") && !l.contains("visual") && !l.contains("tracer")
               ? (!l.contains("auto") && !l.contains("kill") && !l.contains("aura") ? "Misc" : "Combat")
               : "Visual";
         }
      };
   }

   private boolean hasSettings(Module m) {
      return SETTINGS.contains(m.getName()) || m instanceof Esp || m instanceof Tracers;
   }

   private void fillShown() {
      this.shown.clear();
      String want = CATS[this.cat];

      for (Module m : com.hoshi.HoshiClient.MODULES) {
         if (want.equals(this.categoryOf(m))) {
            this.shown.add(m);
         }
      }

      this.scroll = Math.max(0, Math.min(this.scroll, Math.max(0, this.shown.size() - 9)));
   }

   public void method_25420(class_332 context, int mouseX, int mouseY, float delta) {
   }

   public void method_25394(class_332 ctx, int mx, int my, float delta) {
      this.open = Math.min(1.0F, this.open + 0.1F);
      int alpha = (int)(this.open * 255.0F);
      ctx.method_25294(x - 4, y - 4, x + 520 + 4, y + 360 + 4, alpha / 6 << 24 | 0x00C99B35);
      ctx.method_25294(x, y, x + 520, y + 360, 0xFF0B0B0B);
      ctx.method_25294(x, y, x + 520, y + 32, 0xFF1C1A14);
      ctx.method_51433(this.field_22793, "HoshiClient", x + 12, y + 10, 0xFFE8B84A, false);
      int tx = x + 10;
      int tabY = y + 40;

      for (int i = 0; i < CATS.length; i++) {
         String label = ICONS[i] + " " + CATS[i];
         int tw = this.field_22793.method_1727(label) + 18;
         boolean sel = i == this.cat;
         ctx.method_25294(tx, tabY, tx + tw, tabY + 20, sel ? 0xFF76551D : 0xFF171717);
         ctx.method_51433(this.field_22793, label, tx + 8, tabY + 6, sel ? 0xFFF3EEE3 : 0xFFAAA18F, false);
         tx += tw + 5;
      }

      this.fillShown();
      int ry = y + 76;
      int end = Math.min(this.shown.size(), this.scroll + 9);

      for (int i = this.scroll; i < end; i++) {
         Module m = this.shown.get(i);
         boolean hover = mx >= x + 12 && mx <= x + 520 - 12 && my >= ry && my <= ry + 28 - 2;
         boolean on = m.isEnabled();
         ctx.method_25294(x + 12, ry, x + 520 - 12, ry + 28 - 2, hover ? 0xFF332A19 : 0xFF1A1A1A);
         ctx.method_25294(x + 12, ry, x + 16, ry + 28 - 2, on ? 0xFFE0B04B : 0xFF4A453B);
         String name = m.getName() + (this.hasSettings(m) ? "  ..." : "");
         ctx.method_51433(this.field_22793, name, x + 24, ry + 8, on ? 0xFFFFD36A : 0xFFD8D0C0, false);
         ry += 28;
      }

      ctx.method_51433(this.field_22793, "LMB toggle | RMB settings | wheel scroll", x + 12, y + 360 - 18, 0xFF8F887A, false);
      super.method_25394(ctx, mx, my, delta);
   }

   public boolean method_25402(double mx, double my, int button) {
      if (button == 0 && mx >= x && mx <= x + 520 && my >= y && my <= y + 32) {
         this.drag = true;
         this.dragX = (int)mx - x;
         this.dragY = (int)my - y;
         return true;
      }

      int tx = x + 10;
      int tabY = y + 40;

      for (int i = 0; i < CATS.length; i++) {
         String label = ICONS[i] + " " + CATS[i];
         int tw = this.field_22793.method_1727(label) + 18;
         if (mx >= tx && mx <= tx + tw && my >= tabY && my <= tabY + 20) {
            this.cat = i;
            this.scroll = 0;
            return true;
         }

         tx += tw + 5;
      }

      this.fillShown();
      int ry = y + 76;
      int end = Math.min(this.shown.size(), this.scroll + 9);

      for (int i = this.scroll; i < end; i++) {
         Module m = this.shown.get(i);
         if (mx >= x + 12 && mx <= x + 520 - 12 && my >= ry && my <= ry + 28 - 2) {
            if (button == 0) {
               m.toggle();
               return true;
            }

            if (button == 1 && this.field_22787 != null) {
               String n = m.getName();
               if (m instanceof Esp || m instanceof Tracers) {
                  this.field_22787.method_1507(new RenderSettingsScreen(this));
               } else if ("ItemESP".equals(n)) {
                  this.field_22787.method_1507(new ItemEspSettingsScreen(this));
               } else if ("NameProtect".equals(n)) {
                  this.field_22787.method_1507(new NameProtectSettingsScreen(this));
               } else if (this.hasSettings(m)) {
                  this.field_22787.method_1507(new ModuleSettingsScreen(this, m));
               }

               return true;
            }
         }

         ry += 28;
      }

      return super.method_25402(mx, my, button);
   }

   public boolean method_25406(double mx, double my, int button) {
      this.drag = false;
      return super.method_25406(mx, my, button);
   }

   public boolean method_25403(double mx, double my, int button, double dx, double dy) {
      if (this.drag) {
         x = (int)mx - this.dragX;
         y = (int)my - this.dragY;
         return true;
      } else {
         return super.method_25403(mx, my, button, dx, dy);
      }
   }

   public boolean method_25401(double mx, double my, double h, double v) {
      this.fillShown();
      if (v > 0.0) {
         this.scroll = Math.max(0, this.scroll - 1);
      } else if (v < 0.0) {
         this.scroll = Math.min(Math.max(0, this.shown.size() - 9), this.scroll + 1);
      }

      return true;
   }

   public boolean method_25421() {
      return false;
   }
}
