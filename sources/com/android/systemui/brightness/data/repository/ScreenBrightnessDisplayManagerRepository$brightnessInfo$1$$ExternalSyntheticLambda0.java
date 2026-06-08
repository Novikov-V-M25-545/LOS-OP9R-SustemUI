package com.android.systemui.brightness.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ScreenBrightnessDisplayManagerRepository$brightnessInfo$1$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenBrightnessDisplayManagerRepository f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ ScreenBrightnessDisplayManagerRepository$brightnessInfo$1$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                ScreenBrightnessDisplayManagerRepository screenBrightnessDisplayManagerRepository = this.f$0;
                screenBrightnessDisplayManagerRepository.displayManager.unregisterDisplayListener((ScreenBrightnessDisplayManagerRepository$brightnessInfo$1$listener$1) this.f$1);
                break;
            default:
                ScreenBrightnessDisplayManagerRepository screenBrightnessDisplayManagerRepository2 = this.f$0;
                screenBrightnessDisplayManagerRepository2.systemSettings.unregisterContentObserverAsync((ScreenBrightnessDisplayManagerRepository$isAutoBrightnessEnabledFlow$1$observer$1) this.f$1);
                break;
        }
        return Unit.INSTANCE;
    }
}
