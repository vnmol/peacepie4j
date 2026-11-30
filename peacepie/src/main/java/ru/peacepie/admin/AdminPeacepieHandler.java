package ru.peacepie.admin;

import ru.peacepie.plugin.api.AbstractPeacepieHandler;
import ru.peacepie.plugin.api.PeacepieContext;
import ru.peacepie.plugin.api.PeacepieMessage;

public abstract class AdminPeacepieHandler extends AbstractPeacepieHandler {

	protected AdminPeacepieHandler(PeacepieContext ctx) {
		super(ctx);
	}

	@Override
	public void handle(PeacepieMessage msg) throws Exception {
	}

}
