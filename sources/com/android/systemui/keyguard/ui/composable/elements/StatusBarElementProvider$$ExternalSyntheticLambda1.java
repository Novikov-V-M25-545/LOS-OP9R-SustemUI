package com.android.systemui.keyguard.ui.composable.elements;

import android.view.View;
import android.view.ViewGroup;
import com.android.systemui.shade.NotificationPanelView;
import com.android.systemui.statusbar.phone.KeyguardStatusBarView;
import com.android.systemui.statusbar.phone.KeyguardStatusBarViewController;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class StatusBarElementProvider$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ StatusBarElementProvider f$0;
    public /* synthetic */ KeyguardStatusBarView f$1;
    public /* synthetic */ KeyguardStatusBarViewController f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        StatusBarElementProvider statusBarElementProvider = this.f$0;
        KeyguardStatusBarView keyguardStatusBarView = this.f$1;
        KeyguardStatusBarViewController keyguardStatusBarViewController = this.f$3;
        View viewFindViewById = ((NotificationPanelView) statusBarElementProvider.notificationPanelView.get()).findViewById(R.id.keyguard_header);
        if (viewFindViewById != null) {
            ((ViewGroup) viewFindViewById.getParent()).removeView(viewFindViewById);
        }
        statusBarElementProvider.viewModel.getClass();
        keyguardStatusBarViewController.init();
        return keyguardStatusBarView;
    }
}
