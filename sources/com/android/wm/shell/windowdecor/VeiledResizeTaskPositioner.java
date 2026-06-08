package com.android.wm.shell.windowdecor;

import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.Choreographer;
import android.view.SurfaceControl;
import android.window.TransitionInfo;
import android.window.TransitionRequestInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VeiledResizeTaskPositioner implements TaskPositioner, Transitions.TransitionHandler {
    public static final long LONG_CUJ_TIMEOUT_MS = TimeUnit.SECONDS.toMillis(10);
    public int mCtrlType;
    public DesktopState mDesktopState;
    public DisplayController mDisplayController;
    public ArrayList mDragEventListeners;
    public Handler mHandler;
    public InteractionJankMonitor mInteractionJankMonitor;
    public boolean mIsResizingOrAnimatingResize;
    public PointF mRepositionStartPoint;
    public Rect mRepositionTaskBounds;
    public int mRotation;
    public Rect mStableBounds;
    public Rect mTaskBoundsAtDragStart;
    public EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0 mTransactionSupplier;
    public Transitions mTransitions;
    public WindowDecorationWrapper mWindowDecoration;

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final void addDragEventListener(DragPositioningCallbackUtility.DragEventListener dragEventListener) {
        this.mDragEventListeners.add(dragEventListener);
    }

    @Override // com.android.wm.shell.transition.Transitions.TransitionHandler
    public final WindowContainerTransaction handleRequest(IBinder iBinder, TransitionRequestInfo transitionRequestInfo) {
        return null;
    }

    public final boolean isResizing$3() {
        int i = this.mCtrlType;
        return ((i & 4) == 0 && (i & 8) == 0 && (i & 1) == 0 && (i & 2) == 0) ? false : true;
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final boolean isResizingOrAnimating() {
        return this.mIsResizingOrAnimatingResize;
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final Rect onDragPositioningEnd(int i, float f, float f2) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecoration;
        PointF pointFCalculateDelta = DragPositioningCallbackUtility.calculateDelta(f, f2, this.mRepositionStartPoint);
        if (isResizing$3()) {
            if (!this.mTaskBoundsAtDragStart.equals(this.mRepositionTaskBounds)) {
                DragPositioningCallbackUtility.changeBounds(this.mCtrlType, this.mRepositionTaskBounds, this.mTaskBoundsAtDragStart, this.mStableBounds, pointFCalculateDelta, this.mDisplayController, this.mWindowDecoration, this.mDesktopState.canEnterDesktopMode());
                windowDecorationWrapper.updateResizeVeil(this.mRepositionTaskBounds);
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                windowContainerTransaction.setBounds(windowDecorationWrapper.getTaskInfo().token, this.mRepositionTaskBounds);
                this.mTransitions.startTransition(6, windowContainerTransaction, this);
            } else if (this.mIsResizingOrAnimatingResize) {
                windowDecorationWrapper.hideResizeVeil();
                this.mIsResizingOrAnimatingResize = false;
            }
            this.mInteractionJankMonitor.end(106);
        } else {
            DragPositioningCallbackUtility.updateTaskBounds(this.mRepositionTaskBounds, this.mTaskBoundsAtDragStart, this.mRepositionStartPoint, f, f2);
            this.mInteractionJankMonitor.end(110);
        }
        this.mCtrlType = 0;
        this.mTaskBoundsAtDragStart.setEmpty();
        this.mRepositionStartPoint.set(0.0f, 0.0f);
        return new Rect(this.mRepositionTaskBounds);
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final Rect onDragPositioningMove(int i, float f, float f2) {
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecoration;
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = this.mHandler;
        if (looperMyLooper != handler.getLooper()) {
            throw new IllegalStateException("This method must run on the shell main thread.");
        }
        PointF pointFCalculateDelta = DragPositioningCallbackUtility.calculateDelta(f, f2, this.mRepositionStartPoint);
        if (isResizing$3() && DragPositioningCallbackUtility.changeBounds(this.mCtrlType, this.mRepositionTaskBounds, this.mTaskBoundsAtDragStart, this.mStableBounds, pointFCalculateDelta, this.mDisplayController, this.mWindowDecoration, this.mDesktopState.canEnterDesktopMode())) {
            if (this.mIsResizingOrAnimatingResize) {
                windowDecorationWrapper.updateResizeVeil(this.mRepositionTaskBounds);
            } else {
                ArrayList arrayList = this.mDragEventListeners;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((DragPositioningCallbackUtility.DragEventListener) obj).onDragMove(windowDecorationWrapper.getTaskInfo().taskId);
                }
                windowDecorationWrapper.showResizeVeil(this.mRepositionTaskBounds);
                this.mIsResizingOrAnimatingResize = true;
            }
        } else if (this.mCtrlType == 0) {
            this.mInteractionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withSurface(110, windowDecorationWrapper.getContext(), windowDecorationWrapper.getTaskSurface(), handler).setTimeout(LONG_CUJ_TIMEOUT_MS));
            this.mTransactionSupplier.getClass();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            DragPositioningCallbackUtility.updateTaskBounds(this.mRepositionTaskBounds, this.mTaskBoundsAtDragStart, this.mRepositionStartPoint, f, f2);
            transaction.setPosition(windowDecorationWrapper.getTaskSurface(), r1.left, r1.top);
            transaction.setFrameTimeline(Choreographer.getInstance().getVsyncId());
            transaction.apply();
        }
        return new Rect(this.mRepositionTaskBounds);
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final Rect onDragPositioningStart(float f, float f2, int i, int i2, int i3) {
        this.mCtrlType = i;
        Rect rect = this.mTaskBoundsAtDragStart;
        WindowDecorationWrapper windowDecorationWrapper = this.mWindowDecoration;
        rect.set(windowDecorationWrapper.getTaskInfo().configuration.windowConfiguration.getBounds());
        this.mRepositionStartPoint.set(f, f2);
        if (isResizing$3()) {
            this.mInteractionJankMonitor.begin(InteractionJankMonitor.Configuration.Builder.withSurface(106, windowDecorationWrapper.getContext(), windowDecorationWrapper.getTaskSurface(), this.mHandler).setTimeout(LONG_CUJ_TIMEOUT_MS));
        }
        this.mRepositionTaskBounds.set(this.mTaskBoundsAtDragStart);
        int displayRotation = windowDecorationWrapper.getTaskInfo().configuration.windowConfiguration.getDisplayRotation();
        if (this.mStableBounds.isEmpty() || this.mRotation != displayRotation) {
            this.mRotation = displayRotation;
            this.mDisplayController.getDisplayLayout(windowDecorationWrapper.getDisplay().getDisplayId()).getStableBounds(this.mStableBounds);
        }
        return new Rect(this.mRepositionTaskBounds);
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
        if (this.mIsResizingOrAnimatingResize) {
            this.mWindowDecoration.hideResizeVeil();
            this.mIsResizingOrAnimatingResize = false;
        }
        this.mCtrlType = 0;
        transitionFinishCallback.onTransitionFinished(null);
        this.mIsResizingOrAnimatingResize = false;
        this.mInteractionJankMonitor.end(110);
        return true;
    }

    @Override // com.android.wm.shell.windowdecor.TaskPositioner
    public final void close() {
    }
}
