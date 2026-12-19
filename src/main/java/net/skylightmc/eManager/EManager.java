package net.skylightmc.eManager;

import net.skylightmc.eManager.Freeze.Commands.FreezeCommand;
import net.skylightmc.eManager.Freeze.Listeners.FreezeListener;
import net.skylightmc.eManager.Freeze.Managers.FreezeManager;
import org.bukkit.plugin.java.JavaPlugin;

// Main class that runs the plugin, registers stuff and so on...

public final class EManager extends JavaPlugin {

    private FreezeManager manager;

    @Override
    public void onEnable() {
        this.manager = new FreezeManager();

        // Register commands
        getCommand("freeze").setExecutor(new FreezeCommand(manager));

        // Register events
        getServer().getPluginManager().registerEvents(new FreezeListener(manager), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
