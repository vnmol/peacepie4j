package ru.peacepie.admin;

import org.apache.pekko.actor.typed.Behavior;
import org.apache.pekko.actor.typed.javadsl.Behaviors;

import ru.peacepie.plugin.api.AbstractPeacepieHandler;
import ru.peacepie.plugin.api.PeacepieContext;
import ru.peacepie.plugin.api.PeacepieHandler;
import ru.peacepie.plugin.api.PeacepieMessage;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PeacepieAdaptorActor {

    private static final Logger log = LoggerFactory.getLogger(PeacepieAdaptorActor.class);

    private PeacepieAdaptorActor() {
    }

    public static Behavior<PeacepieMessage> create(Class<? extends AbstractPeacepieHandler> handlerClass) {
        return Behaviors.setup(context -> {
        	PeacepieContext ctx = (AdminPeacepieHandler.class.isAssignableFrom(handlerClass)) ? new AdminPeacepieContext() : new NormalPeacepieContext();
    		PeacepieHandler handler = handlerClass.getDeclaredConstructor(PeacepieContext.class).newInstance(ctx);
            log.debug("{}({}) started", context.getSelf().path().name(), handler.getClass().getSimpleName());
            return Behaviors.receive(PeacepieMessage.class)
                    .onMessage(PeacepieMessage.class, msg -> {
                        log.debug("{}({}) received message: {}", context.getSelf().path().name(), handler.getClass().getSimpleName(), msg);
                        try {
                            handler.handle(msg);
                        } catch (Exception e) {
                        	log.error("Message {} is not handled", msg, e);
                        }
                        return Behaviors.same();
                    })
                    .onSignal(org.apache.pekko.actor.typed.PostStop.class,
                            signal -> {
                                log.info("{}({}) stopped", context.getSelf().path().name(), handler.getClass().getSimpleName());
                                return Behaviors.same();
                            })
                    .build();
        });
    }
}
