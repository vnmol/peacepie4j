package ru.peacepie.admin;

import org.apache.pekko.actor.typed.javadsl.ActorContext;

import ru.peacepie.plugin.api.PeacepieContext;
import ru.peacepie.plugin.api.PeacepieMessage;

public class RuntimePeacepieContext implements PeacepieContext {
	
	private ActorContext<PeacepieMessage> ctx;
	
	public RuntimePeacepieContext(ActorContext<PeacepieMessage> ctx) {
		this.ctx = ctx;
	}

	@Override
	public void send(PeacepieMessage msg) {
	}

}
