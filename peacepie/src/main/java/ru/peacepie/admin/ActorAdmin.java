package ru.peacepie.admin;

import ru.peacepie.plugin.api.PeacepieContext;
import ru.peacepie.plugin.api.PeacepieMessage;
import ru.peacepie.utils.PeacepieConfig;

public class ActorAdmin extends AdminPeacepieHandler {

	public ActorAdmin(PeacepieContext ctx) {
		super(ctx);
	}

	@Override
	public void handle(PeacepieMessage msg) throws Exception {
		switch ((String) msg.get("command")) {
		case "start":
			start(msg);
			return;
		default:
			throw new Exception("Unhandled messge");
		}
	}
	
	protected void start(PeacepieMessage msg) {
		AdminPeacepieContext context = (AdminPeacepieContext) ctx;
		context.actorContext.spawn(
				PeacepieAdaptorActor.create(FelixAdmin.class, context.nodeAdmin), 
				PeacepieConfig.CONFIG.nodeName() + "." + "felix-admin"
		);
	}
}
