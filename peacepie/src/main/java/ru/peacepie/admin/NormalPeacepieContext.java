package ru.peacepie.admin;

import java.util.Map;

import ru.peacepie.plugin.api.PeacepieContext;
import ru.peacepie.plugin.api.PeacepieMessage;
import ru.peacepie.utils.MessageFactory;

public class NormalPeacepieContext implements PeacepieContext {
	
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
	public void send(PeacepieMessage msg) {
	}

}
