package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.os.IBinder;
import android.window.WindowContainerToken;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class StageTaskListener$$ExternalSyntheticLambda8 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return ((ActivityManager.RunningTaskInfo) obj).token.equals((WindowContainerToken) obj2);
            default:
                return ((ActivityManager.RunningTaskInfo) obj).token.asBinder() == ((IBinder) obj2);
        }
    }
}
