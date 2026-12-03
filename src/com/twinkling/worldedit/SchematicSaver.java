package com.twinkling.worldedit;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

import com.sk89q.worldedit.Vector;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.blocks.BaseBlock;
import com.sk89q.worldedit.extent.clipboard.BlockArrayClipboard;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardFormat;
import com.sk89q.worldedit.extent.clipboard.io.ClipboardWriter;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.world.World;

public class SchematicSaver implements OutputBlockContainer {
	protected static class BlockOperation{
		public Vector point;
		public BaseBlock block;
		public BlockOperation(Vector point, BaseBlock block) {
			this.point = point;
			this.block = block;
		}
		
		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			BlockOperation other = (BlockOperation) obj;
			return Objects.equals(block, other.block) && Objects.equals(point, other.point);
		}
	}
	
	private World world;
	private Set<BlockOperation> blockOperations = new HashSet<>();
	
	public SchematicSaver(World world) {
		super();
		this.world = world;
	}

	@Override
	public void setBlock(Vector point, BaseBlock block) {
		blockOperations.add(new BlockOperation(point.floor(), block));
	}

	public void save(File schematicFile) throws IOException, WorldEditException {
		BufferedOutputStream schematic = new BufferedOutputStream(new FileOutputStream(schematicFile));
		if(blockOperations.size() == 0){
			schematic.close();
			return;	
		}
		
		Vector point = blockOperations.iterator().next().point;
		double minX = point.getX();
		double maxX = minX;
		double minY = point.getY();
		double maxY = minY;
		double minZ = point.getZ();
		double maxZ = minZ;
		for(BlockOperation op : blockOperations) {
			point = op.point;
			double x = point.getX();
			double y = point.getY();
			double z = point.getZ();

			if(x > maxX){
				maxX = x;
			}else if(x < minX){
				minX = x;
			}
			if(y > maxY){
				maxY = y;
			}else if(y < minY){
				minY = y;
			}
			if(z > maxZ){
				maxZ = z;
			}else if(z < minZ){
				minZ = z;
			}
		}

		Vector minPoint = new Vector(minX, minY, minZ);
		Vector maxPoint = new Vector(maxX, maxY, maxZ);
		Clipboard clipboard = new BlockArrayClipboard(new CuboidRegion(minPoint,maxPoint));
		for(BlockOperation op : blockOperations) {
			clipboard.setBlock(op.point, op.block);
		}

		ClipboardFormat format = ClipboardFormat.findByAlias("schematic");
		ClipboardWriter writer = format.getWriter(schematic);
		writer.write(clipboard, world.getWorldData());
		writer.close();
	}

}
