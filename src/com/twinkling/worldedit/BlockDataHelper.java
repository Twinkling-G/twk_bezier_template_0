package com.twinkling.worldedit;

import com.sk89q.worldedit.blocks.BlockData;

public class BlockDataHelper{
	public static int rotate90(int type, int data) {
		switch(type) {
		case 183:
		case 184:
		case 185:
		case 186:
		case 187:
			return data + 1 & 0x3 | data & 0xFFFFFFFC;
		default :return BlockData.rotate90(type, data);
		}
		
	}
	
	public static int rotate90Reverse(int type, int data) {
		switch(type) {
		case 183:
		case 184:
		case 185:
		case 186:
		case 187:
				
			return data + 1 & 0x3 | data & 0xFFFFFFFC;
		default :return BlockData.rotate90Reverse(type, data);
		}
	}
}
