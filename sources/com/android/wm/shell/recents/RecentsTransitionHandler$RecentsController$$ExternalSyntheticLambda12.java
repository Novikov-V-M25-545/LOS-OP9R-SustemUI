package com.android.wm.shell.recents;

import android.window.TransitionInfo;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.shared.TransitionUtil;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda12 implements ToIntFunction {
    public /* synthetic */ TransitionInfo f$0;

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        TransitionInfo transitionInfo = this.f$0;
        int i = RecentsTransitionHandler.RecentsController.$r8$clinit;
        return TransitionUtil.rootIndexFor((TransitionInfo.Change) obj, transitionInfo);
    }
}
