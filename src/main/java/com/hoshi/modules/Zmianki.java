package com.hoshi.modules;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_465;
import net.minecraft.class_9290;
import net.minecraft.class_9334;

public class Zmianki extends Module {
   public static int targetPercent = 50;
   private static final Pattern PCT = Pattern.compile("(\\d{1,3})\\s*%");
   private int cool;
   private int lastSeen = -1;
   private int sameTicks;
   private boolean done;

   public Zmianki() {
      super("Zmianki");
   }

   public String modeName() {
      return targetPercent + "%+";
   }

   @Override
   public void onEnable() {
      this.cool = 0;
      this.done = false;
      this.lastSeen = -1;
      this.sameTicks = 0;
      if (this.mc.field_1724 != null) {
         this.mc.field_1724.method_7353(class_2561.method_43470("Zmianki: klika az bedzie " + targetPercent + "% lub wiecej"), false);
      }
   }

   @Override
   public void onTick() {
      if (this.mc.field_1724 != null && this.mc.field_1761 != null) {
         if (!(this.mc.field_1755 instanceof class_465<?> screen)) {
            this.done = false;
            this.lastSeen = -1;
            this.sameTicks = 0;
         } else if (!this.done) {
            if (this.cool > 0) {
               this.cool--;
            } else {
               int itemPct = this.readPercent(screen);
               if (itemPct >= targetPercent) {
                  this.done = true;
                  this.mc.field_1724.method_7353(class_2561.method_43470("Zmianki: jest " + itemPct + "% (>= " + targetPercent + "%) â stop"), true);
               } else {
                  if (itemPct >= 0) {
                     if (itemPct == this.lastSeen) {
                        this.sameTicks++;
                     } else {
                        this.sameTicks = 0;
                        this.lastSeen = itemPct;
                     }
                  }

                  class_1703 handler = screen.method_17577();
                  int buttonSlot = -1;

                  for (int i = 0; i < handler.field_7761.size(); i++) {
                     class_1799 stack = ((class_1735)handler.field_7761.get(i)).method_7677();
                     if (!stack.method_7960() && this.isEnchantButton(stack)) {
                        buttonSlot = i;
                        break;
                     }
                  }

                  if (buttonSlot < 0) {
                     if (this.sameTicks > 40) {
                        this.done = true;
                        this.mc.field_1724.method_7353(class_2561.method_43470("Zmianki: brak przycisku / koniec zaczarowan"), true);
                     }
                  } else {
                     this.mc.field_1761.method_2906(handler.field_7763, buttonSlot, 0, class_1713.field_7790, this.mc.field_1724);
                     this.cool = 8;
                     if (itemPct >= 0) {
                        this.mc.field_1724.method_7353(class_2561.method_43470("Zmianki: " + itemPct + "% < " + targetPercent + "% â klik"), true);
                     }
                  }
               }
            }
         }
      }
   }

   private int readPercent(class_465<?> screen) {
      int itemPct = this.percentFrom(this.mc.field_1724.method_6047());
      if (itemPct < 0) {
         for (int i = 0; i < 9; i++) {
            int p = this.percentFrom(this.mc.field_1724.method_31548().method_5438(i));
            if (p >= 0) {
               return p;
            }
         }
      }

      if (itemPct < 0) {
         class_1703 handler = screen.method_17577();

         for (int i = 0; i < handler.field_7761.size(); i++) {
            int p = this.percentFrom(((class_1735)handler.field_7761.get(i)).method_7677());
            if (p >= 0) {
               return p;
            }
         }
      }

      return itemPct;
   }

   private boolean isEnchantButton(class_1799 stack) {
      String name = stack.method_7964().getString().toLowerCase(Locale.ROOT);
      String all = name + " " + this.loreText(stack).toLowerCase(Locale.ROOT);
      boolean dye = stack.method_31574(class_1802.field_8345)
         || stack.method_31574(class_1802.field_8759)
         || stack.method_31574(class_1802.field_8273)
         || stack.method_31574(class_1802.field_8632)
         || name.contains("barwnik")
         || all.contains("zaczaruj")
         || all.contains("enchant");
      return dye
         && (
            all.contains("zaczaruj")
               || all.contains("przedmiot")
               || all.contains("enchant")
               || stack.method_31574(class_1802.field_8345)
               || stack.method_31574(class_1802.field_8759)
         );
   }

   private int percentFrom(class_1799 stack) {
      if (stack != null && !stack.method_7960()) {
         String t = (stack.method_7964().getString() + " " + this.loreText(stack)).toLowerCase(Locale.ROOT);
         Matcher m = PCT.matcher(t);
         int last = -1;

         while (m.find()) {
            try {
               last = Integer.parseInt(m.group(1));
            } catch (Exception var6) {
            }
         }

         return last >= 0 && last <= 100 ? last : -1;
      } else {
         return -1;
      }
   }

   private String loreText(class_1799 stack) {
      StringBuilder sb = new StringBuilder();
      class_9290 lore = (class_9290)stack.method_57824(class_9334.field_49632);
      if (lore != null) {
         for (class_2561 line : lore.comp_2400()) {
            sb.append(line.getString()).append(' ');
         }
      }

      return sb.toString();
   }
}
