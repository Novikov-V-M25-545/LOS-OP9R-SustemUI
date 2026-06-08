package com.android.systemui.lowlight.shell;

import com.android.systemui.lowlight.shell.LowLightShellCommand;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LowLightShellCommand$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LowLightShellCommand f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        LowLightShellCommand lowLightShellCommand = this.f$0;
        LowLightShellCommand$$ExternalSyntheticLambda1 lowLightShellCommand$$ExternalSyntheticLambda1 = new LowLightShellCommand$$ExternalSyntheticLambda1();
        lowLightShellCommand$$ExternalSyntheticLambda1.f$0 = lowLightShellCommand;
        VarHandle.storeStoreFence();
        LowLightShellCommand.LowLightCommand lowLightCommand = new LowLightShellCommand.LowLightCommand();
        lowLightCommand.update = lowLightShellCommand$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        return lowLightCommand;
    }
}
