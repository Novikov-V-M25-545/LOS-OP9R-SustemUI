package com.android.systemui.statusbar.window;

import com.android.internal.jank.InteractionJankMonitor;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import com.android.systemui.unfold.util.JankMonitorTransitionProgressListener;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StatusBarWindowControllerImpl$$ExternalSyntheticLambda2 implements Consumer {
    public /* synthetic */ StatusBarWindowControllerImpl f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        StatusBarWindowControllerImpl statusBarWindowControllerImpl = this.f$0;
        StatusBarWindowControllerImpl$$ExternalSyntheticLambda5 statusBarWindowControllerImpl$$ExternalSyntheticLambda5 = new StatusBarWindowControllerImpl$$ExternalSyntheticLambda5();
        statusBarWindowControllerImpl$$ExternalSyntheticLambda5.f$0 = statusBarWindowControllerImpl;
        VarHandle.storeStoreFence();
        JankMonitorTransitionProgressListener jankMonitorTransitionProgressListener = new JankMonitorTransitionProgressListener();
        jankMonitorTransitionProgressListener.attachedViewProvider = statusBarWindowControllerImpl$$ExternalSyntheticLambda5;
        jankMonitorTransitionProgressListener.interactionJankMonitor = InteractionJankMonitor.getInstance();
        VarHandle.storeStoreFence();
        ((UnfoldTransitionProgressProvider) obj).addCallback(jankMonitorTransitionProgressListener);
    }
}
