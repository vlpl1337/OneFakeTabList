/*
 * @Author DarkPhantom1337
 * @Version 1.0.0
 */
package ua.darkphantom1337.onefaketablist.handlers;

import java.util.Collections;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

import ua.darkphantom1337.onefaketablist.FakePlayer;
import ua.darkphantom1337.onefaketablist.Main;

public class FakeQuitHandler extends BukkitRunnable {

	public Main plugin;

	public FakeQuitHandler(Main plugin, Integer delay, Integer period) {
		this.plugin = plugin;
		this.runTaskTimer(plugin, delay, period);
	}

	@Override
	public void run() {
		try {
			List<FakePlayer> online_players = plugin.getEnabledFakePlayers();
			if (!online_players.isEmpty()) {
				if (plugin.getSecondsToNextRemove() <= 0
						&& plugin.getOnlineFakePlayers().size() > plugin.getMinFakePlayer()) {
					if (Bukkit.getOnlinePlayers().size() != 0) {
						Integer removed = 0;
						Collections.shuffle(online_players);
						for (FakePlayer p : online_players) {
							try {
								if (removed < plugin.getQuitAmount()) {
									if (p.isOnline()) {
										String quitmsg = plugin
												.replaceValues(plugin.cfg.getStringValue("QuitSettings.Msg"), p);
										if (!quitmsg.equals("none"))
											Bukkit.broadcastMessage(quitmsg);
										p.setOnline(false);
										p.setPlayerTime(0);
										plugin.faketab.hidePlayerToAll(p);
										plugin.removeOnlineFakePlayer(p);
										removed++;
									}
								} else
									break;
							} catch (Exception e) {
								Bukkit.getConsoleSender().sendMessage("§a[§eOFT§f] -> §cError in quit FakePlayer["
										+ p.getName() + "]!\nError:" + e.getLocalizedMessage());
							}
						}
						plugin.setSecondsToNextRemove(plugin.getDefaultDelayToRemove());
					}
				} else
					plugin.setSecondsToNextRemove(plugin.getSecondsToNextRemove() - 1);

			}
		} catch (Exception e) {
			Bukkit.getConsoleSender()
					.sendMessage("§a[§eOFT§f] -> §cError in QuitHandler!\nError:" + e.getLocalizedMessage());
		}
	}

}
