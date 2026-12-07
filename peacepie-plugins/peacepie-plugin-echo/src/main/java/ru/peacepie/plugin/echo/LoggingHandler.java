package ru.peacepie.plugin.echo;

import java.time.Instant;

import ru.peacepie.plugin.api.PeacepieContext;
import ru.peacepie.plugin.api.PeacepieHandler;
import ru.peacepie.plugin.api.PeacepieMessage;

/** Пример третьего обработчика в том же плагине. */
public class LoggingHandler extends PeacepieHandler {

    public LoggingHandler(PeacepieContext ctx) {
		super(ctx);
	}

	@Override
    public void handle(PeacepieMessage msg) {
        System.out.println("[EchoPlugin/Logging] " + Instant.now() + " message='" + msg + "'");
    }
}
