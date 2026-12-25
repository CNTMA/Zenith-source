// 
// Decompiled by Procyon v0.6.0
// 

package baritone.command;

import baritone.command.argparser.ArgParserManager;
import baritone.api.command.argparser.IArgParserManager;
import baritone.api.command.ICommandSystem;

public enum CommandSystem implements ICommandSystem
{
    a;
    
    @Override
    public final IArgParserManager getParserManager() {
        return ArgParserManager.a;
    }
}
