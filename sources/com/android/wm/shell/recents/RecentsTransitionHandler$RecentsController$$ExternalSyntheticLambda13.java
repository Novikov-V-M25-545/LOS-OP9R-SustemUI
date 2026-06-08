package com.android.wm.shell.recents;

import android.window.TransitionInfo;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import java.util.function.IntFunction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda13 implements IntFunction {
    public /* synthetic */ TransitionInfo f$0;

    @Override // java.util.function.IntFunction
    public final Object apply(int i) {
        TransitionInfo transitionInfo = this.f$0;
        int i2 = RecentsTransitionHandler.RecentsController.$r8$clinit;
        return transitionInfo.getRoot(i).getLeash();
    }
}
