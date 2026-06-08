package com.android.wm.shell.recents;

import android.app.ActivityManager;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RecentsTransitionHandler$RecentsController$$ExternalSyntheticLambda9 implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = RecentsTransitionHandler.RecentsController.$r8$clinit;
        return ((ActivityManager.RunningTaskInfo) obj).getActivityType() == 2;
    }
}
