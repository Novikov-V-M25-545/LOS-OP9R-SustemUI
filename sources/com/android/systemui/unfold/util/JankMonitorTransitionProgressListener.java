package com.android.systemui.unfold.util;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl$$ExternalSyntheticLambda5;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class JankMonitorTransitionProgressListener implements UnfoldTransitionProgressProvider.TransitionProgressListener {
    public StatusBarWindowControllerImpl$$ExternalSyntheticLambda5 attachedViewProvider;
    public InteractionJankMonitor interactionJankMonitor;

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionFinished() {
        this.interactionJankMonitor.end(44);
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionStarted() {
        this.interactionJankMonitor.begin(this.attachedViewProvider.f$0.mStatusBarWindowView, 44);
    }
}
