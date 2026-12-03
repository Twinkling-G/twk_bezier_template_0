package com.twinkling.bezierTemplate.ui.bukkit;

import java.util.List;

import org.bukkit.Particle;

import com.twinkling.math.Vector3D;

public class DrawEntryView {
	private DrawEntry drawEntry;
	
	public DrawEntryView(DrawEntry drawEntry) {
		this.drawEntry = drawEntry;
	}
	public Particle getParticle() {
		return drawEntry.particle;
	}
	public List<Vector3D> getPoints() {
		return drawEntry.points;
	}
	public int getCount() {
		return drawEntry.count;
	}
	public double getOffsetX() {
		return drawEntry.offsetX;
	}
	public double getOffsetY() {
		return drawEntry.offsetY;
	}
	public double getOffsetZ() {
		return drawEntry.offsetZ;
	}
	public double getExtra() {
		return drawEntry.extra;
	}
}
