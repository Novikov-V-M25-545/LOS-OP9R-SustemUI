package com.android.systemui.user.ui.binder;

import android.widget.PopupWindow;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UserSwitcherViewBinder$createAndShowPopupMenu$1$1 implements PopupWindow.OnDismissListener {
    public /* synthetic */ Function0 $onDismissed;

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.$onDismissed.invoke();
    }
}
