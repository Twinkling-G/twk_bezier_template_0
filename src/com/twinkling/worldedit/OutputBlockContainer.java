package com.twinkling.worldedit;

import com.sk89q.worldedit.Vector;
import com.sk89q.worldedit.blocks.BaseBlock;

public interface OutputBlockContainer {
	void setBlock(Vector point, BaseBlock block);
}
