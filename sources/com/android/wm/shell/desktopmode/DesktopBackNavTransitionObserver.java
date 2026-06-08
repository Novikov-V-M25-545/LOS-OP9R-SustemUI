package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.back.BackAnimationController;
import com.android.wm.shell.desktopmode.data.Desk;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.Transitions;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopBackNavTransitionObserver {
    public BackAnimationController backAnimationController;
    public DesksOrganizer desksOrganizer;
    public DesktopMixedTransitionHandler desktopMixedTransitionHandler;
    public DesktopUserRepositories desktopUserRepositories;
    public Transitions transitions;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopBackNavTransitionObserver$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ DesktopBackNavTransitionObserver $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            DesktopBackNavTransitionObserver.logD("onInit", new Object[0]);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TaskToMinimize {
        public final int deskId;
        public final int displayId;
        public final boolean isLastTask;
        public final boolean shouldReparentToDesk;
        public final int taskId;
        public final ActivityManager.RunningTaskInfo taskInfo;

        public TaskToMinimize(ActivityManager.RunningTaskInfo runningTaskInfo, int i, boolean z, boolean z2) {
            int i2 = runningTaskInfo.taskId;
            int i3 = runningTaskInfo.displayId;
            this.taskId = i2;
            this.deskId = i;
            this.displayId = i3;
            this.isLastTask = z;
            this.shouldReparentToDesk = z2;
            this.taskInfo = runningTaskInfo;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TaskToMinimize)) {
                return false;
            }
            TaskToMinimize taskToMinimize = (TaskToMinimize) obj;
            return this.taskId == taskToMinimize.taskId && this.deskId == taskToMinimize.deskId && this.displayId == taskToMinimize.displayId && this.isLastTask == taskToMinimize.isLastTask && this.shouldReparentToDesk == taskToMinimize.shouldReparentToDesk;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.shouldReparentToDesk) + TransitionData$$ExternalSyntheticOutline0.m(KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.displayId, KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.deskId, Integer.hashCode(this.taskId) * 31, 31), 31), 31, this.isLastTask);
        }

        public final String toString() {
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(this.taskId, this.deskId, "TaskToMinimize(taskId=", ", deskId=", ", displayId=");
            sbM.append(this.displayId);
            sbM.append(", isLastTask=");
            sbM.append(this.isLastTask);
            sbM.append(", shouldReparentToDesk=");
            return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(sbM, this.shouldReparentToDesk, ")");
        }
    }

    public static boolean isLastTask(DesktopRepository desktopRepository, ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
        Integer num;
        if (DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            int i2 = runningTaskInfo.taskId;
            Desk desk = desktopRepository.desktopData.getDesk(i);
            if (desk == null || desk.visibleTasks.size() != 1 || (num = (Integer) CollectionsKt.single(desk.visibleTasks)) == null || num.intValue() != i2) {
                return false;
            }
        } else if (desktopRepository.getVisibleTaskCount(runningTaskInfo.displayId) != 1) {
            return false;
        }
        return true;
    }

    public static void logD(String str, Object... objArr) {
        ShellProtoLogGroup shellProtoLogGroup = ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE;
        String strConcat = "%s: ".concat(str);
        SpreadBuilder spreadBuilderM = AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(2, "DesktopBackNavTransitionObserver", objArr);
        ProtoLog.d(shellProtoLogGroup, strConcat, spreadBuilderM.list.toArray(new Object[spreadBuilderM.list.size()]));
    }

    public static List taskChanges(TransitionInfo transitionInfo) {
        ActivityManager.RunningTaskInfo taskInfo;
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            TransitionInfo.Change change = (TransitionInfo.Change) obj;
            if (change.getTaskInfo() != null && ((taskInfo = change.getTaskInfo()) == null || taskInfo.taskId != -1)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:158:0x01c4 A[EDGE_INSN: B:158:0x01c4->B:101:0x01c4 BREAK  A[LOOP:1: B:25:0x0068->B:68:0x012c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01c4 A[EDGE_INSN: B:159:0x01c4->B:101:0x01c4 BREAK  A[LOOP:1: B:25:0x0068->B:68:0x012c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x012c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x012c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onTransitionReady(android.os.IBinder r17, android.window.TransitionInfo r18) {
        /*
            Method dump skipped, instruction units count: 655
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopBackNavTransitionObserver.onTransitionReady(android.os.IBinder, android.window.TransitionInfo):void");
    }
}
