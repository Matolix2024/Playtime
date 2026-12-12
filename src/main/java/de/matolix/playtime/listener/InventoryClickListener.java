package de.matolix.playtime.listener;

import de.matolix.playtime.Main;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;

public class InventoryClickListener implements Listener {
    private final Main plugin;

    public InventoryClickListener(Main plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        String title = this.plugin.getConfig().getString("gui-settings.title","<dark_purple>Playtime");

        if (event.getView().title().equals(MiniMessage.miniMessage().deserialize(title))) {
            event.setCancelled(true);
        }
    }
}
