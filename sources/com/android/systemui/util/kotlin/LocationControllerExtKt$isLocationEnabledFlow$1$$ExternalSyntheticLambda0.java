package com.android.systemui.util.kotlin;

import com.android.systemui.statusbar.policy.LocationController;
import com.android.systemui.statusbar.policy.LocationControllerImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LocationControllerExtKt$isLocationEnabledFlow$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ LocationController f$0;
    public /* synthetic */ LocationControllerExtKt$isLocationEnabledFlow$1$locationCallback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((LocationControllerImpl) this.f$0).removeCallback(this.f$1);
        return Unit.INSTANCE;
    }
}
