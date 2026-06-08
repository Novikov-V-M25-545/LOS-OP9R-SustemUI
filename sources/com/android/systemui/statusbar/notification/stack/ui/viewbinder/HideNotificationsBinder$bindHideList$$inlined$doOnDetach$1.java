package com.android.systemui.statusbar.notification.stack.ui.viewbinder;

import android.view.View;
import com.android.systemui.statusbar.notification.stack.NotificationStackScrollLayoutController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HideNotificationsBinder$bindHideList$$inlined$doOnDetach$1 implements View.OnAttachStateChangeListener {
    public /* synthetic */ View $this_doOnDetach;
    public /* synthetic */ NotificationStackScrollLayoutController $viewController$inlined;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.$this_doOnDetach.removeOnAttachStateChangeListener(this);
        HideNotificationsBinder.access$bindHideState(this.$viewController$inlined, false);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
