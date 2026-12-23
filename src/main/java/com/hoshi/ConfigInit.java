package com.hoshi;
import com.hoshi.modules.*;
import java.util.function.Supplier;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
public class ConfigInit implements ClientModInitializer {
 private static boolean loaded; private static int cooldown;
 public void onInitializeClient(){ensure("FreeCam",FreeCam::new);ensure("Breadcrumbs",Breadcrumbs::new);ensure("ArrayList",ArrayListHud::new);ClientTickEvents.END_CLIENT_TICK.register(client->{if(!loaded){Config.load();loaded=true;}if(++cooldown>=100){Config.save();cooldown=0;}});System.out.println("[Hoshi] ConfigInit ready");}
 private void ensure(String n,Supplier<Module> s){for(Module m:HoshiClient.MODULES)if(n.equals(m.getName()))return;HoshiClient.MODULES.add(s.get());}
}
