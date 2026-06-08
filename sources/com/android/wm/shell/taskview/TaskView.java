package com.android.wm.shell.taskview;

import android.content.ComponentName;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Handler;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewTreeObserver;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TaskView extends SurfaceView implements SurfaceHolder.Callback, ViewTreeObserver.OnComputeInternalInsetsListener {
    public final Rect mBoundsOnScreen;
    public Insets mCaptionInsets;
    public Handler mHandler;
    public Region mObscuredTouchRegion;
    public final TaskViewController mTaskViewController;
    public final TaskViewTaskController mTaskViewTaskController;
    public final int[] mTmpLocation;
    public final Rect mTmpRect;
    public final Rect mTmpRootRect;

    public TaskView(Context context, TaskViewController taskViewController, TaskViewTaskController taskViewTaskController) {
        super(context, null, 0, 0, true);
        this.mTmpRect = new Rect();
        this.mTmpRootRect = new Rect();
        this.mTmpLocation = new int[2];
        this.mBoundsOnScreen = new Rect();
        this.mTaskViewController = taskViewController;
        this.mTaskViewTaskController = taskViewTaskController;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -4355824220910372709L, 1, Long.valueOf(taskViewTaskController.hashCode()), String.valueOf(hashCode()));
        }
        taskViewTaskController.mTaskViewBase = this;
        this.mHandler = Handler.getMain();
        getHolder().addCallback(this);
    }

    public boolean isMovingWindows() {
        return false;
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnComputeInternalInsetsListener(this);
        this.mHandler = getHandler();
    }

    public final void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
        if (internalInsetsInfo.touchableRegion.isEmpty()) {
            internalInsetsInfo.setTouchableInsets(3);
            View rootView = getRootView();
            rootView.getLocationInWindow(this.mTmpLocation);
            Rect rect = this.mTmpRootRect;
            int[] iArr = this.mTmpLocation;
            rect.set(iArr[0], iArr[1], rootView.getWidth(), rootView.getHeight());
            internalInsetsInfo.touchableRegion.set(this.mTmpRootRect);
        }
        getLocationInWindow(this.mTmpLocation);
        Rect rect2 = this.mTmpRect;
        int[] iArr2 = this.mTmpLocation;
        int i = iArr2[0];
        rect2.set(i, iArr2[1], getWidth() + i, getHeight() + this.mTmpLocation[1]);
        Insets insets = this.mCaptionInsets;
        if (insets != null) {
            this.mTmpRect.inset(insets);
            getBoundsOnScreen(this.mBoundsOnScreen);
            TaskViewTaskController taskViewTaskController = this.mTaskViewTaskController;
            Rect rect3 = this.mBoundsOnScreen;
            taskViewTaskController.setCaptionInsets(new Rect(rect3.left, rect3.top, getWidth() + rect3.right, this.mBoundsOnScreen.top + this.mCaptionInsets.top));
        }
        internalInsetsInfo.touchableRegion.op(this.mTmpRect, Region.Op.DIFFERENCE);
        Region region = this.mObscuredTouchRegion;
        if (region != null) {
            internalInsetsInfo.touchableRegion.op(region, Region.Op.UNION);
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnComputeInternalInsetsListener(this);
        this.mHandler = Handler.getMain();
    }

    public final void onLocationChanged() {
        getBoundsOnScreen(this.mTmpRect);
        this.mTaskViewController.setTaskBounds(this.mTaskViewTaskController, this.mTmpRect);
    }

    @Override // android.view.SurfaceView, android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public final void release() {
        getHolder().removeCallback(this);
        TaskViewTaskController taskViewTaskController = this.mTaskViewTaskController;
        taskViewTaskController.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -5169076939536515312L, 1, Long.valueOf(taskViewTaskController.hashCode()));
        }
        taskViewTaskController.performRelease();
    }

    public final void runOnViewThread(Runnable runnable) {
        if (this.mHandler.getLooper().isCurrentThread()) {
            runnable.run();
        } else {
            this.mHandler.post(runnable);
        }
    }

    public void setHandler(Handler handler) {
        this.mHandler = handler;
    }

    public final void setListener(Executor executor, Listener listener) {
        TaskViewTaskController taskViewTaskController = this.mTaskViewTaskController;
        if (taskViewTaskController.mListener != null) {
            throw new IllegalStateException("Trying to set a listener when one has already been set");
        }
        taskViewTaskController.mListener = listener;
        taskViewTaskController.mListenerExecutor = executor;
    }

    public final void setObscuredTouchRect(Rect rect) {
        this.mObscuredTouchRegion = rect != null ? new Region(rect) : null;
        invalidate();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        getBoundsOnScreen(this.mTmpRect);
        this.mTaskViewController.setTaskBounds(this.mTaskViewTaskController, this.mTmpRect);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        TaskViewTaskController taskViewTaskController = this.mTaskViewTaskController;
        SurfaceControl surfaceControl = getSurfaceControl();
        taskViewTaskController.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -5579796680627634634L, 1, Long.valueOf(taskViewTaskController.hashCode()));
        }
        taskViewTaskController.mSurfaceCreated = true;
        taskViewTaskController.mSurfaceControl = surfaceControl;
        if (surfaceControl != null) {
            taskViewTaskController.mTransaction.setTrustedOverlay(surfaceControl, 1).apply();
        }
        boolean z = taskViewTaskController.mNotifiedForInitialized;
        if (z) {
            if (taskViewTaskController.mListener != null) {
                Executor executor = taskViewTaskController.mListenerExecutor;
                TaskViewTaskController$$ExternalSyntheticLambda1 taskViewTaskController$$ExternalSyntheticLambda1 = new TaskViewTaskController$$ExternalSyntheticLambda1(5);
                taskViewTaskController$$ExternalSyntheticLambda1.f$0 = taskViewTaskController;
                VarHandle.storeStoreFence();
                executor.execute(taskViewTaskController$$ExternalSyntheticLambda1);
            }
        } else if (taskViewTaskController.mListener != null && !z) {
            taskViewTaskController.mNotifiedForInitialized = true;
            Executor executor2 = taskViewTaskController.mListenerExecutor;
            TaskViewTaskController$$ExternalSyntheticLambda1 taskViewTaskController$$ExternalSyntheticLambda12 = new TaskViewTaskController$$ExternalSyntheticLambda1(6);
            taskViewTaskController$$ExternalSyntheticLambda12.f$0 = taskViewTaskController;
            VarHandle.storeStoreFence();
            executor2.execute(taskViewTaskController$$ExternalSyntheticLambda12);
        }
        Executor executor3 = taskViewTaskController.mShellExecutor;
        TaskViewTaskController$$ExternalSyntheticLambda1 taskViewTaskController$$ExternalSyntheticLambda13 = new TaskViewTaskController$$ExternalSyntheticLambda1(0);
        taskViewTaskController$$ExternalSyntheticLambda13.f$0 = taskViewTaskController;
        VarHandle.storeStoreFence();
        executor3.execute(taskViewTaskController$$ExternalSyntheticLambda13);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        TaskViewTaskController taskViewTaskController = this.mTaskViewTaskController;
        taskViewTaskController.getClass();
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_BUBBLES_NOISY_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_BUBBLES_NOISY, -4419738022541379724L, 1, Long.valueOf(taskViewTaskController.hashCode()));
        }
        taskViewTaskController.mSurfaceCreated = false;
        taskViewTaskController.mSurfaceControl = null;
        Executor executor = taskViewTaskController.mShellExecutor;
        TaskViewTaskController$$ExternalSyntheticLambda1 taskViewTaskController$$ExternalSyntheticLambda1 = new TaskViewTaskController$$ExternalSyntheticLambda1(2);
        taskViewTaskController$$ExternalSyntheticLambda1.f$0 = taskViewTaskController;
        VarHandle.storeStoreFence();
        executor.execute(taskViewTaskController$$ExternalSyntheticLambda1);
    }

    @Override // android.view.View
    public final String toString() {
        return this.mTaskViewTaskController.toString();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Listener {
        void onBackPressedOnTaskRoot(int i);

        void onInitialized();

        void onTaskCreated(int i, ComponentName componentName);

        void onTaskRemovalStarted(int i);

        default void onReleased() {
        }

        default void onSurfaceAlreadyCreated() {
        }

        default void onTaskVisibilityChanged(int i, boolean z) {
        }
    }
}
