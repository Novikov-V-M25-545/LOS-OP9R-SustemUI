package com.android.wm.shell.transition;

import android.app.ActivityManager;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FocusTransitionObserver$$ExternalSyntheticLambda3 implements Consumer {
    public /* synthetic */ FocusTransitionObserver f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        FocusTransitionObserver focusTransitionObserver = this.f$0;
        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj;
        boolean zIsFocusedOnDisplay = focusTransitionObserver.isFocusedOnDisplay(runningTaskInfo);
        boolean zHasGlobalFocus = focusTransitionObserver.hasGlobalFocus(runningTaskInfo);
        Map map = focusTransitionObserver.mLocalListeners;
        FocusTransitionObserver$$ExternalSyntheticLambda4 focusTransitionObserver$$ExternalSyntheticLambda4 = new FocusTransitionObserver$$ExternalSyntheticLambda4();
        focusTransitionObserver$$ExternalSyntheticLambda4.f$0 = runningTaskInfo;
        focusTransitionObserver$$ExternalSyntheticLambda4.f$1 = zIsFocusedOnDisplay;
        focusTransitionObserver$$ExternalSyntheticLambda4.f$2 = zHasGlobalFocus;
        VarHandle.storeStoreFence();
        ((HashMap) map).forEach(focusTransitionObserver$$ExternalSyntheticLambda4);
    }
}
