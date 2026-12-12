package de.matolix.playtime;

import de.matolix.playtime.command.PlaytimeCommand;
import de.matolix.playtime.listener.InventoryClickListener;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import net.luckperms.api.LuckPerms;
import org.bukkit.Bukkit;
import org.bukkit.plugin.RegisteredServiceProvider;
import org.bukkit.plugin.java.JavaPlugin;

public final class Main extends JavaPlugin {

    private LuckPerms luckPerms;

    @Override
    public void onEnable() {
        saveDefaultConfig();


        if (getServer().getPluginManager().getPlugin("LuckPerms") != null) {
            RegisteredServiceProvider<LuckPerms> provider = Bukkit.getServicesManager().getRegistration(LuckPerms.class);
            if (provider != null) {
                this.luckPerms = provider.getProvider();
            }
        }

        this.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            event.registrar().register(new PlaytimeCommand(this).build(), "Opens the playtime GUI.");
        });

        getServer().getPluginManager().registerEvents(new InventoryClickListener(this), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }

    public LuckPerms getLuckPerms() {
        return this.luckPerms;
    }

}
