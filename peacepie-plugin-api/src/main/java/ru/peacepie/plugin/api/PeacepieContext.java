package ru.peacepie.plugin.api;

import java.util.Map;

public interface PeacepieContext {

	void setHandler(PeacepieHandler handler);
	
	String getLogName();
	
	PeacepieMessage getMsg(
			String command,
			Map<String, Object> body,
			Object recipient,
			Object sender,
			Integer timeout,
			String user
    );


    boolean send(PeacepieMessage msg);
    
    PeacepieMessage ask(PeacepieMessage msg);

}
