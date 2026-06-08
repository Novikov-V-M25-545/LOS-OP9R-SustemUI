package com.android.wm.shell.windowdecor.tiling;

import android.app.ActivityManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DesktopTilingWindowDecoration$$ExternalSyntheticLambda2 implements Function0 {
    public /* synthetic */ DesktopTilingWindowDecoration f$0;
    public /* synthetic */ ActivityManager.RunningTaskInfo f$1;
    public /* synthetic */ boolean f$2;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke() {
        /*
            r6 = this;
            com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration r0 = r6.f$0
            android.app.ActivityManager$RunningTaskInfo r1 = r6.f$1
            boolean r6 = r6.f$2
            android.content.res.Configuration r2 = r1.configuration
            com.android.wm.shell.ShellTaskOrganizer r3 = r0.shellTaskOrganizer
            com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration$AppResizingHelper r4 = r0.leftTaskResizingHelper
            if (r4 == 0) goto L9b
            com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration$AppResizingHelper r4 = r0.rightTaskResizingHelper
            if (r4 == 0) goto L9b
            boolean r6 = r0.isTilingManagerInitialised
            r4 = 0
            if (r6 != 0) goto L72
            int r6 = r0.displayId
            com.android.wm.shell.windowdecor.tiling.DesktopTilingDividerWindowManager r6 = r0.initTilingManagerForDisplay(r6, r2)
            r0.desktopTilingDividerWindowManager = r6
            r2 = 1
            if (r6 != 0) goto L5b
            java.lang.Object[] r6 = new java.lang.Object[r4]
            com.android.wm.shell.protolog.ShellProtoLogGroup r3 = com.android.wm.shell.protolog.ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE
            r4 = 2
            java.lang.String r5 = "DesktopTilingWindowDecoration"
            kotlin.jvm.internal.SpreadBuilder r6 = com.android.wm.shell.apptoweb.AppToWebRepositoryImpl$$ExternalSyntheticOutline0.m(r4, r5, r6)
            java.util.ArrayList r4 = r6.list
            int r4 = r4.size()
            java.lang.Object[] r4 = new java.lang.Object[r4]
            java.util.ArrayList r6 = r6.list
            java.lang.Object[] r6 = r6.toArray(r4)
            java.lang.String r4 = "%s: Could not initialise the tiling divider window manager, abandoning tiling session"
            com.android.internal.protolog.ProtoLog.e(r3, r4, r6)
            com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration$AppResizingHelper r6 = r0.rightTaskResizingHelper
            if (r6 == 0) goto L4d
            android.app.ActivityManager$RunningTaskInfo r6 = r6.taskInfo
            if (r6 == 0) goto L4d
            int r6 = r6.taskId
            r0.removeTaskIfTiled(r6, r2, r2)
        L4d:
            com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration$AppResizingHelper r6 = r0.leftTaskResizingHelper
            if (r6 == 0) goto La5
            android.app.ActivityManager$RunningTaskInfo r6 = r6.taskInfo
            if (r6 == 0) goto La5
            int r6 = r6.taskId
            r0.removeTaskIfTiled(r6, r2, r2)
            goto La5
        L5b:
            r0.isTilingManagerInitialised = r2
            android.window.DesktopExperienceFlags r6 = android.window.DesktopExperienceFlags.ENABLE_DISPLAY_FOCUS_IN_SHELL_TRANSITIONS
            boolean r6 = r6.isTrue()
            if (r6 == 0) goto L6d
            com.android.wm.shell.transition.FocusTransitionObserver r6 = r0.focusTransitionObserver
            com.android.wm.shell.common.ShellExecutor r2 = r0.mainExecutor
            r6.setLocalFocusTransitionListener(r0, r2)
            goto L72
        L6d:
            r3.addFocusListener(r0)
            r0.isTilingFocused = r2
        L72:
            com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration$AppResizingHelper r6 = r0.leftTaskResizingHelper
            if (r6 == 0) goto L79
            r6.initIfNeeded()
        L79:
            com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration$AppResizingHelper r6 = r0.rightTaskResizingHelper
            if (r6 == 0) goto L80
            r6.initIfNeeded()
        L80:
            com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration$AppResizingHelper r6 = r0.leftTaskResizingHelper
            if (r6 == 0) goto L8d
            com.android.wm.shell.windowdecor.WindowDecorationWrapper r6 = r6.windowDecoration
            if (r6 == 0) goto L8d
            com.android.wm.shell.windowdecor.DragResizeWindowGeometry$DisabledEdge r2 = com.android.wm.shell.windowdecor.DragResizeWindowGeometry.DisabledEdge.RIGHT
            r6.updateDisabledResizingEdge(r2, r4)
        L8d:
            com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration$AppResizingHelper r6 = r0.rightTaskResizingHelper
            if (r6 == 0) goto La5
            com.android.wm.shell.windowdecor.WindowDecorationWrapper r6 = r6.windowDecoration
            if (r6 == 0) goto La5
            com.android.wm.shell.windowdecor.DragResizeWindowGeometry$DisabledEdge r2 = com.android.wm.shell.windowdecor.DragResizeWindowGeometry.DisabledEdge.LEFT
            r6.updateDisabledResizingEdge(r2, r4)
            goto La5
        L9b:
            if (r6 == 0) goto La5
            r3.addTaskVanishedListener(r0)
            com.android.wm.shell.common.DisplayController r6 = r0.displayController
            r6.addDisplayWindowListener(r0)
        La5:
            int r6 = r1.taskId
            boolean r1 = r1.isFocused
            r0.moveTiledPairToFront(r6, r1)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration$$ExternalSyntheticLambda2.invoke():java.lang.Object");
    }
}
