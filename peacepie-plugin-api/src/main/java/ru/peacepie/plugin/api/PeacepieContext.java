package ru.peacepie.plugin.api;

import java.util.Map;

public interface PeacepieContext {
	
	PeacepieMessage getMsg(
			String command,
			Map<String, Object> body,
			Object recipient,
			Object sender,
			Integer timeout,
			String user
    );


    void send(PeacepieMessage msg);

}
