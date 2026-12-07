package ru.peacepie.plugin.echo;

import ru.peacepie.plugin.api.PeacepieContext;
import ru.peacepie.plugin.api.PeacepieHandler;
import ru.peacepie.plugin.api.PeacepieMessage;

/** Пример второго обработчика в том же плагине. */
public class StatisticsHandler extends PeacepieHandler {

    public StatisticsHandler(PeacepieContext ctx) {
		super(ctx);
	}

	@Override
    public void handle(PeacepieMessage msg) {
        System.out.println("[EchoPlugin/Statistics] Message length: " + msg.toString().length());
    }
}
