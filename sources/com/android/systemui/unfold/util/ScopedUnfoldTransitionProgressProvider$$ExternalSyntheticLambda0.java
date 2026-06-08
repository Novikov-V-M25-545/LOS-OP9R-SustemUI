package com.android.systemui.unfold.util;

import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScopedUnfoldTransitionProgressProvider$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ScopedUnfoldTransitionProgressProvider f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ScopedUnfoldTransitionProgressProvider scopedUnfoldTransitionProgressProvider = this.f$0;
        scopedUnfoldTransitionProgressProvider.assertInProgressThread$1();
        synchronized (scopedUnfoldTransitionProgressProvider.lock) {
            try {
                if (scopedUnfoldTransitionProgressProvider.isTransitionRunning) {
                    if (scopedUnfoldTransitionProgressProvider.isReadyToHandleTransition) {
                        Iterator it = scopedUnfoldTransitionProgressProvider.listeners.iterator();
                        while (it.hasNext()) {
                            ((UnfoldTransitionProgressProvider.TransitionProgressListener) it.next()).onTransitionStarted();
                        }
                        if (scopedUnfoldTransitionProgressProvider.lastTransitionProgress != -1.0f) {
                            Iterator it2 = scopedUnfoldTransitionProgressProvider.listeners.iterator();
                            while (it2.hasNext()) {
                                ((UnfoldTransitionProgressProvider.TransitionProgressListener) it2.next()).onTransitionProgress(scopedUnfoldTransitionProgressProvider.lastTransitionProgress);
                            }
                        }
                    } else {
                        scopedUnfoldTransitionProgressProvider.isTransitionRunning = false;
                        Iterator it3 = scopedUnfoldTransitionProgressProvider.listeners.iterator();
                        while (it3.hasNext()) {
                            ((UnfoldTransitionProgressProvider.TransitionProgressListener) it3.next()).onTransitionFinished();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return Unit.INSTANCE;
    }
}
