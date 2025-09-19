package nz.ac.wgtn.swen225.lc.renderer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class SpriteLoader {
    private static final String SPRITE_PATH = "/sprites/";
    private static final Map<String, BufferedImage> cache = new HashMap<>();

    public static BufferedImage getSprite(String name) {
        if (cache.containsKey(name)) {
            return cache.get(name);
        }
        try {
            BufferedImage img = ImageIO.read(SpriteLoader.class.getResourceAsStream(SPRITE_PATH + name + ".png"));
            cache.put(name, img);
            return img;
        } catch (IOException | NullPointerException e) {
            throw new RuntimeException("Sprite not found: " + name, e);
        }
    }
}