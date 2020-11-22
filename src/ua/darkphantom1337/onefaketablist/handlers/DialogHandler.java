/*
 * @Author DarkPhantom1337
 * @Version 1.0.0
 */
package ua.darkphantom1337.onefaketablist.handlers;

import org.bukkit.scheduler.BukkitRunnable;

import ua.darkphantom1337.onefaketablist.Dialog;
import ua.darkphantom1337.onefaketablist.Main;

public class DialogHandler extends BukkitRunnable {

	public Main plugin;

	public DialogHandler(Main plugin, Integer delay, Integer period) {
		this.plugin = plugin;
		this.runTaskTimer(plugin, delay, period);
	}

	@Override
	public void run() {
		Boolean is_all_end = false;
		for (String s : plugin.cfg.getListValue("EnabledDialogs")) {
			if (plugin.enabled_dialogs.containsKey(s)) {
				if (plugin.enabled_dialogs.get(s).isEnd())
					is_all_end = true;
				else {
					if (is_all_end) {
						plugin.enabled_dialogs.put(s, new Dialog(s, plugin, true));
						is_all_end = false;
						break;
					} else break;
				}
			} else {
				plugin.enabled_dialogs.put(s, new Dialog(s, plugin, true));
				for (String s1 : plugin.cfg.getListValue("EnabledDialogs"))
					if (!s1.equals(s))
						plugin.enabled_dialogs.put(s1, new Dialog(s1, plugin, false));
				break;
			}
		}
		if (is_all_end) {
			String s = plugin.cfg.getListValue("EnabledDialogs").get(0);
			plugin.enabled_dialogs.put(s, new Dialog(s, plugin, true));
		}
	}

}
