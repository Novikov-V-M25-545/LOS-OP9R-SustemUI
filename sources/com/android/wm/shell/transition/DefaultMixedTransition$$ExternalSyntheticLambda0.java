package com.android.wm.shell.transition;

import android.window.TransitionInfo;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DefaultMixedTransition$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ DefaultMixedTransition f$0;
    public /* synthetic */ TransitionInfo f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        DefaultMixedTransition defaultMixedTransition = this.f$0;
        TransitionInfo transitionInfo = this.f$1;
        return defaultMixedTransition.mPipHandler.isEnteringPip$1((TransitionInfo.Change) obj, transitionInfo.getType());
    }
}
