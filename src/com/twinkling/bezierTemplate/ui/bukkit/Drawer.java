package com.twinkling.bezierTemplate.ui.bukkit;

import java.util.Collection;

import org.bukkit.Particle;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitRunnable;

import com.twinkling.math.Vector3D;

public class Drawer extends BukkitRunnable{	

	private Collection<User> users;
	
	
	public Drawer(Collection<User> users) {
		this.users = users;
	}
	
	
	public void setUsers(Collection<User> users) {
		this.users = users;
	}

	@Override
	public void run() {
		for(User user : users) {
			Player player = user.getPlayer();
			for(DrawEntryView drawEntry : user.getDrawEntries()){
				Particle particle = drawEntry.getParticle();
				int count = drawEntry.getCount();
				double offsetX = drawEntry.getOffsetX();
				double offsetY = drawEntry.getOffsetY();
				double offsetZ = drawEntry.getOffsetZ();
				double extra = drawEntry.getExtra();
				
				for(Vector3D point : drawEntry.getPoints()) {
					player.spawnParticle(particle, 
						point.getX(), point.getY(), point.getZ(),
						count, offsetX, offsetY, offsetZ, extra);
				}
			}
		}
	}
}
