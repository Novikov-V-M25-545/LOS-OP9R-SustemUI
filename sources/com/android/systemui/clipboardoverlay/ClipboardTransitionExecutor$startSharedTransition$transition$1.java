package com.android.systemui.clipboardoverlay;

import android.app.ExitTransitionCoordinator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClipboardTransitionExecutor$startSharedTransition$transition$1 implements ExitTransitionCoordinator.ExitTransitionCallbacks {
    public /* synthetic */ ClipboardOverlayController$$ExternalSyntheticLambda1 $onReady;

    public final void hideSharedElements() {
        this.$onReady.run();
    }

    public final boolean isReturnTransitionAllowed() {
        return false;
    }

    public final void onFinish() {
    }
}
