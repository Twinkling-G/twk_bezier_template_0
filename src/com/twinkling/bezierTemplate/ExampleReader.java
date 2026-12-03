package com.twinkling.bezierTemplate;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.sk89q.worldedit.Vector;
import com.sk89q.worldedit.blocks.BaseBlock;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.regions.Region;
import com.twinkling.worldedit.BlockDataHelper;

public class ExampleReader {
	private int ySize;
	private int xSize;
	private int zSize;
	private List<List<List<BaseBlock>>> blocksMatrix;

	public ExampleReader(Extent extent, boolean bigEndian, boolean passByAir, boolean asynchronous, int terminatorBlock){
		Vector minPoint = extent.getMinimumPoint();
		Vector maxPoint = extent.getMaximumPoint();
		Vector origin = minPoint;
		Region region = new CuboidRegion(minPoint, maxPoint);
		xSize = region.getWidth();
		ySize = region.getHeight();
		zSize = region.getLength();
		
		blocksMatrix = new ArrayList<>(ySize);
		for(int y = 0; y < ySize; y ++) {
			List<List<BaseBlock>> blocksArray = new ArrayList<>(xSize);
			for(int x = 0; x < xSize; x ++) {
				int remappedX = bigEndian ? xSize - 1 - x : x;
				List<BaseBlock> blocks = new ArrayList<>(zSize);
				boolean fullAir = true;
				for(int z = 0 ; z < zSize ; z ++){
					BaseBlock block = new BaseBlock(extent.getBlock(origin.add(remappedX, y, z)));
					int id = block.getId();
					if(asynchronous && id == terminatorBlock) break;
					if(!block.isAir()) {
						fullAir = false;
					}
					if(bigEndian){
						block.setData(BlockDataHelper.rotate90(id,BlockDataHelper.rotate90(id, block.getData())));
					}
					blocks.add(block);
				}
				blocksArray.add(passByAir && fullAir ? Collections.emptyList() : blocks);
			}
			blocksMatrix.add(blocksArray);
		}
	}

	public int getXSize(){
		return xSize;
	}

	public int getYSize(){
		return ySize;
	}

	public int getZSize(){
		return zSize;
	}

	public List<BaseBlock> getBlocks(int x, int y){
		return Collections.unmodifiableList(blocksMatrix.get(y).get(x));
	}
}
