package com.android.wm.shell.transition;

import android.app.ActivityManager;
import com.android.wm.shell.shared.FocusTransitionListener;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FocusTransitionObserver$$ExternalSyntheticLambda4 implements BiConsumer {
    public /* synthetic */ ActivityManager.RunningTaskInfo f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ActivityManager.RunningTaskInfo runningTaskInfo = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        FocusTransitionObserver$$ExternalSyntheticLambda6 focusTransitionObserver$$ExternalSyntheticLambda6 = new FocusTransitionObserver$$ExternalSyntheticLambda6();
        focusTransitionObserver$$ExternalSyntheticLambda6.f$0 = (FocusTransitionListener) obj;
        focusTransitionObserver$$ExternalSyntheticLambda6.f$1 = runningTaskInfo;
        focusTransitionObserver$$ExternalSyntheticLambda6.f$2 = z;
        focusTransitionObserver$$ExternalSyntheticLambda6.f$3 = z2;
        VarHandle.storeStoreFence();
        ((Executor) obj2).execute(focusTransitionObserver$$ExternalSyntheticLambda6);
    }
}
