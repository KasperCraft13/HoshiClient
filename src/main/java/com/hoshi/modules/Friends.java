package com.hoshi.modules;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import net.minecraft.class_1657;

public class Friends {
   private static final Set<String> NAMES = new LinkedHashSet<>();
   private static final Path FILE = Path.of(System.getProperty("user.home"), ".minecraft", "config", "hoshi-friends.txt");

   public static boolean is(String name) {
      return name != null && NAMES.contains(name.toLowerCase(Locale.ROOT));
   }

   public static boolean is(class_1657 player) {
      return player != null && is(player.method_5477().getString());
   }

   public static void add(String name) {
      if (name != null && !name.isBlank()) {
         NAMES.add(name.toLowerCase(Locale.ROOT));
         save();
      }
   }

   public static void remove(String name) {
      if (name != null) {
         NAMES.remove(name.toLowerCase(Locale.ROOT));
         save();
      }
   }

   public static Set<String> all() {
      return NAMES;
   }

   private static void load() {
      try {
         if (!Files.exists(FILE)) {
            return;
         }

         for (String line : Files.readAllLines(FILE)) {
            if (!line.isBlank()) {
               NAMES.add(line.trim().toLowerCase(Locale.ROOT));
            }
         }
      } catch (IOException var2) {
      }
   }

   private static void save() {
      try {
         Files.createDirectories(FILE.getParent());
         Files.writeString(FILE, String.join(System.lineSeparator(), NAMES));
      } catch (IOException var1) {
      }
   }

   static {
      load();
   }
}
