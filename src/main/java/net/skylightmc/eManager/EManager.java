package net.skylightmc.eManager;

import net.skylightmc.eManager.DeathEffects.listeners.DeathListener;
import net.skylightmc.eManager.Freeze.commands.FreezeCommand;
import net.skylightmc.eManager.Freeze.listeners.FreezeListener;
import net.skylightmc.eManager.Freeze.managers.FreezeManager;
import net.skylightmc.eManager.Logger.listeners.LogListener;
import net.skylightmc.eManager.Logger.managers.LogManager;
import org.bukkit.plugin.java.JavaPlugin;

// Main class that runs the plugin, registers stuff and so on...

public final class EManager extends JavaPlugin {

    private FreezeManager manager;
    private LogManager logManager;

    @Override
    public void onEnable() {

        // Freeze
        this.manager = new FreezeManager();
        getCommand("freeze").setExecutor(new FreezeCommand(manager));
        getServer().getPluginManager().registerEvents(new FreezeListener(manager), this);

        // Logger
        this.logManager = new LogManager(this);
        getServer().getPluginManager().registerEvents(new LogListener(logManager), this);

        // DeathEffects
        getServer().getPluginManager().registerEvents(new DeathListener(), this);
    }
}
