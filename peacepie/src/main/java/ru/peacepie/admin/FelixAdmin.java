
package ru.peacepie.admin;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.ServiceLoader;

import org.osgi.framework.Bundle;
import org.osgi.framework.BundleException;
import org.osgi.framework.Constants;
import org.osgi.framework.FrameworkEvent;
import org.osgi.framework.launch.Framework;
import org.osgi.framework.launch.FrameworkFactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.peacepie.internal.felix.HandlerRegistry;
import ru.peacepie.plugin.api.PeacepieContext;
import ru.peacepie.plugin.api.PeacepieMessage;
import ru.peacepie.utils.MessageFactory;

public class FelixAdmin extends AdminPeacepieHandler {

    private static final Logger log =
            LoggerFactory.getLogger(FelixAdmin.class);

    private static final Path pluginDirectory =
            Path.of("plugins").toAbsolutePath();

    static {
        try {
            Files.createDirectories(pluginDirectory);
        } catch (IOException e) {
            throw new RuntimeException(
                    "Failed to create plugins directory", e);
        }

        if (!Files.isDirectory(pluginDirectory)) {
            throw new IllegalArgumentException(
                    "Plugin directory does not exist: " + pluginDirectory);
        }
    }

    private Framework framework = null;

    private List<Bundle> startedBundles = new ArrayList<>();

    private HandlerRegistry registry = new HandlerRegistry();

    public FelixAdmin(PeacepieContext ctx) {
        super(ctx);
    }

    @Override
    public void handle(PeacepieMessage msg) throws Exception {
        switch ((String) msg.get("command")) {
            case "start":
                start(msg);
                return;

            default:
                throw new Exception(
                        "Unhandled message: " + msg.get("command"));
        }
    }

    private void start(PeacepieMessage msg) {
        try {
            startFramework();

            ctx.send(MessageFactory.getMsg(
                    "is_started", null, msg.get("sender"),
                    null, null, null));

        } catch (Exception e) {
            log.error("FelixAdmin initialization failed", e);

            ctx.send(MessageFactory.getMsg(
                    "is_not_started", null, msg.get("sender"),
                    null, null, null));
        }
    }

    private void startFramework() throws Exception {

        FrameworkFactory factory =
                ServiceLoader.load(FrameworkFactory.class)
                        .findFirst()
                        .orElseThrow(() ->
                                new IllegalStateException(
                                        "OSGi FrameworkFactory not found"));

        Map<String, String> config = Map.of(
                Constants.FRAMEWORK_STORAGE,
                Path.of("target/felix-cache")
                        .toAbsolutePath().toString(),

                Constants.FRAMEWORK_STORAGE_CLEAN,
                Constants.FRAMEWORK_STORAGE_CLEAN_ONFIRSTINIT,

                Constants.FRAMEWORK_SYSTEMPACKAGES_EXTRA,
                "ru.peacepie.plugin.api"
        );

        Framework newFramework = factory.newFramework(config);

        try {
            newFramework.init();
            newFramework.start();

            framework = newFramework;

            log.info("Apache Felix is initialized");

        } catch (BundleException e) {
            try {
                newFramework.stop();
            } catch (Exception stopException) {
                e.addSuppressed(stopException);
            }

            throw e;
        }
    }

    public void stop() {

        Framework currentFramework = framework;

        if (currentFramework == null) {
            return;
        }

        framework = null;

        log.info("Stopping Apache Felix...");

        registry.clear();

        for (int i = startedBundles.size() - 1; i >= 0; i--) {

            Bundle bundle = startedBundles.get(i);

            try {
                bundle.stop();
            } catch (Exception e) {
                log.error("[Peacepie] Cannot stop bundle "
                        + bundle.getSymbolicName() + ": " + e.getMessage());
            }
        }

        FrameworkEvent event;

        try {
            currentFramework.stop();

            event = currentFramework.waitForStop(0);

            if (event.getType() == FrameworkEvent.STOPPED) {
                log.info("Apache Felix stopped.");
            } else {
                log.error("Apache Felix stopped with event "
                        + event.getType());
            }

        } catch (BundleException e) {
            log.error("Failed to stop Apache Felix", e);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();

            log.warn("Interrupted while stopping Apache Felix", e);
        }
    }
}
