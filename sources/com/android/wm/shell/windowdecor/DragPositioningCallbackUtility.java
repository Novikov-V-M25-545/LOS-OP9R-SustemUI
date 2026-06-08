package com.android.wm.shell.windowdecor;

import android.graphics.PointF;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.window.DesktopModeFlags;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$InputMethod;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$ResizeTrigger;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DragPositioningCallbackUtility {
    public static PointF calculateDelta(float f, float f2, PointF pointF) {
        return new PointF(f - pointF.x, f2 - pointF.y);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean changeBounds(int r12, android.graphics.Rect r13, android.graphics.Rect r14, android.graphics.Rect r15, android.graphics.PointF r16, com.android.wm.shell.common.DisplayController r17, com.android.wm.shell.windowdecor.WindowDecorationWrapper r18, boolean r19) {
        /*
            Method dump skipped, instruction units count: 319
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.changeBounds(int, android.graphics.Rect, android.graphics.Rect, android.graphics.Rect, android.graphics.PointF, com.android.wm.shell.common.DisplayController, com.android.wm.shell.windowdecor.WindowDecorationWrapper, boolean):boolean");
    }

    public static int getInputMethodFromMotionEvent(MotionEvent motionEvent) {
        int toolType;
        if (motionEvent != null && (toolType = motionEvent.getToolType(motionEvent.findPointerIndex(motionEvent.getPointerId(0)))) != 0) {
            if (toolType != 1) {
                int i = 2;
                if (toolType != 2) {
                    i = 3;
                    if (toolType != 3) {
                        return 0;
                    }
                }
                return i;
            }
            int source = motionEvent.getSource();
            if (source == 8194) {
                return 4;
            }
            if (source == 4098) {
                return 1;
            }
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean isExceedingWidthConstraint(int r4, int r5, android.graphics.Rect r6, com.android.wm.shell.common.DisplayController r7, com.android.wm.shell.windowdecor.WindowDecorationWrapper r8, boolean r9) {
        /*
            int r5 = r4 - r5
            r0 = 0
            r1 = 1
            if (r5 <= 0) goto L8
            r5 = r1
            goto L9
        L8:
            r5 = r0
        L9:
            float r2 = (float) r4
            android.app.ActivityManager$RunningTaskInfo r3 = r8.getTaskInfo()
            int r3 = r3.minWidth
            if (r3 >= 0) goto L43
            boolean r3 = isSizeConstraintForDesktopModeEnabled(r9)
            if (r3 == 0) goto L29
            android.content.Context r7 = r8.getDecorWindowContext()
            android.content.res.Resources r7 = r7.getResources()
            r8 = 2131165877(0x7f0702b5, float:1.7945984E38)
            int r7 = com.android.wm.shell.windowdecor.WindowDecoration.loadDimensionPixelSize(r8, r7)
        L27:
            float r7 = (float) r7
            goto L4a
        L29:
            android.app.ActivityManager$RunningTaskInfo r3 = r8.getTaskInfo()
            int r3 = r3.displayId
            com.android.wm.shell.common.DisplayLayout r7 = r7.getDisplayLayout(r3)
            int r7 = r7.mDensityDpi
            float r7 = (float) r7
            r3 = 1003277517(0x3bcccccd, float:0.00625)
            float r7 = r7 * r3
            android.app.ActivityManager$RunningTaskInfo r8 = r8.getTaskInfo()
            int r8 = r8.defaultMinSize
            float r8 = (float) r8
            float r7 = r7 * r8
            goto L4a
        L43:
            android.app.ActivityManager$RunningTaskInfo r7 = r8.getTaskInfo()
            int r7 = r7.minWidth
            goto L27
        L4a:
            int r7 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r7 >= 0) goto L51
            r4 = r5 ^ 1
            return r4
        L51:
            boolean r7 = isSizeConstraintForDesktopModeEnabled(r9)
            if (r7 == 0) goto L60
            int r6 = r6.width()
            if (r4 <= r6) goto L60
            if (r5 == 0) goto L60
            return r1
        L60:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.isExceedingWidthConstraint(int, int, android.graphics.Rect, com.android.wm.shell.common.DisplayController, com.android.wm.shell.windowdecor.WindowDecorationWrapper, boolean):boolean");
    }

    public static boolean isSizeConstraintForDesktopModeEnabled(boolean z) {
        return z && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_SIZE_CONSTRAINTS.isTrue();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean snapTaskBoundsIfNecessary(android.graphics.Rect r5, android.graphics.Rect r6) {
        /*
            int r0 = r6.width()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = r5.left
            int r2 = r6.left
            r3 = 1
            if (r0 >= r2) goto L15
            int r2 = r2 - r0
            r5.offset(r2, r1)
        L13:
            r0 = r3
            goto L1f
        L15:
            int r2 = r6.right
            if (r0 <= r2) goto L1e
            int r2 = r2 - r0
            r5.offset(r2, r1)
            goto L13
        L1e:
            r0 = r1
        L1f:
            int r2 = r5.top
            int r4 = r6.top
            if (r2 >= r4) goto L2a
            int r4 = r4 - r2
            r5.offset(r1, r4)
            return r3
        L2a:
            int r6 = r6.bottom
            if (r2 <= r6) goto L33
            int r6 = r6 - r2
            r5.offset(r1, r6)
            return r3
        L33:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.snapTaskBoundsIfNecessary(android.graphics.Rect, android.graphics.Rect):boolean");
    }

    public static void updateTaskBounds(Rect rect, Rect rect2, PointF pointF, float f, float f2) {
        float f3 = f - pointF.x;
        float f4 = f2 - pointF.y;
        rect.set(rect2);
        rect.offset((int) f3, (int) f4);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface DragEventListener {
        void onDragMove(int i);

        default void onDragResizeEnded(int i, DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger, DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod, Rect rect) {
        }

        default void onDragResizeStarted(int i, DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger, DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod, Rect rect) {
        }
    }
}
