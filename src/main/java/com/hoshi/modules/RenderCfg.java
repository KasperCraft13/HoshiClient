package com.hoshi.modules;

public class RenderCfg {
   public static boolean showPlayers = true;
   public static boolean showMobs = true;
   public static boolean showFriends = true;
   public static boolean showNeutral = true;
   public static int playerColor = 16777215;
   public static int mobColor = 16724016;
   public static int friendColor = 3211056;
   public static int neutralColor = 16769072;
   public static float tracerWidth = 1.0F;
   private static final int[] COLORS = new int[]{16777215, 16724016, 3211056, 3182847, 16769072, 16724223, 16747040};
   private static final float[] WIDTHS = new float[]{0.5F, 1.0F, 1.5F, 2.0F, 3.0F};

   public static int next(int cur) {
      for (int i = 0; i < COLORS.length; i++) {
         if (COLORS[i] == cur) {
            return COLORS[(i + 1) % COLORS.length];
         }
      }

      return COLORS[0];
   }

   public static void nextWidth() {
      for (int i = 0; i < WIDTHS.length; i++) {
         if (Math.abs(WIDTHS[i] - tracerWidth) < 0.01F) {
            tracerWidth = WIDTHS[(i + 1) % WIDTHS.length];
            return;
         }
      }

      tracerWidth = 1.0F;
   }

   public static float r(int c) {
      return (c >> 16 & 0xFF) / 255.0F;
   }

   public static float g(int c) {
      return (c >> 8 & 0xFF) / 255.0F;
   }

   public static float b(int c) {
      return (c & 0xFF) / 255.0F;
   }

   public static int ri(int c) {
      return c >> 16 & 0xFF;
   }

   public static int gi(int c) {
      return c >> 8 & 0xFF;
   }

   public static int bi(int c) {
      return c & 0xFF;
   }
}
