package com.android.systemui.statusbar.policy;

import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DevicePostureControllerImpl$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ DevicePostureControllerImpl.AnonymousClass1 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((DevicePostureController.Callback) obj).onPostureChanged(this.f$0.this$0.getDevicePosture());
        return Unit.INSTANCE;
    }
}
