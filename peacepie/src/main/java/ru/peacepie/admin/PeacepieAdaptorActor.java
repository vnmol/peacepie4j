package ru.peacepie.admin;

import org.apache.pekko.actor.typed.Behavior;
import org.apache.pekko.actor.typed.javadsl.Behaviors;
import org.apache.pekko.actor.typed.receptionist.ServiceKey;

import ru.peacepie.plugin.api.PeacepieContext;
import ru.peacepie.plugin.api.PeacepieHandler;
import ru.peacepie.plugin.api.PeacepieMessage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PeacepieAdaptorActor {

    private static final Logger log = LoggerFactory.getLogger(PeacepieAdaptorActor.class);
    
    public static ServiceKey<PeacepieMessage> getServiceKey(String actorId) {
        return ServiceKey.create(PeacepieMessage.class, actorId);
    }

    private PeacepieAdaptorActor() {
    }

    public static Behavior<PeacepieMessage> create(
    		Class<? extends PeacepieHandler> handlerClass,
    		NodeAdmin nodeAdmin) {
        return Behaviors.setup(context -> {
        	PeacepieContext ctx = (AdminPeacepieHandler.class.isAssignableFrom(handlerClass)) ? 
        			new AdminPeacepieContext(context, nodeAdmin) : new NormalPeacepieContext(context);
    		PeacepieHandler handler = handlerClass.getDeclaredConstructor(PeacepieContext.class).newInstance(ctx);
    		ctx.setHandler(handler);
        	System.out.println(handlerClass.getName() + "   " + context.getSelf().path().name());
            log.debug("{} is created", ctx.getLogName());
            return Behaviors.receive(PeacepieMessage.class)
                    .onMessage(PeacepieMessage.class, msg -> {
                        log.debug("{} received: {}", ctx.getLogName(), msg);
                        try {
                            handler.handle(msg);
                        } catch (Exception e) {
                        	log.error("Message {} is not handled", msg, e);
                        }
                        return Behaviors.same();
                    })
                    .onSignal(org.apache.pekko.actor.typed.PostStop.class,
                            signal -> {
                            	handler.stop();
                                log.info("{}({}) stopped", context.getSelf().path().name(), handler.getClass().getSimpleName());
                                return Behaviors.same();
                            })
                    .build();
        });
    }
}
