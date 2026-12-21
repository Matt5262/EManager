package net.skylightmc.eManager.Freeze.listeners;

import net.skylightmc.eManager.Freeze.managers.FreezeManager;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerMoveEvent;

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
            if (manager.isEveryoneFrozen()) {
                manager.setFrozen(p, true);
            } else {
                manager.setException(p, true);
            }
        }
    }

    @EventHandler
    public void onPlayerMove(PlayerMoveEvent e) {
        Player p = e.getPlayer();
        if (!manager.isFrozen(p)) {
            return;
        }

        Location from = e.getFrom();
        Location to = e.getTo();

        boolean movedHorizontally = from.getX() != to.getX() || from.getZ() != to.getZ();

        if (movedHorizontally || to.getY() > from.getY()) {
            Location locked = new Location(
                    from.getWorld(),
                    from.getX(),
                    Math.min(from.getY(), to.getY()),
                    from.getZ(),
                    to.getYaw(),
                    to.getPitch()
            );
            e.setTo(locked);
        }
    }

}
