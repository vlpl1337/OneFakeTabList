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

public class FakeJoinHandler extends BukkitRunnable {

	public Main plugin;

	public FakeJoinHandler(Main plugin, Integer delay, Integer period) {
		this.plugin = plugin;
		this.runTaskTimer(plugin, delay, period);
	} 

	@Override
	public void run() {
		try {
			List<FakePlayer> enabled_players = plugin.getEnabledFakePlayers();
			if (!enabled_players.isEmpty()) {
				if (plugin.getSecondsToNextAdd() <= 0
						&& plugin.getOnlineFakePlayers().size() < plugin.getMaxFakePlayer()) {
					if (Bukkit.getOnlinePlayers().size() >= 0) {
						Integer added = 0;
						Collections.shuffle(enabled_players);
						for (FakePlayer p : enabled_players) {
							try {
								if (added < plugin.getJoinAmount()) {
									if (!p.isOnline()) {
										String joinmsg = plugin
												.replaceValues(plugin.cfg.getStringValue("JoinSettings.Msg"), p);
										if (!joinmsg.equals("none"))
											Bukkit.broadcastMessage(joinmsg);
										p.setOnline(true);
										plugin.faketab.showPlayerToAll(p);
										plugin.addOnlineFakePlayer(p);
										added++;
									}
								} else
									break;
							} catch (Exception e) {
								Bukkit.getConsoleSender().sendMessage("§a[§eOFT§f] -> §cError in joing FakePlayer["
										+ p.getRealName() + "]!\nError:" + e.getLocalizedMessage());
							}
						}
						plugin.setSecondsToNextAdd(plugin.getDefaultDelayToAdd());
					}
				} else
					plugin.setSecondsToNextAdd(plugin.getSecondsToNextAdd() - 1);
			}
		} catch (Exception e) {
			Bukkit.getConsoleSender()
					.sendMessage("�a[�eOFT�f] -> �cError in JoinHandler!" + "\nError:" + e.getLocalizedMessage());
		}
	}
}
