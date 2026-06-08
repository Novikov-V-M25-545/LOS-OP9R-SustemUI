package com.android.systemui.lowlight.shell;

import com.android.systemui.lowlight.shared.model.LowLightDisplayBehavior;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LowLightBehaviorShellCommand$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ LowLightBehaviorShellCommand f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f$0._forcedBehavior.setValue((LowLightDisplayBehavior) obj);
        return Unit.INSTANCE;
    }
}
