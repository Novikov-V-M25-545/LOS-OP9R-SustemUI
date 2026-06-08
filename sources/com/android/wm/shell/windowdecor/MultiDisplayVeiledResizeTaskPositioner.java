package com.android.wm.shell.windowdecor;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.hardware.display.DisplayTopology;
import android.os.Handler;
import android.os.IBinder;
import android.view.SurfaceControl;
import android.window.DesktopExperienceFlags;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.MultiDisplayDragMoveBoundsCalculator;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$InputMethod;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$ResizeTrigger;
import com.android.wm.shell.desktopmode.DesktopModeUtils;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MultiDisplayVeiledResizeTaskPositioner implements TaskPositioner, Transitions.TransitionHandler, DisplayController.OnDisplaysChangedListener {
    public int ctrlType;
    public DesktopState desktopState;
    public DesktopTasksController desktopTasksController;
    public DisplayController displayController;
    public Set displayIds;
    public List dragEventListeners;
    public Handler handler;
    public boolean hasMoved;
    public boolean hasMovedTaskSurfaceOffScreen;
    public DesktopModeEventLogger$Companion$InputMethod inputMethod;
    public InteractionJankMonitor interactionJankMonitor;
    public boolean isResizingOrAnimatingResize;
    public MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController;
    public PointF repositionStartPoint;
    public Rect repositionTaskBounds;
    public DesktopModeEventLogger$Companion$ResizeTrigger resizeTrigger;
    public int rotation;
    public Rect stableBounds;
    public int startDisplayId;
    public Rect taskBoundsAtDragStart;
    public MultiDisplayVeiledResizeTaskPositioner$$ExternalSyntheticLambda0 transactionSupplier;
    public Transitions transitions;
    public WindowDecorationWrapper windowDecoration;
    public static final long LONG_CUJ_TIMEOUT_MS = TimeUnit.SECONDS.toMillis(10);
    public static final float ALPHA_FOR_WINDOW_ON_DISPLAY_WITH_CURSOR = 1.0f;
    public static final float ALPHA_FOR_WINDOW_ON_NON_CURSOR_DISPLAY = 0.7f;

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final void addDragEventListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        this.dragEventListeners.add(dragEventListener);
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final void close() {
        this.displayController.removeDisplayWindowListener(this);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    public final boolean isResizing$2() {
        int i = this.ctrlType;
        return ((i & 4) == 0 && (i & 8) == 0 && (i & 1) == 0 && (i & 2) == 0) ? false : true;
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final boolean isResizingOrAnimating() {
        return this.isResizingOrAnimatingResize;
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final Rect onDragPositioningEnd(int i, float f, float f2) {
        DisplayController displayController = this.displayController;
        WindowDecorationWrapper windowDecorationWrapper = this.windowDecoration;
        PointF pointFCalculateDelta = DragPositioningCallbackUtility.calculateDelta(f, f2, this.repositionStartPoint);
        if (isResizing$2()) {
            if (!Intrinsics.areEqual(this.taskBoundsAtDragStart, this.repositionTaskBounds)) {
                DragPositioningCallbackUtility.changeBounds(this.ctrlType, this.repositionTaskBounds, this.taskBoundsAtDragStart, this.stableBounds, pointFCalculateDelta, this.displayController, windowDecorationWrapper, this.desktopState.canEnterDesktopMode());
                Iterator it = this.dragEventListeners.iterator();
                while (it.hasNext()) {
                    ((DragPositioningCallbackUtility.DragEventListener) it.next()).onDragResizeEnded(windowDecorationWrapper.getTaskInfo().taskId, this.resizeTrigger, this.inputMethod, this.repositionTaskBounds);
                }
                windowDecorationWrapper.updateResizeVeil(this.repositionTaskBounds);
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                windowContainerTransaction.setBounds(windowDecorationWrapper.getTaskInfo().token, this.repositionTaskBounds);
                if (DesktopModeUtils.getFreeformCaptionInsets(windowDecorationWrapper.getTaskInfo()) != 0) {
                    windowContainerTransaction.setAppBounds(windowDecorationWrapper.getTaskInfo().token, (Rect) null);
                }
                this.transitions.startTransition(6, windowContainerTransaction, this);
            } else if (this.isResizingOrAnimatingResize) {
                windowDecorationWrapper.hideResizeVeil();
                this.isResizingOrAnimatingResize = false;
            }
            this.interactionJankMonitor.end(106);
        } else {
            DisplayLayout displayLayout = displayController.getDisplayLayout(this.startDisplayId);
            DisplayLayout displayLayout2 = displayController.getDisplayLayout(i);
            if (this.startDisplayId == i || displayLayout == null || displayLayout2 == null) {
                DragPositioningCallbackUtility.updateTaskBounds(this.repositionTaskBounds, this.taskBoundsAtDragStart, this.repositionStartPoint, f, f2);
            } else {
                this.repositionTaskBounds.set(MultiDisplayDragMoveBoundsCalculator.convertGlobalDpToLocalPxForRect(MultiDisplayDragMoveBoundsCalculator.calculateGlobalDpBoundsForDrag(displayLayout, this.repositionStartPoint, this.taskBoundsAtDragStart, displayLayout2, f, f2), displayLayout2));
                if (DesktopExperienceFlags.ENABLE_DRAG_END_STABLE_BOUNDS_RESET.isTrue() && i != this.startDisplayId) {
                    displayLayout2.getStableBounds(this.stableBounds);
                }
            }
            if (!DesktopExperienceFlags.ENABLE_WINDOW_DROP_SMOOTH_TRANSITION.isTrue()) {
                this.multiDisplayDragMoveIndicatorController.onDragEnd(windowDecorationWrapper.getTaskInfo().taskId, new SurfaceControl.Transaction());
            }
            this.interactionJankMonitor.end(110);
        }
        this.ctrlType = 0;
        this.taskBoundsAtDragStart.setEmpty();
        this.repositionStartPoint.set(0.0f, 0.0f);
        this.hasMovedTaskSurfaceOffScreen = false;
        return new Rect(this.repositionTaskBounds);
    }

    /* JADX WARN: Removed duplicated region for block: B:87:0x0294  */
    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Rect onDragPositioningMove(int r23, float r24, float r25) {
        /*
            Method dump skipped, instruction units count: 725
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.MultiDisplayVeiledResizeTaskPositioner.onDragPositioningMove(int, float, float):android.graphics.Rect");
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final Rect onDragPositioningStart(float f, float f2, int i, int i2, int i3) {
        this.ctrlType = i;
        this.startDisplayId = i2;
        this.hasMovedTaskSurfaceOffScreen = false;
        Rect rect = this.taskBoundsAtDragStart;
        WindowDecorationWrapper windowDecorationWrapper = this.windowDecoration;
        rect.set(windowDecorationWrapper.getTaskInfo().configuration.windowConfiguration.getBounds());
        this.repositionStartPoint.set(f, f2);
        this.hasMoved = false;
        this.inputMethod = i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? DesktopModeEventLogger$Companion$InputMethod.UNKNOWN_INPUT_METHOD : DesktopModeEventLogger$Companion$InputMethod.TOUCHPAD : DesktopModeEventLogger$Companion$InputMethod.MOUSE : DesktopModeEventLogger$Companion$InputMethod.STYLUS : DesktopModeEventLogger$Companion$InputMethod.TOUCH;
        if (isResizing$2()) {
            this.resizeTrigger = (i == 1 || i == 2 || i == 4 || i == 8) ? DesktopModeEventLogger$Companion$ResizeTrigger.EDGE : DesktopModeEventLogger$Companion$ResizeTrigger.CORNER;
            Iterator it = this.dragEventListeners.iterator();
            while (it.hasNext()) {
                ((DragPositioningCallbackUtility.DragEventListener) it.next()).onDragResizeStarted(windowDecorationWrapper.getTaskInfo().taskId, this.resizeTrigger, this.inputMethod, this.taskBoundsAtDragStart);
            }
            this.interactionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withSurface(106, windowDecorationWrapper.getContext(), windowDecorationWrapper.getTaskSurface(), this.handler).setTimeout(LONG_CUJ_TIMEOUT_MS));
        }
        this.repositionTaskBounds.set(this.taskBoundsAtDragStart);
        int displayRotation = windowDecorationWrapper.getTaskInfo().configuration.windowConfiguration.getDisplayRotation();
        if (this.stableBounds.isEmpty() || this.rotation != displayRotation) {
            this.rotation = displayRotation;
            DisplayLayout displayLayout = this.displayController.getDisplayLayout(windowDecorationWrapper.getTaskInfo().displayId);
            displayLayout.getClass();
            displayLayout.getStableBounds(this.stableBounds);
        }
        return new Rect(this.repositionTaskBounds);
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onTopologyChanged(DisplayTopology displayTopology) {
        this.displayIds.clear();
        if (displayTopology == null) {
            return;
        }
        this.displayIds.addAll(displayTopology.allNodesIdMap().keySet());
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final void removeDragEventListener(DesktopTilingWindowDecoration desktopTilingWindowDecoration) {
        this.dragEventListeners.remove(desktopTilingWindowDecoration);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final boolean startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2, Transitions.TransitionFinishCallback transitionFinishCallback) {
        for (TransitionInfo.Change change : transitionInfo.getChanges()) {
            if (change.getTaskInfo() != null) {
                SurfaceControl leash = change.getLeash();
                Rect endAbsBounds = change.getEndAbsBounds();
                Point endRelOffset = change.getEndRelOffset();
                transaction.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).setPosition(leash, endRelOffset.x, endRelOffset.y);
                transaction2.setWindowCrop(leash, endAbsBounds.width(), endAbsBounds.height()).setPosition(leash, endRelOffset.x, endRelOffset.y);
            }
        }
        transaction.apply();
        if (this.isResizingOrAnimatingResize) {
            this.windowDecoration.hideResizeVeil();
            this.isResizingOrAnimatingResize = false;
        }
        this.ctrlType = 0;
        transitionFinishCallback.onTransitionFinished(null);
        this.isResizingOrAnimatingResize = false;
        this.interactionJankMonitor.end(110);
        return true;
    }
}
