package ru.peacepie.plugin.api;

public abstract class AbstractPeacepieHandler implements PeacepieHandler {
	
	protected PeacepieContext ctx;

    protected AbstractPeacepieHandler(PeacepieContext ctx) {
        this.ctx = ctx;
    }

}
