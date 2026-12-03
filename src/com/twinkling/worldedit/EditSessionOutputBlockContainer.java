package com.twinkling.worldedit;

import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.Vector;
import com.sk89q.worldedit.blocks.BaseBlock;

public class EditSessionOutputBlockContainer implements OutputBlockContainer {
	private EditSession editSession;
	
	public EditSessionOutputBlockContainer(EditSession editSession) {
		this.editSession = editSession;
	}

	@Override
	public void setBlock(Vector point, BaseBlock block) {
		try {
			editSession.setBlock(point, block);
		} catch (MaxChangedBlocksException e) {

		}
	}
}
