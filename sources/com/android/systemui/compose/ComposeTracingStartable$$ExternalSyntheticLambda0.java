package com.android.systemui.compose;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComposeTracingStartable$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        CompositionTracingCommand compositionTracingCommand = new CompositionTracingCommand("composition-tracing", null);
        compositionTracingCommand.enable$delegate = compositionTracingCommand.subCommand(new EnableCommand("enable", null));
        compositionTracingCommand.disable$delegate = compositionTracingCommand.subCommand(new DisableCommand("disable", null));
        VarHandle.storeStoreFence();
        return compositionTracingCommand;
    }
}
