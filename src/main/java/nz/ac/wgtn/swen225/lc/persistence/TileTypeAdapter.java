package nz.ac.wgtn.swen225.lc.persistence;

import java.io.IOException;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;

public class TileTypeAdapter extends TypeAdapter<Tile> {

	@Override
	public void write(JsonWriter out, Tile value) throws IOException {
		out.value(value.toString());
	}

	@Override
	public Tile read(JsonReader in) throws IOException {
		// TODO Auto-generated method stub
		return null;
	}
	
}
