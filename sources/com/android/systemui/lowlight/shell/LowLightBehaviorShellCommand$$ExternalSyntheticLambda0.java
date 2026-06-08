package com.android.systemui.lowlight.shell;

import com.android.systemui.lowlight.shell.LowLightBehaviorShellCommand;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LowLightBehaviorShellCommand$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LowLightBehaviorShellCommand f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LowLightBehaviorShellCommand lowLightBehaviorShellCommand = this.f$0;
        LowLightBehaviorShellCommand$$ExternalSyntheticLambda1 lowLightBehaviorShellCommand$$ExternalSyntheticLambda1 = new LowLightBehaviorShellCommand$$ExternalSyntheticLambda1();
        lowLightBehaviorShellCommand$$ExternalSyntheticLambda1.f$0 = lowLightBehaviorShellCommand;
        VarHandle.storeStoreFence();
        LowLightBehaviorShellCommand.LowLightBehaviorCommand lowLightBehaviorCommand = new LowLightBehaviorShellCommand.LowLightBehaviorCommand();
        lowLightBehaviorCommand.update = lowLightBehaviorShellCommand$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        return lowLightBehaviorCommand;
    }
}
