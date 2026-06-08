package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.input.InputManager;
import android.os.Binder;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Size;
import android.view.Choreographer;
import android.view.IWindowSession;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputEventReceiver;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.window.DesktopModeFlags;
import android.window.InputTransferToken;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.windowdecor.DragDetector;
import com.android.wm.shell.windowdecor.DragResizeWindowGeometry;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DragResizeInputListener implements AutoCloseable {
    public final ShellExecutor mBgExecutor;
    public final Choreographer mChoreographer;
    final IBinder mClientToken;
    public boolean mClosed;
    public final Context mContext;
    public final SurfaceControl mDecorationSurface;
    public final DisplayController mDisplayController;
    public final int mDisplayId;
    public final TaskPositioner mDragPositioningCallback;
    public final DefaultTaskResizeInputEventReceiverFactory mEventReceiverFactory;
    public final Handler mHandler;
    public final DragResizeInputListener$$ExternalSyntheticLambda0 mInitInputChannels;
    public TaskResizeInputEventReceiver mInputEventReceiver;
    public SurfaceControl mInputSinkSurface;
    public final List mOnInitializedCallbacks;
    final IBinder mSinkClientToken;
    public InputChannel mSinkInputChannel;
    public final Supplier mSurfaceControlBuilderSupplier;
    public final Supplier mSurfaceControlTransactionSupplier;
    public final Region mTouchRegion;
    public final IWindowSession mWindowSession;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultTaskResizeInputEventReceiverFactory {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InputSetUpResult {
        public InputChannel mInputChannel;
        public SurfaceControl mInputSinkSurface;
        public InputChannel mSinkInputChannel;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TaskResizeInputEventReceiver extends InputEventReceiver implements DragDetector.MotionEventHandler {
        public TaskPositioner mCallback;
        public Choreographer mChoreographer;
        public DragResizeInputListener$$ExternalSyntheticLambda1 mConsumeBatchEventRunnable;
        public boolean mConsumeBatchEventScheduled;
        public Context mContext;
        public DragResizeInputListener$$ExternalSyntheticLambda3 mDisplayLayoutSizeSupplier;
        public DragDetector mDragDetector;
        public int mDragPointerId;
        public DragResizeWindowGeometry mDragResizeWindowGeometry;
        public Rect mDragStartTaskBounds;
        public InputManager mInputManager;
        public int mLastCursorType;
        public boolean mShouldHandleEvents;
        public Rect mTmpRect;
        public Region mTouchRegion;
        public DragResizeInputListener$$ExternalSyntheticLambda4 mTouchRegionConsumer;

        /* JADX WARN: Removed duplicated region for block: B:44:0x00c8  */
        @Override // com.android.wm.shell.windowdecor.DragDetector.MotionEventHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean handleMotionEvent(android.view.View r12, android.view.MotionEvent r13) {
            /*
                Method dump skipped, instruction units count: 434
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DragResizeInputListener.TaskResizeInputEventReceiver.handleMotionEvent(android.view.View, android.view.MotionEvent):boolean");
        }

        public final void onBatchedInputEventPending(int i) {
            if (this.mConsumeBatchEventScheduled) {
                return;
            }
            this.mChoreographer.postCallback(0, this.mConsumeBatchEventRunnable, null);
            this.mConsumeBatchEventScheduled = true;
        }

        public final void onInputEvent(InputEvent inputEvent) {
            finishInputEvent(inputEvent, !(inputEvent instanceof MotionEvent) ? false : this.mDragDetector.onMotionEvent(null, (MotionEvent) inputEvent));
        }

        public final void updateInputSinkRegionForDrag(Rect rect) {
            this.mTmpRect.set(rect);
            Size size = (Size) this.mDisplayLayoutSizeSupplier.get();
            int i = -rect.left;
            Region region = new Region(i, -rect.top, size.getWidth() + i, size.getHeight() + (-rect.top));
            this.mTmpRect.offsetTo(0, 0);
            region.op(this.mTmpRect, Region.Op.DIFFERENCE);
            this.mTouchRegionConsumer.accept(region);
        }
    }

    public DragResizeInputListener(Context context, IWindowSession iWindowSession, ShellExecutor shellExecutor, ShellExecutor shellExecutor2, ActivityManager.RunningTaskInfo runningTaskInfo, Handler handler, Choreographer choreographer, int i, SurfaceControl surfaceControl, TaskPositioner taskPositioner, Supplier supplier, Supplier supplier2, DisplayController displayController, DesktopModeEventLogger desktopModeEventLogger) {
        DefaultTaskResizeInputEventReceiverFactory defaultTaskResizeInputEventReceiverFactory = new DefaultTaskResizeInputEventReceiverFactory();
        this.mTouchRegion = new Region();
        this.mOnInitializedCallbacks = new ArrayList();
        this.mClosed = false;
        this.mContext = context;
        this.mWindowSession = iWindowSession;
        this.mBgExecutor = shellExecutor2;
        this.mEventReceiverFactory = defaultTaskResizeInputEventReceiverFactory;
        this.mHandler = handler;
        this.mChoreographer = choreographer;
        this.mDisplayId = i;
        SurfaceControl surfaceControlBuild = ((SurfaceControl.Builder) supplier.get()).setName("").build();
        this.mDecorationSurface = surfaceControlBuild;
        surfaceControlBuild.copyFrom(surfaceControl, "DragResizeInputListener");
        this.mDragPositioningCallback = taskPositioner;
        this.mSurfaceControlBuilderSupplier = supplier;
        this.mSurfaceControlTransactionSupplier = supplier2;
        this.mDisplayController = displayController;
        this.mClientToken = new Binder();
        this.mSinkClientToken = new Binder();
        DragResizeInputListener$$ExternalSyntheticLambda0 dragResizeInputListener$$ExternalSyntheticLambda0 = new DragResizeInputListener$$ExternalSyntheticLambda0(0);
        dragResizeInputListener$$ExternalSyntheticLambda0.f$0 = this;
        dragResizeInputListener$$ExternalSyntheticLambda0.f$1 = shellExecutor;
        VarHandle.storeStoreFence();
        this.mInitInputChannels = dragResizeInputListener$$ExternalSyntheticLambda0;
        ((HandlerExecutor) shellExecutor2).execute(dragResizeInputListener$$ExternalSyntheticLambda0);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.mClosed = true;
        DragResizeInputListener$$ExternalSyntheticLambda0 dragResizeInputListener$$ExternalSyntheticLambda0 = this.mInitInputChannels;
        if (dragResizeInputListener$$ExternalSyntheticLambda0 != null) {
            ((HandlerExecutor) this.mBgExecutor).removeCallbacks(dragResizeInputListener$$ExternalSyntheticLambda0);
        }
        TaskResizeInputEventReceiver taskResizeInputEventReceiver = this.mInputEventReceiver;
        if (taskResizeInputEventReceiver != null) {
            taskResizeInputEventReceiver.dispose();
        }
        InputChannel inputChannel = this.mSinkInputChannel;
        if (inputChannel != null) {
            inputChannel.dispose();
        }
        if (this.mInputSinkSurface != null) {
            ((SurfaceControl.Transaction) this.mSurfaceControlTransactionSupplier.get()).remove(this.mInputSinkSurface).apply();
        }
        ShellExecutor shellExecutor = this.mBgExecutor;
        DragResizeInputListener$$ExternalSyntheticLambda1 dragResizeInputListener$$ExternalSyntheticLambda1 = new DragResizeInputListener$$ExternalSyntheticLambda1(0);
        dragResizeInputListener$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ((HandlerExecutor) shellExecutor).execute(dragResizeInputListener$$ExternalSyntheticLambda1);
    }

    public final boolean setGeometry(DragResizeWindowGeometry dragResizeWindowGeometry, int i) {
        if (dragResizeWindowGeometry.equals(this.mInputEventReceiver.mDragResizeWindowGeometry)) {
            return false;
        }
        this.mInputEventReceiver.mDragDetector.mTouchSlop = i;
        this.mTouchRegion.setEmpty();
        Region region = this.mTouchRegion;
        dragResizeWindowGeometry.mTaskEdges.union(region);
        if (DesktopModeFlags.ENABLE_WINDOWING_EDGE_DRAG_RESIZE.isTrue()) {
            DragResizeWindowGeometry.TaskCorners taskCorners = dragResizeWindowGeometry.mLargeTaskCorners;
            region.union(taskCorners.mRightTopCornerBounds);
            region.union(taskCorners.mRightBottomCornerBounds);
            region.union(taskCorners.mLeftTopCornerBounds);
            region.union(taskCorners.mLeftBottomCornerBounds);
        } else {
            DragResizeWindowGeometry.TaskCorners taskCorners2 = dragResizeWindowGeometry.mFineTaskCorners;
            region.union(taskCorners2.mRightTopCornerBounds);
            region.union(taskCorners2.mRightBottomCornerBounds);
            region.union(taskCorners2.mLeftTopCornerBounds);
            region.union(taskCorners2.mLeftBottomCornerBounds);
        }
        TaskResizeInputEventReceiver taskResizeInputEventReceiver = this.mInputEventReceiver;
        taskResizeInputEventReceiver.mDragResizeWindowGeometry = dragResizeWindowGeometry;
        taskResizeInputEventReceiver.mTouchRegion = this.mTouchRegion;
        try {
            this.mWindowSession.updateInputChannel(taskResizeInputEventReceiver.getToken(), (InputTransferToken) null, this.mDisplayId, this.mDecorationSurface, 8, 536870912, 4, this.mTouchRegion);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
        Size size = dragResizeWindowGeometry.mTaskSize;
        ((SurfaceControl.Transaction) this.mSurfaceControlTransactionSupplier.get()).setWindowCrop(this.mInputSinkSurface, size.getWidth(), size.getHeight()).apply();
        this.mTouchRegion.op(0, 0, size.getWidth(), size.getHeight(), Region.Op.DIFFERENCE);
        updateSinkInputChannel(this.mTouchRegion);
        return true;
    }

    public final boolean shouldHandleEvent(MotionEvent motionEvent, Point point) {
        TaskResizeInputEventReceiver taskResizeInputEventReceiver = this.mInputEventReceiver;
        return taskResizeInputEventReceiver != null && taskResizeInputEventReceiver.mDragResizeWindowGeometry.shouldHandleEvent(motionEvent, point);
    }

    public final void updateSinkInputChannel(Region region) {
        try {
            this.mWindowSession.updateInputChannel(this.mSinkInputChannel.getToken(), (InputTransferToken) null, this.mDisplayId, this.mInputSinkSurface, 8, 0, 1, region);
        } catch (RemoteException e) {
            e.rethrowFromSystemServer();
        }
    }
}
