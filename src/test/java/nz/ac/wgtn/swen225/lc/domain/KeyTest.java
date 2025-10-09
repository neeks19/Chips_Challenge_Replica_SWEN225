package nz.ac.wgtn.swen225.lc.domain;

import org.junit.jupiter.api.Test;

public class KeyTest {

  @Test
  void key() {
    Key k = new Key(Colour.red);
    System.out.println(k);
    System.out.println(k.getColour());
  }
}
