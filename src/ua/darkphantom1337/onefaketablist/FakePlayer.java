/*
 * @Author DarkPhantom1337
 * @Version 1.0.0
 */
package ua.darkphantom1337.onefaketablist;

import java.util.Objects;
import java.util.UUID;

public class FakePlayer {

	private String prefix;
	private String chatprefix;
	private String tabname;
	private String chatname;
	private String realname;
	private String suffix;
	private String chatsuffix;
	private UUID uuid;
	private Boolean isOnline;
	private Integer playedTime;
	private Integer ping;

	public FakePlayer(String prefix,String realname, String tabname, String chatname, String suffix, Integer ping) {
		this.prefix = prefix.replaceAll("&", "§");
		this.tabname = tabname.replaceAll("&", "§");
		this.chatname = chatname.replaceAll("&", "§");
		this.realname = realname.replaceAll("&", "§");
		this.suffix = suffix.replaceAll("&", "§");
		this.uuid = UUID.nameUUIDFromBytes(("OfflinePlayer:" + realname).getBytes());
		this.isOnline = false;
		this.playedTime = 0;
		this.ping = ping;
	}

	public String getPrefix() {
		return prefix;
	}

	public String getChatPrefix() {
		return chatprefix;
	}

	public String getRealName() {
		return realname;
	}
	
	public String getTabName() {
		return tabname;
	}
	
	public String getChatName() {
		return chatname;
	}

	public UUID getUUID() {
		return uuid;
	}

	public String getSuffix() {
		return suffix;
	}

	public String getChatSuffix() {
		return chatsuffix;
	}

	public Boolean isOnline() {
		return isOnline;
	}

	public FakePlayer setOnline(Boolean value) {
		isOnline = value;
		return this;
	}

	public FakePlayer setChatPrefix(String value) {
		chatprefix = value;
		return this;
	}

	public FakePlayer setChatSuffix(String value) {
		chatsuffix = value;
		return this;
	}

	public Integer getPlayedTime() {
		return playedTime;
	}

	public FakePlayer setPlayerTime(Integer value) {
		this.playedTime = value;
		return this;
	}

	public Integer getPing() {
		return ping;
	}

	public FakePlayer setPing(Integer value) {
		this.ping = value;
		return this;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		FakePlayer that = (FakePlayer) o;
		return Objects.equals(getRealName(), that.getRealName());
	}

	@Override
	public int hashCode() {
		return Objects.hash(getRealName());
	}

	@Override
	public String toString() {
		return "FakePlayer{" + "prefix='" + prefix + '\'' + ", name='" + realname + '\'' + ", suffix='" + suffix + '\''
				+ '}';
	}
}
