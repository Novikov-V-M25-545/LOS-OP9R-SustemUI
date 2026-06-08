package com.android.systemui.screenshot;

import android.app.ExitTransitionCoordinator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActionExecutor$createWindowTransition$callbacks$1 implements ExitTransitionCoordinator.ExitTransitionCallbacks {
    public /* synthetic */ ActionExecutor this$0;

    public final void hideSharedElements() {
        ActionExecutor actionExecutor = this.this$0;
        actionExecutor.isPendingSharedTransition = false;
        actionExecutor.finishDismiss.invoke();
    }

    public final boolean isReturnTransitionAllowed() {
        return false;
    }

    public final void onFinish() {
    }
}
