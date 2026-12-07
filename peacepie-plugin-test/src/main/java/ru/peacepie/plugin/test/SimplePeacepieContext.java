package ru.peacepie.plugin.test;

import java.util.Map;

import ru.peacepie.plugin.api.PeacepieContext;
import ru.peacepie.plugin.api.PeacepieHandler;
import ru.peacepie.plugin.api.PeacepieMessage;

public class SimplePeacepieContext implements PeacepieContext {

	@Override
	public PeacepieMessage getMsg(String command, Map<String, Object> body, Object recipient, Object sender,
			Integer timeout, String user) {
		return null;
	}

	@Override
	public boolean send(PeacepieMessage msg) {
		return false;
	}

	@Override
	public PeacepieMessage ask(PeacepieMessage msg) {
		return null;
	}

	@Override
	public void setHandler(PeacepieHandler handler) {
	}

	@Override
	public String getLogName() {
		return null;
	}

}
