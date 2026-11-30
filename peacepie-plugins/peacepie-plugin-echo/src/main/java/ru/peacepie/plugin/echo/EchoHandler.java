package ru.peacepie.plugin.echo;

import ru.peacepie.plugin.api.AbstractPeacepieHandler;
import ru.peacepie.plugin.api.PeacepieContext;
import ru.peacepie.plugin.api.PeacepieMessage;

public class EchoHandler extends AbstractPeacepieHandler {

    protected EchoHandler(PeacepieContext ctx) {
		super(ctx);
	}

	@Override
    public void handle(PeacepieMessage msg) {
        System.out.println("[EchoPlugin/Echo] Received message: " + msg);
    }
}
