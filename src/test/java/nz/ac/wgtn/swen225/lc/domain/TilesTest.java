package nz.ac.wgtn.swen225.lc.domain;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitLockTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.ExitTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.FreeTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.InfoFieldTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.KeyTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.LockedDoorTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.Tile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.TreasureTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.VoidTile;
import nz.ac.wgtn.swen225.lc.domain.Tiles.WallTile;

public class TilesTest {

  record ManualListener(List<String> events) implements SoundEventListener{
    @Override
    public void playMove() {events.add("move");}
    @Override
    public void playPickup() {events.add("pickup treasure");}
    @Override
    public void playOpenDoor() {events.add("open");}
    @Override
    public void playLockedDoor() {events.add("locked");}
    @Override
    public void playKeyPickup() {events.add("pickup key");}
    @Override
    public void playStung() {}
    @Override
    public void playWin() {}
	@Override
	public void playAmbient() {}
    
  }
  
  Tile[][] layout = {
      { new WallTile(), new TreasureTile(), new TreasureTile() },
      { new WallTile(), new FreeTile(), new ExitTile() },
      { new WallTile(), new KeyTile(new Key(Colour.red)), new FreeTile() } };
  Maze m = new Maze(layout, 2);
  Inventory i = new Inventory();
  Chap c = new Chap(1, 1, m, i);
  Enemy e = new Enemy(1,1,m);
  ManualListener listener = new ManualListener(new ArrayList<>());
  SoundEventListener nullListener = null;
  @Test
  void wallTileTest(){
    WallTile t = new WallTile();
    Assertions.assertEquals(t.symbol(), 'W');
    Assertions.assertEquals(t.toString(), "WallTile");
    Assertions.assertThrows(IllegalStateException.class, ()->t.interact(c, m, 0, 0));
  }
  
  @Test
  void freeTileTest() {
    FreeTile t = new FreeTile();
    Assertions.assertEquals(t.symbol(), '-');
    Assertions.assertEquals(t.toString(), "FreeTile");
    Assertions.assertDoesNotThrow(()->t.interact(c, m, 0, 0));
  }
  
  @Test
  void lockedDoorTile() {
    LockedDoorTile t = new LockedDoorTile(Colour.blue);
    c.getMaze().setSoundEventListener(listener);
    Assertions.assertEquals(t.getDoorColour(), Colour.blue);
    Assertions.assertEquals(t.symbol(), 'D');
    Assertions.assertEquals(t.toString(), "LockedDoorTile[blue]");
    //Walkable test
    Assertions.assertFalse(t.isWalkable(c));
    Assertions.assertEquals(listener.events().get(0), "locked");
    Assertions.assertFalse(t.isWalkable(e));
    
    c.getInventory().addKey(new Key(Colour.blue));
    Assertions.assertTrue(t.isWalkable(c));
    
    c.getMaze().setSoundEventListener(nullListener);
    Assertions.assertTrue(t.isWalkable(c));
    //Interact test
    Assertions.assertDoesNotThrow(()->t.interact(e, m, 0,0));
    t.interact(c, m, 0, 0);
    Assertions.assertFalse(c.getInventory().hasKey(Colour.blue));
    Assertions.assertTrue(m.getTile(0, 0) instanceof FreeTile);
    //Without key correct key
    c.getMaze().setTile(0, 0, new LockedDoorTile(Colour.blue));
    t.interact(c, m, 0, 0);
    Assertions.assertFalse(c.getInventory().hasKey(Colour.red));
    Assertions.assertFalse(m.getTile(0, 0) instanceof FreeTile);
  }
  
  @Test
  void keyTile() {
    KeyTile t = new KeyTile(new Key(Colour.red));
    Assertions.assertEquals(t.getKey(), new Key(Colour.red));
    Assertions.assertEquals(t.toString(), "KeyTile[Key[red]]");
    Assertions.assertEquals(t.symbol(), 'K');
    c.getMaze().setSoundEventListener(listener);
    Assertions.assertDoesNotThrow(()->t.interact(e, m, 0, 0));
    t.interact(c,m,0,0);
    Assertions.assertTrue(c.getInventory().hasKey(Colour.red));
    Assertions.assertEquals(listener.events().get(0), "pickup key");
    c.getMaze().setSoundEventListener(nullListener);
    t.interact(c, m, 0, 0);
  }
  
  @Test
  void treasureTile() {
    TreasureTile t = new TreasureTile();
    c.getMaze().setSoundEventListener(listener);
    Assertions.assertEquals(t.toString(), "TreasureTile");
    Assertions.assertEquals(t.symbol(), '*');
    Assertions.assertDoesNotThrow(()->t.interact(e, m, 0, 0));
    t.interact(c, m, 0, 0);
    Assertions.assertEquals(c.getInventory().collectedChipCount(), 1);
    Assertions.assertEquals(listener.events.get(0), "pickup treasure");
    c.getMaze().setSoundEventListener(nullListener);
    t.interact(c, m, 0, 0);
  }
  
  @Test
  void exitTile() {
    ExitTile t = new ExitTile();
    Assertions.assertEquals(t.symbol(), 'X');
    Assertions.assertEquals(t.toString(), "ExitTile");
    Assertions.assertTrue(t.isExit());
    t.interact(c, m, 0, 0);
    Assertions.assertTrue(t.isLevelFinished());
    Assertions.assertDoesNotThrow(()->t.interact(e, m, 0, 0));
    
  }
  
  @Test
  void exitLockTile() {
    ExitLockTile t = new ExitLockTile();
    Assertions.assertFalse(t.isExit());
    Assertions.assertEquals(t.symbol(), 'L');
    Assertions.assertEquals(t.toString(), "ExitLockTile");
    //isWalkable tests
    Assertions.assertFalse(t.isWalkable(c));
    Assertions.assertFalse(t.isWalkable(e));
    //Interact tests
    Assertions.assertDoesNotThrow(()->t.interact(e, m, 0, 0));
    t.interact(c, m, 0, 0);
    Assertions.assertFalse(m.getTile(0, 0) instanceof FreeTile);
    c.getInventory().addChip();
    c.getInventory().addChip();
    t.interact(c, m, 0, 0);
    Assertions.assertTrue(m.getTile(0, 0) instanceof FreeTile);
    
  }
  
  @Test
  void infoTile() {
    InfoFieldTile t = new InfoFieldTile("Level hint");
    Assertions.assertTrue(t.isWalkable(c));
    Assertions.assertEquals(t.getInfo(), "Level hint");
    Assertions.assertEquals(t.toString(), "InfoTile[Level hint]");
    Assertions.assertEquals(t.symbol(), '?');
    Assertions.assertDoesNotThrow(()->t.interact(e, m, 0, 0));
    t.interact(c, m, 0, 0);
    
  }
  
  @Test
  void voidTile() {
    VoidTile t = new VoidTile();
    Assertions.assertEquals(t.toString(), "VoidTile");
    Assertions.assertEquals(t.symbol(), 'V');
    Assertions.assertThrows(IllegalStateException.class, ()->t.interact(c, m, 0, 0));
  }
}
