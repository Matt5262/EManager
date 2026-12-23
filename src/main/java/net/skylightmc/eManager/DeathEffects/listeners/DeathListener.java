package net.skylightmc.eManager.DeathEffects.listeners;

import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Particle;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

public class DeathListener implements Listener {

    @EventHandler
    public void onDeath(PlayerDeathEvent e) {
        Player player = e.getPlayer();
        String deathMessage = "💀 " + player.getName() + " has died.";
        e.deathMessage(Component.text(deathMessage, NamedTextColor.RED));

        Sound soundEffect = Sound.sound(
            Key.key("entity.lightning_bolt.thunder"),
            Sound.Source.MASTER,
            1.0f,
            1.0f
        );

        for (Player p : Bukkit.getOnlinePlayers()) {
            p.playSound(soundEffect);
        }

        Location loc = player.getLocation();

        loc.getWorld().strikeLightningEffect(loc);

        loc.getWorld().spawnParticle(Particle.SMOKE, loc.add(0, 0.5, 0), 25, 0.4, 0.6, 0.4, 0.02);
    }
}
