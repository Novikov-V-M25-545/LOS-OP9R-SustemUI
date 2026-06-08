package com.android.wm.shell.pip2.phone;

import android.window.TransitionInfo;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class PipTransition$$ExternalSyntheticLambda3 implements Predicate {
    public /* synthetic */ PipTransition f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        PipTransition pipTransition = this.f$0;
        TransitionInfo.Change change = (TransitionInfo.Change) obj;
        pipTransition.getClass();
        return change.getTaskInfo() == null && change.getParent() != null && change.getParent() == pipTransition.mPipTransitionState.getPipTaskToken();
    }
}
