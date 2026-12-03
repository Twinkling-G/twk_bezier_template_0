package com.twinkling.bezierTemplate.ui.bukkit;

import java.util.List;

import org.bukkit.Particle;

import com.twinkling.math.Vector3D;

public class DrawEntry {
	public Particle particle;
	public List<Vector3D> points;
	public int count;
	public double offsetX;
	public double offsetY;
	public double offsetZ;
	public double extra;
	
	public DrawEntry(Particle particle, List<Vector3D> points) {
		this.particle = particle;
		this.points = points;
		this.count = 1;
		this.offsetX = 0;
		this.offsetY = 0;
		this.offsetZ = 0;
		this.extra = 0;
	}
	
	public DrawEntry(Particle particle, List<Vector3D> points, double r, double g, double b) {
		this.particle = particle;
		this.points = points;
		if(particle.equals(Particle.REDSTONE)) {
			count = 0;
			offsetX = r == 0 ? 0.001 : r;
			offsetY = g == 0 ? 0.001 : g;
			offsetZ = b == 0 ? 0.001 : b;
			extra = 1;
		}else {
			count = 1;
			offsetX = 0;
			offsetY = 0;
			offsetZ = 0;
			extra = 0;
		}
	}
}
