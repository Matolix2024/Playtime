package de.matolix.playtime.gui;

import de.matolix.playtime.Main;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.luckperms.api.model.user.User;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.OfflinePlayer;
import org.bukkit.Statistic;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

import java.util.ArrayList;
import java.util.List;

public class PlaytimeGUI {
    private final Main plugin;

    public PlaytimeGUI(Main plugin) {
        this.plugin = plugin;
    }

    public void openGUI(Player player) {
        int size = this.plugin.getConfig().getInt("gui-settings.size", 27);
        String title = this.plugin.getConfig().getString("gui-settings.title", "<dark_purple>Playtime");

        Inventory inv = Bukkit.createInventory(player, size, MiniMessage.miniMessage().deserialize(title));

        int playercount = null;

        List<OfflinePlayer> players = new ArrayList<>();
        for (OfflinePlayer target : Bukkit.getOfflinePlayers()) {
            if (target.getName() != null) {
                players.add(target);
            }
        }

        players.sort((p1, p2) -> Integer.compare(
                p2.getStatistic(Statistic.PLAY_ONE_MINUTE),
                p1.getStatistic(Statistic.PLAY_ONE_MINUTE)
        ));


        for (OfflinePlayer target : players) {
            if (inv.firstEmpty() == -1) break;

            ItemStack item = new ItemStack(Material.PLAYER_HEAD);
            SkullMeta meta = (SkullMeta) item.getItemMeta();

            meta.setOwningPlayer(target);

            String rank = "";

            if (this.plugin.getLuckPerms() != null) {
                User lpUser = this.plugin.getLuckPerms().getUserManager().getUser(target.getUniqueId());
                if (lpUser != null) {
                    String prefix = lpUser.getCachedData().getMetaData().getPrefix();
                    if (prefix != null) {
                        MiniMessage.miniMessage().deserialize(rank);
                    }
                }
            }

            long ticks = target.getStatistic(Statistic.PLAY_ONE_MINUTE);
            String time = formatTime(ticks);

            String displayName = this.plugin.getConfig()
                    .getString("player-settings.displayname", "<yellow>{player}")
                    .replace("{player}", target.getName())
                    .replace("{time}", time)
                    .replace("{rank}", rank);
            meta.displayName(MiniMessage.miniMessage().deserialize(displayName));

            List<String> configLore = this.plugin.getConfig().getStringList("player-settings.lore");
            List<Component> lore = new ArrayList<>();
            for (String line : configLore) {
                String formattedLine = line
                        .replace("{player}", target.getName())
                        .replace("{time}", time)
                        .replace("{rank}", rank);
                lore.add(MiniMessage.miniMessage().deserialize(formattedLine));
            }
            meta.lore(lore);

            item.setItemMeta(meta);
            inv.addItem(item);

            playercount++;
        }

        player.openInventory(inv);
    }

    private String formatTime(long ticks) {
        long totalSeconds = ticks / 20;
        long days = totalSeconds / 86400;
        long hours = (totalSeconds % 86400) / 3600;
        long minutes = (totalSeconds % 3600) / 60;

        String format = this.plugin.getConfig().getString("format.time-format", "{days}d {hours}h {minutes}m");

        return format
                .replace("{days}", String.valueOf(days))
                .replace("{hours}", String.valueOf(hours))
                .replace("{minutes}", String.valueOf(minutes));
    }
}