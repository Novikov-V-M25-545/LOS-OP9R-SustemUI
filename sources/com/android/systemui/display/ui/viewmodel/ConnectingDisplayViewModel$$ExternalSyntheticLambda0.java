package com.android.systemui.display.ui.viewmodel;

import android.content.Context;
import android.view.WindowInsets;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ConnectingDisplayViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ConnectingDisplayViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        ConnectingDisplayViewModel connectingDisplayViewModel = this.f$0;
        switch (i) {
            case 0:
                Context context = connectingDisplayViewModel.context;
                return WindowManagerUtils.getWindowManager(context).getMaximumWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.displayCutout() | WindowInsets.Type.navigationBars());
            default:
                Context context2 = connectingDisplayViewModel.context;
                return Integer.valueOf(WindowManagerUtils.getWindowManager(context2).getMaximumWindowMetrics().getWindowInsets().getInsets(WindowInsets.Type.navigationBars()).bottom);
        }
    }
}
