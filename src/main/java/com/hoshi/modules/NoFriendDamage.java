package com.hoshi.modules;

public class NoFriendDamage extends Module {
   public static boolean active;

   public NoFriendDamage() {
      super("NoFriendDamage");
   }

   @Override
   public void onEnable() {
      active = true;
   }

   @Override
   public void onDisable() {
      active = false;
   }
}
