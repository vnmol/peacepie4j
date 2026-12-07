package ru.peacepie.internal.pekko;

import org.apache.pekko.cluster.sharding.typed.javadsl.EntityTypeKey;

import ru.peacepie.plugin.api.PeacepieMessage;

public final class PeacepieSharding {

    public static final EntityTypeKey<PeacepieMessage> TYPE_KEY =
            EntityTypeKey.create(
                    PeacepieMessage.class,
                    "PeacepieTypeKey"
            );

    private PeacepieSharding() {
    }
}
