package ru.peacepie.admin;

import org.apache.pekko.actor.typed.ActorRef;
import org.apache.pekko.actor.typed.javadsl.ActorContext;

import ru.peacepie.plugin.api.PeacepieMessage;

public class AdminPeacepieContext extends NormalPeacepieContext {

    protected NodeAdmin nodeAdmin;

    public AdminPeacepieContext(
            ActorContext<PeacepieMessage> ctx,
            NodeAdmin nodeAdmin) {
        super(ctx);
        this.nodeAdmin = nodeAdmin;
    }

    public ActorRef<PeacepieMessage> getFelixAdminRef() {
        if (nodeAdmin == null) {
            throw new IllegalStateException(
                    "NodeAdmin reference is not available");
        }
        return nodeAdmin.getFelixAdminRef();
    }
}