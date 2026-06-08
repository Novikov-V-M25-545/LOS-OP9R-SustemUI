package com.android.systemui.screenshot.appclips;

import android.app.TaskInfo;
import android.os.Build;
import android.util.Log;
import java.util.Set;
import java.util.function.Predicate;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AppClipsViewModel$$ExternalSyntheticLambda7 implements Predicate {
    public /* synthetic */ AppClipsViewModel f$0;
    public /* synthetic */ Set f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        AppClipsViewModel appClipsViewModel = this.f$0;
        Set set = this.f$1;
        TaskInfo taskInfo = (TaskInfo) obj;
        appClipsViewModel.getClass();
        boolean z = Build.IS_DEBUGGABLE;
        String simpleName = Reflection.getOrCreateKotlinClass(AppClipsViewModel.class).getSimpleName();
        if (simpleName == null) {
            simpleName = "";
        }
        if (z) {
            Log.println(3, simpleName, String.format("shouldIncludeTask taskId %d; topActivity %s", Integer.valueOf(taskInfo.taskId), taskInfo.topActivity));
        }
        return !set.contains(Integer.valueOf(taskInfo.taskId)) && taskInfo.isVisible && taskInfo.isRunning && taskInfo.numActivities > 0 && taskInfo.topActivity != null && taskInfo.topActivityInfo != null && taskInfo.getActivityType() == 1;
    }
}
