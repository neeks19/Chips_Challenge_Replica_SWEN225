package nz.ac.wgtn.swen225.lc.domain;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class KeyTest {

  @Test
  void key() {
    Key k = new Key(Colour.red);
    Assertions.assertEquals(k.colour(), Colour.red);
    Assertions.assertEquals(k.getName(), "Key");
    
  }
}
