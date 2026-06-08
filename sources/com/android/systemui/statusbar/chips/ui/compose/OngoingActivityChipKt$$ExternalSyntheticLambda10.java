package com.android.systemui.statusbar.chips.ui.compose;

import android.content.Context;
import android.util.Log;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.android.systemui.statusbar.StatusBarIconView;
import com.android.wm.shell.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OngoingActivityChipKt$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Context context = this.f$0;
        Function0 function0 = this.f$1;
        String str = this.f$2;
        int i = this.f$3;
        FrameLayout frameLayout = new FrameLayout(context);
        StatusBarIconView statusBarIconView = (StatusBarIconView) function0.invoke();
        if (statusBarIconView == null) {
            Log.e("OngoingActivityChip", "Missing StatusBarIconView for " + str);
            return frameLayout;
        }
        statusBarIconView.setId(R.id.ongoing_activity_chip_custom_icon);
        statusBarIconView.setLayoutParams(new ViewGroup.LayoutParams(i, i));
        ViewParent parent = statusBarIconView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(statusBarIconView);
            viewGroup.removeTransientView(statusBarIconView);
        }
        frameLayout.addView(statusBarIconView);
        return frameLayout;
    }
}
