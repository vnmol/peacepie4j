package ru.peacepie.utils;

import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

import ru.peacepie.plugin.api.PeacepieMessage;

public class MessageFactory {
    
    private static final AtomicLong counter = new AtomicLong(0);
    
	public static PeacepieMessage getMsg(
            String command,
            Map<String, Object> body,
            Object recipient,
            Object sender,
            Integer timeout,
            String user
    ) {
		PeacepieMessage res = new PeacepieMessage();
    	res.put("mid", PeacepieConfig.PREFIX + counter.incrementAndGet());
		res.put("command", command);
		res.put("body", body);
		res.put("recipient", recipient);
		res.put("sender", sender);
		res.put("timeout", timeout);
		res.put("user", user);
		return res;
	}

}
