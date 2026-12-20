package fr.vakyum.flash;

import org.bukkit.plugin.java.JavaPlugin;

public final class FlashPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        getLogger().info("Plugin FLASH activé !");
    }

    @Override
    public void onDisable() {
        getLogger().info("Plugin FLASH désactivé !");
    }
}
