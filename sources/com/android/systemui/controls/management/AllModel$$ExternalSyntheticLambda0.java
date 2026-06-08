package com.android.systemui.controls.management;

import com.android.systemui.controls.ControlStatus;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AllModel$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ControlStatusWrapper controlStatusWrapper = new ControlStatusWrapper();
        controlStatusWrapper.controlStatus = (ControlStatus) obj;
        VarHandle.storeStoreFence();
        return controlStatusWrapper;
    }
}
