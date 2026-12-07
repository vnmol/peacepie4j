package ru.peacepie.admin;

import java.util.Map;

import org.apache.pekko.actor.typed.ActorRef;
import org.apache.pekko.actor.typed.javadsl.ActorContext;
import org.apache.pekko.actor.typed.receptionist.Receptionist;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.peacepie.plugin.api.PeacepieContext;
import ru.peacepie.plugin.api.PeacepieHandler;
import ru.peacepie.plugin.api.PeacepieMessage;
import ru.peacepie.utils.MessageFactory;

public class NormalPeacepieContext implements PeacepieContext {
	
    public static final Logger log = LoggerFactory.getLogger(NormalPeacepieContext.class);
	
	protected ActorContext<PeacepieMessage> actorContext;
	
	protected PeacepieHandler handler;
	
	public NormalPeacepieContext(ActorContext<PeacepieMessage> ctx) {
		actorContext = ctx;
	}
	
	public void setHandler(PeacepieHandler handler) {
		this.handler = handler;
	}
	
	@Override
	public String getLogName() {
		return actorContext.getSelf().path().name() + "(" + handler.getClass().getSimpleName() + ")";
	}
	
	@Override
	public PeacepieMessage getMsg(
			String command, 
			Map<String, 
			Object> body, 
			Object recipient, 
			Object sender,
			Integer timeout, 
			String user) {
		return MessageFactory.getMsg(command, body, recipient, sender, timeout, user);
	}

	@Override
	public boolean send(PeacepieMessage msg) {
	    ActorRef<PeacepieMessage> recipient = null;
	    Object obj = msg.get("recipient");

	    if (obj instanceof ActorRef<?>) {
	        @SuppressWarnings("unchecked")
	        ActorRef<PeacepieMessage> res = (ActorRef<PeacepieMessage>) obj;
	        recipient = res;
	    }

	    if (recipient == null) return false;

	    recipient.tell(msg);
	    log.debug("{} sent {}", getLogName(), msg);

	    if ("is_started".equals(msg.get("command"))) {
	        String actorId = actorContext.getSelf().path().name();

	        actorContext.getSystem().receptionist().tell(
	            Receptionist.register(
	                PeacepieAdaptorActor.getServiceKey(actorId),
	                actorContext.getSelf()
	            )
	        );

	        log.debug("{} registered in Receptionist", getLogName());
	    }

	    return true;
	}
	
	@Override
	public PeacepieMessage ask(PeacepieMessage msg) {
		System.out.println(getLogName() + " asked " + msg);
		return null;
	}

}
