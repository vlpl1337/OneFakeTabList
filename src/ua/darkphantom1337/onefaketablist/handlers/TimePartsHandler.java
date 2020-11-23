/*
 * @Author DarkPhantom1337
 * @Version 1.0.0
 */
package ua.darkphantom1337.onefaketablist.handlers;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitRunnable;

import ua.darkphantom1337.onefaketablist.Main;

public class TimePartsHandler extends BukkitRunnable {

	public Main plugin;

	public TimePartsHandler(Main plugin, Integer delay, Integer period) {
		this.plugin = plugin;
		this.runTaskTimer(plugin, delay, period);
	}

	@Override
	public void run() {
		for (String time_part : plugin.cfg.getEnabledTimeParts()) {
			try {
				String time = plugin.cfg.getTimeSettings(time_part + ".Time"), temp = "",
						players = plugin.cfg.getTimeSettings(time_part + ".MinMaxPlayers");
				if (time.contains("/")) {
					for (int i = Integer.parseInt(time.split("/")[0]); i <= Integer.parseInt(time.split("/")[1]); i++)
						temp += i + ",";
					time = temp;
				}
				if (time.contains(new SimpleDateFormat("HH").format(new Date()))) {
					String[] pcount = players.split("/");
					plugin.setMinFakePlayer(Integer.parseInt(pcount[0]));
					plugin.setMaxFakePlayer(Integer.parseInt(pcount[1]));
					break;
				}
			} catch (Exception e) {
				Bukkit.getConsoleSender().sendMessage("§a[§eOFT§f] -> §cError in time handler TimePart[" + time_part
						+ "]! \nError:" + e.getLocalizedMessage());
				continue;
			}
		}
	}
 
}
