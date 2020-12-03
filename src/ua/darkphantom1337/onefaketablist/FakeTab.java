/*
 * @Author DarkPhantom1337
 * @Version 1.0.0
 */
package ua.darkphantom1337.onefaketablist;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolManager;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.wrappers.EnumWrappers;
import com.comphenix.protocol.wrappers.PlayerInfoData;
import com.comphenix.protocol.wrappers.WrappedChatComponent;
import com.comphenix.protocol.wrappers.WrappedGameProfile;
import com.google.common.collect.Lists;

import org.bukkit.Bukkit;

import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;

import java.lang.reflect.InvocationTargetException;
import java.util.*;;

public class FakeTab {

	private Plugin plugin;
	private ProtocolManager protocolManager;

	public FakeTab(Plugin plugin, ProtocolManager protocolManager) {
		this.plugin = plugin;
		this.protocolManager = protocolManager;
	}

	public void showPlayer(FakePlayer fakePlayer, Collection<? extends Player> players) {
		PacketContainer playerInfo = new PacketContainer(PacketType.Play.Server.PLAYER_INFO);
		playerInfo.getPlayerInfoAction().write(0, EnumWrappers.PlayerInfoAction.ADD_PLAYER);
		WrappedGameProfile gameProfile = new WrappedGameProfile(fakePlayer.getUUID(), fakePlayer.getRealName());
		PlayerInfoData playerInfoData = new PlayerInfoData(gameProfile, fakePlayer.getPing(),
				EnumWrappers.NativeGameMode.NOT_SET, WrappedChatComponent.fromText(fakePlayer.getRealName()));
		playerInfo.getPlayerInfoDataLists().write(0, Lists.newArrayList(playerInfoData));
		PacketContainer setPrefix = new PacketContainer(PacketType.Play.Server.PLAYER_INFO);
		setPrefix.getPlayerInfoAction().write(0, EnumWrappers.PlayerInfoAction.UPDATE_DISPLAY_NAME);
		String tabss = "" + (!fakePlayer.getPrefix().equals("none") ? fakePlayer.getPrefix() + " " : "").toString()
				+ fakePlayer.getTabName()
				+ (!fakePlayer.getSuffix().equals("none") ? " " + fakePlayer.getSuffix() : "").toString();
		PlayerInfoData playerInfoDataPrefix = new PlayerInfoData(gameProfile, fakePlayer.getPing(),
				EnumWrappers.NativeGameMode.NOT_SET, WrappedChatComponent.fromText(tabss));
		setPrefix.getPlayerInfoDataLists().write(0, Lists.newArrayList(playerInfoDataPrefix));
		for (Player player : players) {
			try {
				protocolManager.sendServerPacket(player, playerInfo);
			} catch (InvocationTargetException e) {
				throw new RuntimeException(e);
			}
			new BukkitRunnable() {
				@Override
				public void run() {
					try {
						protocolManager.sendServerPacket(player, setPrefix);
					} catch (InvocationTargetException e) {
						throw new RuntimeException(e);
					}
				}
			}.runTaskLater(plugin, 7);
		}

	}

	public void showPlayerToAll(FakePlayer fakePlayer) {
		showPlayer(fakePlayer, Bukkit.getOnlinePlayers());
	}

	public void hidePlayer(FakePlayer fakePlayer, Collection<? extends Player> players) {
		PacketContainer playerInfo = new PacketContainer(PacketType.Play.Server.PLAYER_INFO);
		playerInfo.getPlayerInfoAction().write(0, EnumWrappers.PlayerInfoAction.REMOVE_PLAYER);
		WrappedGameProfile gameProfile = new WrappedGameProfile(fakePlayer.getUUID(), fakePlayer.getRealName());
		PlayerInfoData playerInfoData = new PlayerInfoData(gameProfile, 1, EnumWrappers.NativeGameMode.NOT_SET,
				WrappedChatComponent.fromText(fakePlayer.getRealName()));
		playerInfo.getPlayerInfoDataLists().write(0, Lists.newArrayList(playerInfoData));
		for (Player player : players) {
			try {
				protocolManager.sendServerPacket(player, playerInfo);
			} catch (InvocationTargetException e) {
				throw new RuntimeException(e);
			}
		}

	}

	public void hidePlayerToAll(FakePlayer fakePlayer) {
		hidePlayer(fakePlayer, Bukkit.getOnlinePlayers());
	}

}
