package com.hoshi.modules;

import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_2561;

public class NameProtect extends Module {
   public static String fakeName = "Player";
   public static boolean active = false;
   public static String realName = "";
   private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("hoshiclient").resolve("nameprotect.txt");

   public NameProtect() {
      super("NameProtect");
   }

   private void loadName() {
      try {
         if (!Files.exists(FILE)) {
            Files.createDirectories(FILE.getParent());
            Files.writeString(FILE, "Player");
         }

         String s = Files.readString(FILE).trim();
         if (!s.isEmpty()) {
            fakeName = s.split("\n")[0].trim();
         }
      } catch (Exception var2) {
      }
   }

   @Override
   public void onEnable() {
      this.loadName();
      active = true;
      if (this.mc.field_1724 != null) {
         realName = this.mc.field_1724.method_7334().getName();
         this.mc.field_1724.method_7353(class_2561.method_43470("[NameProtect] " + realName + " -> " + fakeName), false);
      }
   }

   @Override
   public void onDisable() {
      active = false;
   }

   @Override
   public void onTick() {
      if (this.mc.field_1724 != null) {
         realName = this.mc.field_1724.method_7334().getName();
      }
   }

   public static String replace(String text) {
      if (!active || text == null || realName == null || realName.isEmpty()) {
         return text;
      } else {
         return text.contains(realName) ? text.replace(realName, fakeName) : text;
      }
   }
}
