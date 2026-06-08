package com.android.systemui.util.kotlin;

import com.android.systemui.statusbar.policy.RotationLockController;
import com.android.systemui.statusbar.policy.RotationLockControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RotationLockControllerExtKt$isRotationLockEnabled$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ RotationLockController f$0;
    public /* synthetic */ RotationLockControllerExtKt$isRotationLockEnabled$1$rotationLockCallback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((RotationLockControllerImpl) this.f$0).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
