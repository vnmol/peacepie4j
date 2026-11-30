package ru.peacepie.admin;

import org.apache.pekko.actor.typed.ActorRef;

import ru.peacepie.plugin.api.AbstractPeacepieHandler;
import ru.peacepie.plugin.api.PeacepieContext;
import ru.peacepie.plugin.api.PeacepieMessage;
import ru.peacepie.utils.MessageFactory;

public class SystemAdmin extends AbstractPeacepieHandler {

	public SystemAdmin(PeacepieContext ctx) {
		super(ctx);
	}

	@Override
	public void handle(PeacepieMessage msg) {
		switch ((String) msg.get("command")) {
		case "is_system_ready":
			isSystemReady(msg);
			break;
		}
	}
	
	@SuppressWarnings("unchecked")
	protected void isSystemReady(PeacepieMessage msg) {
		if (!(msg.get("sender") instanceof ActorRef)) return;
		ActorRef<PeacepieMessage> sender = (ActorRef<PeacepieMessage>) msg.get("sender");
		sender.tell(MessageFactory.getMsg("system_is_ready", null, null, null, null, null));
	}

}
