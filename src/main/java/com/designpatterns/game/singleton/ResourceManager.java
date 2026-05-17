package com.designpatterns.game.singleton;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.util.HashMap;
import java.util.Map;

/**
 * Singleton Pattern - Resource Manager
 * Manages all game resources (images, sounds, etc.)
 */
public class ResourceManager {
    private static final Logger logger = LogManager.getLogger("com.designpatterns.game");
    private static ResourceManager instance;
    private Map<String, Object> resources;

    private ResourceManager() {
        this.resources = new HashMap<>();
        logger.info("ResourceManager initialized");
    }

    public static synchronized ResourceManager getInstance() {
        if (instance == null) {
            instance = new ResourceManager();
        }
        return instance;
    }

    public void loadResource(String key, Object resource) {
        resources.put(key, resource);
        logger.debug("Resource loaded: {}", key);
    }

    public Object getResource(String key) {
        return resources.get(key);
    }

    public boolean hasResource(String key) {
        return resources.containsKey(key);
    }

    public void unloadResource(String key) {
        resources.remove(key);
        logger.debug("Resource unloaded: {}", key);
    }

    public void unloadAllResources() {
        resources.clear();
        logger.info("All resources unloaded");
    }

    public int getResourceCount() {
        return resources.size();
    }
}
