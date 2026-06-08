package com.android.systemui.shared.system;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.os.RemoteException;
import android.util.Log;
import android.window.TaskSnapshot;
import android.window.TaskSnapshotManager;
import com.android.systemui.shared.recents.model.ThumbnailData;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ActivityManagerWrapper {
    public static final ActivityManagerWrapper sInstance;
    public ActivityTaskManager mAtm;

    static {
        ActivityManagerWrapper activityManagerWrapper = new ActivityManagerWrapper();
        activityManagerWrapper.mAtm = ActivityTaskManager.getInstance();
        VarHandle.storeStoreFence();
        sInstance = activityManagerWrapper;
    }

    public static ThumbnailData getTaskThumbnail(int i) {
        TaskSnapshot taskSnapshot;
        try {
            taskSnapshot = TaskSnapshotManager.getInstance().getTaskSnapshot(i, TaskSnapshotManager.convertRetrieveFlag(false));
        } catch (RemoteException e) {
            Log.w("ActivityManagerWrapper", "Failed to retrieve task snapshot", e);
            taskSnapshot = null;
        }
        return taskSnapshot != null ? ThumbnailData.fromSnapshot(taskSnapshot) : new ThumbnailData();
    }

    public static ThumbnailData takeTaskThumbnail(int i) {
        TaskSnapshot taskSnapshotTakeTaskSnapshot;
        try {
            taskSnapshotTakeTaskSnapshot = TaskSnapshotManager.getInstance().takeTaskSnapshot(i, true);
        } catch (RemoteException e) {
            Log.w("ActivityManagerWrapper", "Failed to take task snapshot", e);
            taskSnapshotTakeTaskSnapshot = null;
        }
        return taskSnapshotTakeTaskSnapshot != null ? ThumbnailData.fromSnapshot(taskSnapshotTakeTaskSnapshot) : new ThumbnailData();
    }

    public final ActivityManager.RunningTaskInfo getRunningTask() {
        List tasks = this.mAtm.getTasks(1, false);
        if (tasks.isEmpty()) {
            return null;
        }
        return (ActivityManager.RunningTaskInfo) tasks.get(0);
    }
}
