package com.android.systemui.keyguard;

import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.shared.system.QuickStepContract;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class KeyguardViewMediator$$ExternalSyntheticLambda4 implements NavigationModeController.ModeChangedListener {
    public /* synthetic */ KeyguardViewMediator f$0;

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        this.f$0.mInGestureNavigationMode = QuickStepContract.isGesturalMode(i);
    }
}
