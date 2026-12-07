package ru.peacepie.plugin.api;

public abstract class PeacepieHandler {
	
	protected PeacepieContext ctx;

    protected PeacepieHandler(PeacepieContext ctx) {
        this.ctx = ctx;
    }

    public abstract void handle(PeacepieMessage msg) throws Exception;
    
    public void stop() {}
}
