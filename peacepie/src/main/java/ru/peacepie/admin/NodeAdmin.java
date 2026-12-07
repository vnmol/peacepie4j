package ru.peacepie.admin;

import org.apache.pekko.actor.typed.ActorRef;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ru.peacepie.plugin.api.PeacepieContext;
import ru.peacepie.plugin.api.PeacepieMessage;
import ru.peacepie.utils.MessageFactory;
import ru.peacepie.utils.PeacepieConfig;


public class NodeAdmin extends AdminPeacepieHandler {
	
    public static final Logger log = LoggerFactory.getLogger(NodeAdmin.class);

    protected ActorRef<PeacepieMessage> felixAdminRef;
	
	public NodeAdmin(PeacepieContext ctx) {
		super(ctx);
	}

	@Override
	public void handle(PeacepieMessage msg) throws Exception {
		switch ((String) msg.get("command")) {
		case "start":
			start(msg);
			return;
		case "create_actor":
			createActor(msg);
			return;
		default:
			throw new Exception("Unhandled messge");
		}
	}
	
	protected void start(PeacepieMessage msg) {
		AdminPeacepieContext context = (AdminPeacepieContext) ctx;
		felixAdminRef = context.actorContext.spawn(
		        PeacepieAdaptorActor.create(FelixAdmin.class, this),
		        PeacepieConfig.CONFIG.nodeName() + ".felix-admin"
		);		
		PeacepieMessage ans = context.ask(MessageFactory.getMsg("start", null, felixAdminRef, null, null, null));
		System.out.println("FelixAdmin answered: " + ans);
		
		ActorRef<PeacepieMessage> actorAdmin = context.actorContext.spawn(
				PeacepieAdaptorActor.create(ActorAdmin.class, this), 
				PeacepieConfig.CONFIG.nodeName() + "." + "actor-admin"
		);
		context.ask(MessageFactory.getMsg("start", null, actorAdmin, null, null, null));
		context.send(MessageFactory.getMsg("is_started", null, msg.get("sender"), null, null, null));
	}

	protected void createActor(PeacepieMessage msg) {
	}
	
	public ActorRef<PeacepieMessage> getFelixAdminRef() {
	    return felixAdminRef;
	}
	
}
