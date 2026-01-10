package dev.iamgabriel.ColorfulAnvil;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;

public class Plugin extends JavaPlugin implements Listener {
    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(this, this);
        getComponentLogger().info(Component.text("ColorfulAnvil has been enabled successfully!", NamedTextColor.GREEN));
    }
}
