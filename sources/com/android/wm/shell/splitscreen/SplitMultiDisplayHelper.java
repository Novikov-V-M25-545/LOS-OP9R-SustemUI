package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.hardware.display.DisplayManager;
import android.view.SurfaceControl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SplitMultiDisplayHelper {
    public ArrayList displayIds;
    public final DisplayManager displayManager;
    public final Map displayTaskMap = new LinkedHashMap();

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SplitTaskHierarchy {
        public ActivityManager.RunningTaskInfo rootTaskInfo = null;
        public SurfaceControl rootTaskLeash = null;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SplitTaskHierarchy)) {
                return false;
            }
            SplitTaskHierarchy splitTaskHierarchy = (SplitTaskHierarchy) obj;
            return Intrinsics.areEqual(this.rootTaskInfo, splitTaskHierarchy.rootTaskInfo) && Intrinsics.areEqual(this.rootTaskLeash, splitTaskHierarchy.rootTaskLeash);
        }

        public final int hashCode() {
            ActivityManager.RunningTaskInfo runningTaskInfo = this.rootTaskInfo;
            int iHashCode = (runningTaskInfo == null ? 0 : runningTaskInfo.hashCode()) * 29791;
            SurfaceControl surfaceControl = this.rootTaskLeash;
            return (iHashCode + (surfaceControl != null ? surfaceControl.hashCode() : 0)) * 31;
        }

        public final String toString() {
            return "SplitTaskHierarchy(rootTaskInfo=" + this.rootTaskInfo + ", mainStage=null, sideStage=null, rootTaskLeash=" + this.rootTaskLeash + ", splitLayout=null)";
        }
    }

    public SplitMultiDisplayHelper(DisplayManager displayManager) {
        this.displayManager = displayManager;
    }

    public final ActivityManager.RunningTaskInfo getDisplayRootTaskInfo() {
        SplitTaskHierarchy splitTaskHierarchy = (SplitTaskHierarchy) this.displayTaskMap.get(0);
        if (splitTaskHierarchy != null) {
            return splitTaskHierarchy.rootTaskInfo;
        }
        return null;
    }

    public final SurfaceControl getDisplayRootTaskLeash() {
        SplitTaskHierarchy splitTaskHierarchy = (SplitTaskHierarchy) this.displayTaskMap.get(0);
        if (splitTaskHierarchy != null) {
            return splitTaskHierarchy.rootTaskLeash;
        }
        return null;
    }
}
