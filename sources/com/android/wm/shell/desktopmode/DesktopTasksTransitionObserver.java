package com.android.wm.shell.desktopmode;

import android.app.ActivityManager;
import android.os.IBinder;
import android.window.DesktopModeFlags;
import android.window.TransitionInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.desktopmode.desktopwallpaperactivity.DesktopWallpaperActivityTokenProvider;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.Transitions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopTasksTransitionObserver implements Transitions.TransitionObserver {
    public HashMap closingTransitionToTransitionInfo;
    public DesktopMixedTransitionHandler desktopMixedTransitionHandler;
    public DesktopUserRepositories desktopUserRepositories;
    public DesktopWallpaperActivityTokenProvider desktopWallpaperActivityTokenProvider;
    public ShellTaskOrganizer shellTaskOrganizer;
    public CloseWallpaperTransition transitionToCloseWallpaper;
    public Transitions transitions;

    /* JADX INFO: renamed from: com.android.wm.shell.desktopmode.DesktopTasksTransitionObserver$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ DesktopTasksTransitionObserver $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            DesktopTasksTransitionObserver desktopTasksTransitionObserver = this.$tmp0;
            desktopTasksTransitionObserver.getClass();
            ProtoLog.d(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopTasksTransitionObserver: onInit", new Object[0]);
            desktopTasksTransitionObserver.transitions.registerObserver(desktopTasksTransitionObserver);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CloseWallpaperTransition {
        public int displayId;
        public IBinder transition;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CloseWallpaperTransition)) {
                return false;
            }
            CloseWallpaperTransition closeWallpaperTransition = (CloseWallpaperTransition) obj;
            return Intrinsics.areEqual(this.transition, closeWallpaperTransition.transition) && this.displayId == closeWallpaperTransition.displayId;
        }

        public final int hashCode() {
            return Integer.hashCode(this.displayId) + (this.transition.hashCode() * 31);
        }

        public final String toString() {
            return "CloseWallpaperTransition(transition=" + this.transition + ", displayId=" + this.displayId + ")";
        }
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionFinished(IBinder iBinder, boolean z) {
        Transitions transitions = this.transitions;
        CloseWallpaperTransition closeWallpaperTransition = this.transitionToCloseWallpaper;
        int i = 0;
        if (Intrinsics.areEqual(closeWallpaperTransition != null ? closeWallpaperTransition.transition : null, iBinder)) {
            WindowContainerToken token = this.desktopWallpaperActivityTokenProvider.getToken(closeWallpaperTransition.displayId);
            if (token != null) {
                if (DesktopModeFlags.ENABLE_DESKTOP_WALLPAPER_ACTIVITY_FOR_SYSTEM_USER.isTrue()) {
                    transitions.startTransition(4, new WindowContainerTransaction().reorder(token, false), null);
                } else {
                    transitions.startTransition(2, new WindowContainerTransaction().removeTask(token), null);
                }
            }
            this.transitionToCloseWallpaper = null;
        }
        TransitionInfo transitionInfo = (TransitionInfo) this.closingTransitionToTransitionInfo.remove(iBinder);
        if (transitionInfo == null) {
            return;
        }
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        List changes = transitionInfo.getChanges();
        ArrayList arrayList = new ArrayList();
        for (Object obj : changes) {
            if (((TransitionInfo.Change) obj).getMode() == 2) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            ActivityManager.RunningTaskInfo taskInfo = ((TransitionInfo.Change) obj2).getTaskInfo();
            if (taskInfo != null) {
                arrayList2.add(taskInfo);
            }
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj3;
            if (runningTaskInfo.getWindowingMode() == 5) {
                windowContainerTransaction.removeTask(runningTaskInfo.token);
                ProtoLog.d(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, "DesktopTasksTransitionObserver: removing closing task=%d fully", new Object[]{Integer.valueOf(runningTaskInfo.taskId)});
            }
        }
        if (windowContainerTransaction.isEmpty()) {
            return;
        }
        transitions.startTransition(2, windowContainerTransaction, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x017d A[EDGE_INSN: B:120:0x017d->B:81:0x017d BREAK  A[LOOP:2: B:67:0x013d->B:126:0x013d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0143  */
    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onTransitionReady(android.os.IBinder r11, android.window.TransitionInfo r12, android.view.SurfaceControl.Transaction r13, android.view.SurfaceControl.Transaction r14) {
        /*
            Method dump skipped, instruction units count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.desktopmode.DesktopTasksTransitionObserver.onTransitionReady(android.os.IBinder, android.window.TransitionInfo, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction):void");
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionStarting(IBinder iBinder) {
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionObserver
    public final void onTransitionMerged(IBinder iBinder, IBinder iBinder2) {
    }
}
