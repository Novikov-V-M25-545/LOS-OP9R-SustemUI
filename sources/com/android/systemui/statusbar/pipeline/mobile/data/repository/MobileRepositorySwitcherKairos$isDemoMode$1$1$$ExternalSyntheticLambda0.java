package com.android.systemui.statusbar.pipeline.mobile.data.repository;

import com.android.systemui.demomode.DemoMode;
import com.android.systemui.demomode.DemoModeController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileRepositorySwitcherKairos$isDemoMode$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ DemoModeController f$0;
    public /* synthetic */ MobileRepositorySwitcherKairos$isDemoMode$1$1$callback$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.removeCallback((DemoMode) this.f$1);
        return Unit.INSTANCE;
    }
}
