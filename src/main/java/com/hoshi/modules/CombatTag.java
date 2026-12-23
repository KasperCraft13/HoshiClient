package com.hoshi.modules;

import java.util.Locale;
import net.minecraft.class_2561;
import net.minecraft.class_310;

public final class CombatTag {
   private static long lastTagMs;
   private static final long HOLD_MS = 1500L;

   private CombatTag() {
   }

   public static void onOverlay(class_2561 text) {
      if (text != null) {
         String s = text.getString().toLowerCase(Locale.ROOT);
         if (!s.isEmpty()) {
            if (s.contains("walk")
               || s.contains("combat")
               || s.contains("antylog")
               || s.contains("anti-log")
               || s.contains("anti log")
               || s.contains("podczas walki")
               || s.contains("w trakcie walki")
               || s.contains("jesteÅ w walce")
               || s.contains("jestes w walce")
               || s.contains("nie moÅ¼esz siÄ wylogowaÄ")
               || s.contains("nie mozesz sie wylogowac")
               || s.contains("combat tag")
               || s.contains("pvp") && s.contains("tag")
               || s.contains("logout") && (s.contains("block") || s.contains("nie"))) {
               lastTagMs = System.currentTimeMillis();
            }
         }
      }
   }

   public static boolean active() {
      return System.currentTimeMillis() - lastTagMs < 1500L;
   }

   public static boolean activeSoft(class_310 mc) {
      return active();
   }
}
