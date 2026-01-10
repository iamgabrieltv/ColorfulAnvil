package dev.iamgabriel.ColorfulAnvil;

import io.papermc.paper.event.player.AsyncChatEvent;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import org.bstats.bukkit.Metrics;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

public class Plugin extends JavaPlugin implements Listener {
    @Override
    public void onEnable() {
        saveDefaultConfig();
        Bukkit.getPluginManager().registerEvents(this, this);

        int pluginId = 28790;
        Metrics metrics = new Metrics(this, pluginId);

        getComponentLogger().info(Component.text("ColorfulAnvil has been enabled successfully!", NamedTextColor.GREEN));
    }

    @EventHandler
    public void onPrepareAnvil(PrepareAnvilEvent event) {
        if (getConfig().getBoolean("enable-anvils")) {
            AnvilInventory inventory = event.getInventory();
            ItemStack result = inventory.getResult();

            if (result != null && result.hasItemMeta()) {
                ItemMeta meta = result.getItemMeta();

                if (meta.hasCustomName()) {
                    Component customNameComponent = meta.customName();
                    String customName = PlainTextComponentSerializer.plainText().serialize(customNameComponent);
                    Component parsed = MiniMessage.miniMessage().deserialize(customName);

                    meta.customName(parsed);
                    result.setItemMeta(meta);
                    event.setResult(result);
                }
            }
        }
    }

    @EventHandler(priority = EventPriority.LOWEST) // Run first to allow other plugins to customize still
    public void onAsyncChat(AsyncChatEvent event) {
        if (getConfig().getBoolean("enable-chat")) {
            Component messageComponent = event.message();
            String message = PlainTextComponentSerializer.plainText().serialize(messageComponent);
            Component parsed = MiniMessage.miniMessage().deserialize(message);
            event.message(parsed);
        }
    }
}
