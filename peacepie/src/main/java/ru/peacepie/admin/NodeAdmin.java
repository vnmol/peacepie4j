package ru.peacepie.admin;

import org.apache.pekko.actor.typed.ActorRef;

import ru.peacepie.plugin.api.PeacepieContext;
import ru.peacepie.plugin.api.PeacepieMessage;
import ru.peacepie.utils.MessageFactory;

public class NodeAdmin extends AdminPeacepieHandler {
	
	public NodeAdmin(PeacepieContext ctx) {
		super(ctx);
		System.out.println(ctx.getClass());
	}

	@Override
	public void handle(PeacepieMessage msg) throws Exception {
		switch ((String) msg.get("command")) {
		case "create_actor":
			createActor(msg);
			return;
		case "start":
			start(msg);
			return;
		default:
			throw new Exception("Unhandled messge");
		}
	}
	
	protected void createActor(PeacepieMessage msg) {
		System.out.println(msg);
	}


	@SuppressWarnings("unchecked")
	protected void start(PeacepieMessage msg) {
		if (!(msg.get("sender") instanceof ActorRef)) return;
		ActorRef<PeacepieMessage> sender = (ActorRef<PeacepieMessage>) msg.get("sender");
		sender.tell(MessageFactory.getMsg("started", null, null, null, null, null));
	}

}
