package com.android.systemui.keyguard.ui.composable.elements;

import com.android.systemui.common.ui.compose.windowinsets.DisplayCutout;
import com.android.systemui.statusbar.layout.StatusBarContentInsetsProvider;
import com.android.systemui.statusbar.phone.KeyguardStatusBarView;
import com.android.systemui.statusbar.phone.KeyguardStatusBarViewController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StatusBarElementProvider$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ KeyguardStatusBarViewController f$0;
    public /* synthetic */ Function0 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.f$0;
        ((KeyguardStatusBarView) keyguardStatusBarViewController.mView).setDisplayCutout(((DisplayCutout) this.f$1.invoke()).viewDisplayCutoutKeyguardStatusBarView, (StatusBarContentInsetsProvider) keyguardStatusBarViewController.mInsetsProviderStore.forDisplay(keyguardStatusBarViewController.mContext.getDisplayId()));
        return Unit.INSTANCE;
    }
}
