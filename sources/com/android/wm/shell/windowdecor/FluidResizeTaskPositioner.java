package com.android.wm.shell.windowdecor;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration;
import java.util.ArrayList;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FluidResizeTaskPositioner implements TaskPositioner, Transitions.TransitionHandler {
    public int mCtrlType;
    public final DesktopState mDesktopState;
    public final DisplayController mDisplayController;
    public IBinder mDragResizeEndTransition;
    public boolean mHasDragResized;
    public boolean mIsResizingOrAnimatingResize;
    public int mRotation;
    public final ShellTaskOrganizer mTaskOrganizer;
    public final Supplier mTransactionSupplier;
    public final Transitions mTransitions;
    public final WindowDecorationWrapper mWindowDecoration;
    public final ArrayList mDragEventListeners = new ArrayList();
    public final Rect mStableBounds = new Rect();
    public final Rect mTaskBoundsAtDragStart = new Rect();
    public final PointF mRepositionStartPoint = new PointF();
    public final Rect mRepositionTaskBounds = new Rect();

    public FluidResizeTaskPositioner(ShellTaskOrganizer shellTaskOrganizer, Transitions transitions, WindowDecorationWrapper windowDecorationWrapper, DisplayController displayController, Supplier supplier, DesktopState desktopState) {
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mTransitions = transitions;
        this.mWindowDecoration = windowDecorationWrapper;
        this.mDisplayController = displayController;
        this.mTransactionSupplier = supplier;
        this.mDesktopState = desktopState;
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final void addDragEventListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        this.mDragEventListeners.add(dragEventListener);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    public final boolean isResizing$1() {
        int i = this.mCtrlType;
        return ((i & 4) == 0 && (i & 8) == 0 && (i & 1) == 0 && (i & 2) == 0) ? false : true;
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final boolean isResizingOrAnimating() {
        return this.mIsResizingOrAnimatingResize;
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final Rect onDragPositioningEnd(int i, float f, float f2) {
        if (isResizing$1() && this.mHasDragResized) {
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecoration;
            windowContainerTransaction.setDragResizing(windowDecorationWrapper.getTaskInfo().token, false);
            PointF pointFCalculateDelta = DragPositioningCallbackUtility.calculateDelta(f, f2, this.mRepositionStartPoint);
            if (DragPositioningCallbackUtility.changeBounds(this.mCtrlType, this.mRepositionTaskBounds, this.mTaskBoundsAtDragStart, this.mStableBounds, pointFCalculateDelta, this.mDisplayController, this.mWindowDecoration, this.mDesktopState.canEnterDesktopMode())) {
                windowContainerTransaction.setBounds(windowDecorationWrapper.getTaskInfo().token, this.mRepositionTaskBounds);
            }
            this.mDragResizeEndTransition = this.mTransitions.startTransition(6, windowContainerTransaction, this);
        } else if (this.mCtrlType == 0) {
            DragPositioningCallbackUtility.updateTaskBounds(this.mRepositionTaskBounds, this.mTaskBoundsAtDragStart, this.mRepositionStartPoint, f, f2);
        }
        this.mTaskBoundsAtDragStart.setEmpty();
        this.mRepositionStartPoint.set(0.0f, 0.0f);
        this.mCtrlType = 0;
        this.mHasDragResized = false;
        return new Rect(this.mRepositionTaskBounds);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0069  */
    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Rect onDragPositioningMove(int r11, float r12, float r13) {
        /*
            r10 = this;
            android.window.WindowContainerTransaction r11 = new android.window.WindowContainerTransaction
            r11.<init>()
            android.graphics.PointF r0 = r10.mRepositionStartPoint
            android.graphics.PointF r5 = com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.calculateDelta(r12, r13, r0)
            boolean r0 = r10.isResizing$1()
            com.android.wm.shell.windowdecor.WindowDecorationWrapper r9 = r10.mWindowDecoration
            if (r0 == 0) goto L69
            int r1 = r10.mCtrlType
            android.graphics.Rect r2 = r10.mRepositionTaskBounds
            android.graphics.Rect r3 = r10.mTaskBoundsAtDragStart
            android.graphics.Rect r4 = r10.mStableBounds
            com.android.wm.shell.shared.desktopmode.DesktopState r0 = r10.mDesktopState
            boolean r8 = r0.canEnterDesktopMode()
            com.android.wm.shell.common.DisplayController r6 = r10.mDisplayController
            com.android.wm.shell.windowdecor.WindowDecorationWrapper r7 = r10.mWindowDecoration
            boolean r0 = com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.changeBounds(r1, r2, r3, r4, r5, r6, r7, r8)
            if (r0 == 0) goto L69
            boolean r12 = r10.mHasDragResized
            r13 = 1
            if (r12 != 0) goto L54
            java.util.ArrayList r12 = r10.mDragEventListeners
            int r0 = r12.size()
            r1 = 0
        L37:
            if (r1 >= r0) goto L4b
            java.lang.Object r2 = r12.get(r1)
            int r1 = r1 + 1
            com.android.wm.shell.windowdecor.DragPositioningCallbackUtility$DragEventListener r2 = (com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.DragEventListener) r2
            android.app.ActivityManager$RunningTaskInfo r3 = r9.getTaskInfo()
            int r3 = r3.taskId
            r2.onDragMove(r3)
            goto L37
        L4b:
            android.app.ActivityManager$RunningTaskInfo r12 = r9.getTaskInfo()
            android.window.WindowContainerToken r12 = r12.token
            r11.setDragResizing(r12, r13)
        L54:
            android.app.ActivityManager$RunningTaskInfo r12 = r9.getTaskInfo()
            android.window.WindowContainerToken r12 = r12.token
            android.graphics.Rect r0 = r10.mRepositionTaskBounds
            r11.setBounds(r12, r0)
            com.android.wm.shell.ShellTaskOrganizer r12 = r10.mTaskOrganizer
            r12.applyTransaction(r11)
            r10.mHasDragResized = r13
            r10.mIsResizingOrAnimatingResize = r13
            goto L8e
        L69:
            int r11 = r10.mCtrlType
            if (r11 != 0) goto L8e
            java.util.function.Supplier r11 = r10.mTransactionSupplier
            java.lang.Object r11 = r11.get()
            android.view.SurfaceControl$Transaction r11 = (android.view.SurfaceControl.Transaction) r11
            android.graphics.Rect r0 = r10.mRepositionTaskBounds
            android.graphics.Rect r1 = r10.mTaskBoundsAtDragStart
            android.graphics.PointF r2 = r10.mRepositionStartPoint
            com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.updateTaskBounds(r0, r1, r2, r12, r13)
            android.view.SurfaceControl r12 = r9.getTaskSurface()
            int r13 = r0.left
            float r13 = (float) r13
            int r0 = r0.top
            float r0 = (float) r0
            r11.setPosition(r12, r13, r0)
            r11.apply()
        L8e:
            android.graphics.Rect r11 = new android.graphics.Rect
            android.graphics.Rect r10 = r10.mRepositionTaskBounds
            r11.<init>(r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.FluidResizeTaskPositioner.onDragPositioningMove(int, float, float):android.graphics.Rect");
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final Rect onDragPositioningStart(float f, float f2, int i, int i2, int i3) {
        this.mCtrlType = i;
        Rect rect = this.mTaskBoundsAtDragStart;
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecoration;
        rect.set(windowDecorationWrapper.getTaskInfo().configuration.windowConfiguration.getBounds());
        this.mRepositionStartPoint.set(f, f2);
        this.mRepositionTaskBounds.set(this.mTaskBoundsAtDragStart);
        int displayRotation = windowDecorationWrapper.getTaskInfo().configuration.windowConfiguration.getDisplayRotation();
        if (this.mStableBounds.isEmpty() || this.mRotation != displayRotation) {
            this.mRotation = displayRotation;
            this.mDisplayController.getDisplayLayout(windowDecorationWrapper.getDisplay().getDisplayId()).getStableBounds(this.mStableBounds);
        }
        return new Rect(this.mRepositionTaskBounds);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final void onTransitionConsumed(IBinder iBinder, boolean z, SurfaceControl.Transaction transaction) {
        if (iBinder.equals(this.mDragResizeEndTransition)) {
            this.mIsResizingOrAnimatingResize = false;
            this.mDragResizeEndTransition = null;
        }
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final void removeDragEventListener(DesktopTilingWindowDecoration desktopTilingWindowDecoration) {
        this.mDragEventListeners.remove(desktopTilingWindowDecoration);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            SurfaceControl leash = change.getLeash();
            Rect endAbsBounds = change.getEndAbsBounds();
            Point endRelOffset = change.getEndRelOffset();
            transaction.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).setPosition(leash, endRelOffset.x, endRelOffset.y);
            transaction2.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).setPosition(leash, endRelOffset.x, endRelOffset.y);
        }
        transaction.apply();
        if (iBinder.equals(this.mDragResizeEndTransition)) {
            this.mIsResizingOrAnimatingResize = false;
            this.mDragResizeEndTransition = null;
        }
        transitionFinishCallback.onTransitionFinished(null);
        return true;
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final void close() {
    }
}
