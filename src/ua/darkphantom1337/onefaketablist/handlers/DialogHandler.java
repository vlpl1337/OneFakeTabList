/*
 * @Author DarkPhantom1337
 * @Version 1.0.0
 */
package ua.darkphantom1337.onefaketablist.handlers;

import java.util.List;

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
		List<String> values = plugin.cfg.getListValue("EnabledDialogs");
		if (plugin.enabled_dialogs.isEmpty()) {
			if (values.size() > 0) {
				String one = values.get(0);
				plugin.enabled_dialogs.put("1", new Dialog(one, plugin, true));
				plugin.last_dialogs_id.add(one);
				if (values.size() >= 2) {
					plugin.nextdialogid = values.get(1);
				}
			}
			return;
		} else {
			if (plugin.enabled_dialogs.get("1").isEnd()) {
				plugin.enabled_dialogs.clear();
				String nextid = plugin.nextdialogid;
				if (!nextid.equals("none")) {
					plugin.enabled_dialogs.put("1", new Dialog(nextid, plugin, true));
					plugin.last_dialogs_id.add(nextid);
					Boolean is_new = false;
					for (String s : values) {
						if (!plugin.last_dialogs_id.contains(s)) {
							plugin.nextdialogid = s;
							is_new = false;
							break;
						}
						is_new = true;
					}
					if (is_new) {
						plugin.nextdialogid = values.get(0);
						plugin.last_dialogs_id.clear();
					}
				} else {
					String one = values.get(0);
					plugin.enabled_dialogs.put("1", new Dialog(one, plugin, true));
					plugin.last_dialogs_id.add(one);
					if (values.size() == 2)
						plugin.nextdialogid = values.get(1);
				}
			}
		}
	}

}
