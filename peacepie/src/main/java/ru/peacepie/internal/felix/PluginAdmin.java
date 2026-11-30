package ru.peacepie.internal.felix;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.peacepie.utils.PeacepieConfig;

public class PluginAdmin {
	
    private static final Logger logger = LoggerFactory.getLogger(PluginAdmin.class);

	private static Path PLUGINS_PATH = PeacepieConfig.CONFIG.pluginsPath();
	
	public PluginAdmin() {
		try {
			Files.createDirectories(PLUGINS_PATH);
		} catch (IOException e) {
	        logger.error("Failed to create plugin directory: {}", PLUGINS_PATH, e);
		}
	}
	
	public boolean isPluginExist(String name) {
	    if (name == null || name.trim().isEmpty()) return false;
	    Path path = PLUGINS_PATH.resolve(name);
	    if (!Files.exists(path) || !Files.isRegularFile(path)) return false;
	    String fileName = path.getFileName().toString().toLowerCase(Locale.ROOT);
	    return fileName.endsWith(".jar") || fileName.endsWith(".groovy");
	}

}
