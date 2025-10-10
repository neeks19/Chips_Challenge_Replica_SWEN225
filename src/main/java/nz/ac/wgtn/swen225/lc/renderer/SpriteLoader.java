package nz.ac.wgtn.swen225.lc.renderer;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * SpriteLoader is responsible for loading and caching sprite images used in the renderer.
 * Sprites are loaded from the resources directory and cached for efficient reuse.
 *
 * @author Ajay Kumar
 * @studentID 300661099
 */
public class SpriteLoader {
    /** Path to the sprite resources directory. */
    private static final String SPRITE_PATH = "/sprites/";
    /** Cache for loaded sprite images, mapped by sprite name. */
    private static final Map<String, BufferedImage> cache = new HashMap<>();

    /**
     * Loads and returns the sprite image with the given name.
     * If the sprite has already been loaded, it is returned from the cache.
     *
     * @param name the name of the sprite (without file extension)
     * @return the BufferedImage of the sprite
     * @throws RuntimeException if the sprite cannot be found or loaded
     */
    public static BufferedImage getSprite(String name) {
        if (cache.containsKey(name)) {
            return cache.get(name);
        }
        try {
            BufferedImage img = ImageIO.read(SpriteLoader.class.getResourceAsStream(SPRITE_PATH + name + ".png"));
            cache.put(name, img);
            return img;
        } catch (IOException e) {
            throw new RuntimeException("Sprite not found: " + name, e);
        }
    }
}