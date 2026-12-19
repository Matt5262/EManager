package net.skylightmc.eManager.Freeze.Listeners;

import net.skylightmc.eManager.Freeze.Managers.FreezeManager;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

// Class that makes sure every new player gets added to the exception list if they are not frozen and not already an exception...
// TODO: Make sure that players who are frozen and then leave the server, when they rejoin, they are still frozen.
// TODO: If everyone frozen is set to true, then when a player joins, they should be frozen as well.

public class FreezeListener implements Listener {

    private final FreezeManager manager;

    public FreezeListener(FreezeManager manager) {
        this.manager = manager;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent e) {
        Player p = e.getPlayer();
        if (!(manager.isException(p)) && !(manager.isFrozen(p))) {
            manager.setException(p, true);
        }
    }

}
