/*
 * @Author DarkPhantom1337
 * @Version 1.0.0
 */
package ua.darkphantom1337.onefaketablist.handlers;

import org.bukkit.scheduler.BukkitRunnable;

import ua.darkphantom1337.onefaketablist.FakePlayer;
import ua.darkphantom1337.onefaketablist.Main;

public class PlayedTimeHandler extends BukkitRunnable {

	public Main plugin;

	public PlayedTimeHandler(Main plugin, Integer delay, Integer period) {
		this.plugin = plugin;
		this.runTaskTimer(plugin, delay, period);
	}

	@Override
	public void run() {
		for (FakePlayer p : plugin.getOnlineFakePlayers())
			p.setPlayerTime(p.getPlayedTime() +1);
	}

}
