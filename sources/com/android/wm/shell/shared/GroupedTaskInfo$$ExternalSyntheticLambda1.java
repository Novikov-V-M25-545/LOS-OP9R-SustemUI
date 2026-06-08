package com.android.wm.shell.shared;

import android.app.TaskInfo;
import android.app.WindowConfiguration;
import android.content.Intent;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import java.util.function.Function;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class GroupedTaskInfo$$ExternalSyntheticLambda1 implements Function {
    public /* synthetic */ GroupedTaskInfo f$0;

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        TaskInfo taskInfo = (TaskInfo) obj;
        this.f$0.getClass();
        if (taskInfo == null) {
            return null;
        }
        boolean z = (taskInfo.baseIntent.getFlags() & 8388608) != 0;
        StringBuilder sb = new StringBuilder("id=");
        sb.append(taskInfo.taskId);
        sb.append(" winMode=");
        sb.append(WindowConfiguration.windowingModeToString(taskInfo.getWindowingMode()));
        sb.append(" visReq=");
        sb.append(taskInfo.isVisibleRequested);
        sb.append(" vis=");
        BiometricUnlockLogger$$ExternalSyntheticOutline0.m(" excluded=", " baseIntent=", sb, taskInfo.isVisible, z);
        Intent intent = taskInfo.baseIntent;
        sb.append((intent == null || intent.getComponent() == null) ? "null" : taskInfo.baseIntent.getComponent().flattenToShortString());
        return sb.toString();
    }
}
