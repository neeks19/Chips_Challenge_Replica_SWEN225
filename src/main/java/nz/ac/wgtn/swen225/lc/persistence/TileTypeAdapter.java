package nz.ac.wgtn.swen225.lc.persistence;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;

/**
 * Adapter to turn the tiles into their respective toString() name for saving.
 *
 * @author Matthew Huang 300660875
 */
public class TileTypeAdapter extends TypeAdapter<Tile> {
  @Override
  public void write(JsonWriter out, Tile value) throws IOException {
    out.value(value.toString());
  }

  @Override
  public Tile read(JsonReader in) throws IOException {
    return null;
  }
}
