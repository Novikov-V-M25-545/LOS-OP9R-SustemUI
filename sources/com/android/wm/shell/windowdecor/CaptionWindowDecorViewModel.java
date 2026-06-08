package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.input.InputManager;
import android.os.Handler;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.ISystemGestureExclusionListener;
import android.view.IWindowManager;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewConfiguration;
import android.window.DesktopExperienceFlags;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarter;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DragDetector;
import com.android.wm.shell.windowdecor.WindowDecoration;
import com.android.wm.shell.windowdecor.WindowDecorationWrapper;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CaptionWindowDecorViewModel implements WindowDecorViewModel, FocusTransitionListener {
    public ShellExecutor mBgExecutor;
    public Context mContext;
    public DesktopConfig mDesktopConfig;
    public DesktopState mDesktopState;
    public DisplayController mDisplayController;
    public Region mExclusionRegion;
    public FocusTransitionObserver mFocusTransitionObserver;
    public AnonymousClass1 mGestureExclusionListener;
    public InputManager mInputManager;
    public Choreographer mMainChoreographer;
    public ShellExecutor mMainExecutor;
    public Handler mMainHandler;
    public RootTaskDisplayAreaOrganizer mRootTaskDisplayAreaOrganizer;
    public boolean mShouldPilferCaptionEvents;
    public SyncTransactionQueue mSyncQueue;
    public TaskOperations mTaskOperations;
    public ShellTaskOrganizer mTaskOrganizer;
    public Transitions mTransitions;
    public SparseArray mWindowDecorByTaskId;
    public WindowDecorViewHostSupplier mWindowDecorViewHostSupplier;
    public WindowDecorationWrapper.Factory mWindowDecorationWrapperFactory;
    public IWindowManager mWindowManager;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends ISystemGestureExclusionListener.Stub {
        public AnonymousClass1() {
        }

        public final void onSystemGestureExclusionChanged(int i, Region region, Region region2) {
            if (CaptionWindowDecorViewModel.this.mContext.getDisplayId() != i) {
                return;
            }
            ShellExecutor shellExecutor = CaptionWindowDecorViewModel.this.mMainExecutor;
            CaptionWindowDecorViewModel$1$$ExternalSyntheticLambda0 captionWindowDecorViewModel$1$$ExternalSyntheticLambda0 = new CaptionWindowDecorViewModel$1$$ExternalSyntheticLambda0();
            captionWindowDecorViewModel$1$$ExternalSyntheticLambda0.f$0 = this;
            captionWindowDecorViewModel$1$$ExternalSyntheticLambda0.f$1 = region;
            captionWindowDecorViewModel$1$$ExternalSyntheticLambda0.f$2 = i;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(captionWindowDecorViewModel$1$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CaptionTouchEventListener implements View.OnClickListener, View.OnTouchListener, DragDetector.MotionEventHandler {
        public int mDisplayId;
        public DragDetector mDragDetector;
        public int mDragPointerId;
        public FluidResizeTaskPositioner mDragPositioningCallback;
        public boolean mIsDragging;
        public int mTaskId;
        public WindowContainerToken mTaskToken;
        public /* synthetic */ CaptionWindowDecorViewModel this$0;

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
        
            if (r0 != 3) goto L19;
         */
        @Override // com.android.wm.shell.windowdecor.DragDetector.MotionEventHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final boolean handleMotionEvent(android.view.View r9, android.view.MotionEvent r10) {
            /*
                Method dump skipped, instruction units count: 216
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.CaptionWindowDecorViewModel.CaptionTouchEventListener.handleMotionEvent(android.view.View, android.view.MotionEvent):boolean");
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int id = view.getId();
            if (id == R.id.close_window) {
                TaskOperations taskOperations = this.this$0.mTaskOperations;
                WindowContainerToken windowContainerToken = this.mTaskToken;
                taskOperations.getClass();
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                windowContainerTransaction.removeTask(windowContainerToken);
                taskOperations.mTransitionStarter.startRemoveTransition(windowContainerTransaction);
                return;
            }
            if (id == R.id.back_button) {
                TaskOperations taskOperations2 = this.this$0.mTaskOperations;
                int i = this.mDisplayId;
                taskOperations2.sendBackEvent(0, i);
                taskOperations2.sendBackEvent(1, i);
                return;
            }
            if (id == R.id.minimize_window) {
                TaskOperations taskOperations3 = this.this$0.mTaskOperations;
                WindowContainerToken windowContainerToken2 = this.mTaskToken;
                int i2 = this.mTaskId;
                taskOperations3.getClass();
                WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
                windowContainerTransaction2.reorder(windowContainerToken2, false);
                taskOperations3.mTransitionStarter.startMinimizedModeTransition(windowContainerTransaction2, i2, false);
                return;
            }
            if (id == R.id.maximize_window) {
                ActivityManager.RunningTaskInfo runningTaskInfo = this.this$0.mTaskOrganizer.getRunningTaskInfo(this.mTaskId);
                DisplayAreaInfo displayAreaInfo = this.this$0.mRootTaskDisplayAreaOrganizer.getDisplayAreaInfo(runningTaskInfo.displayId);
                TaskOperations taskOperations4 = this.this$0.mTaskOperations;
                int windowingMode = displayAreaInfo.configuration.windowConfiguration.getWindowingMode();
                taskOperations4.getClass();
                WindowContainerTransaction windowContainerTransaction3 = new WindowContainerTransaction();
                int i3 = runningTaskInfo.getWindowingMode() != 1 ? 1 : 5;
                windowContainerTransaction3.setWindowingMode(runningTaskInfo.token, i3 != windowingMode ? i3 : 0);
                if (i3 == 1) {
                    windowContainerTransaction3.setBounds(runningTaskInfo.token, (Rect) null);
                }
                taskOperations4.mTransitionStarter.startWindowingModeTransition(i3, windowContainerTransaction3);
            }
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (view.getId() != R.id.caption) {
                return false;
            }
            if (motionEvent.getAction() == 0) {
                if (!this.this$0.mFocusTransitionObserver.hasGlobalFocus(this.this$0.mTaskOrganizer.getRunningTaskInfo(this.mTaskId))) {
                    WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                    windowContainerTransaction.reorder(this.mTaskToken, true, true);
                    this.this$0.mSyncQueue.queue(windowContainerTransaction);
                }
            }
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.this$0.mWindowDecorByTaskId.get(this.mTaskId);
            int actionMasked = motionEvent.getActionMasked();
            boolean z = actionMasked == 0;
            boolean z2 = actionMasked == 3 || actionMasked == 1;
            if (z) {
                boolean zCheckTouchEventInCustomizableRegion = windowDecorationWrapper.checkTouchEventInCustomizableRegion(motionEvent);
                boolean zContains = this.this$0.mExclusionRegion.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
                boolean zIsTransparentCaptionBarAppearance = TaskInfoKt.isTransparentCaptionBarAppearance(windowDecorationWrapper.getTaskInfo());
                int[] iArr = new int[2];
                view.getLocationInWindow(iArr);
                boolean zShouldResizeListenerHandleEvent = windowDecorationWrapper.shouldResizeListenerHandleEvent(motionEvent, new Point(iArr[0], iArr[1]));
                this.this$0.mShouldPilferCaptionEvents = ((zCheckTouchEventInCustomizableRegion && zContains && zIsTransparentCaptionBarAppearance) || zShouldResizeListenerHandleEvent) ? false : true;
            }
            CaptionWindowDecorViewModel captionWindowDecorViewModel = this.this$0;
            if (!captionWindowDecorViewModel.mShouldPilferCaptionEvents) {
                return false;
            }
            InputManager inputManager = captionWindowDecorViewModel.mInputManager;
            if (inputManager != null) {
                inputManager.pilferPointers(view.getViewRootImpl().getInputToken());
            }
            if (z2) {
                this.this$0.mShouldPilferCaptionEvents = false;
            }
            return this.mDragDetector.onMotionEvent(null, motionEvent);
        }
    }

    public final void createWindowDecoration$1(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper != null) {
            windowDecorationWrapper.close();
        }
        WindowDecorationWrapper.Factory factory = this.mWindowDecorationWrapperFactory;
        Context context = this.mContext;
        Context contextCreateContextAsUser = context.createContextAsUser(UserHandle.of(runningTaskInfo.userId), 0);
        DisplayController displayController = this.mDisplayController;
        ShellTaskOrganizer shellTaskOrganizer = this.mTaskOrganizer;
        Handler handler = this.mMainHandler;
        Transitions transitions = this.mTransitions;
        ShellExecutor shellExecutor = this.mMainExecutor;
        ShellExecutor shellExecutor2 = this.mBgExecutor;
        Choreographer choreographer = this.mMainChoreographer;
        WindowDecorViewHostSupplier windowDecorViewHostSupplier = this.mWindowDecorViewHostSupplier;
        DesktopConfig desktopConfig = this.mDesktopConfig;
        CaptionWindowDecoration captionWindowDecoration = new CaptionWindowDecoration(context, handler, transitions, contextCreateContextAsUser, displayController, shellTaskOrganizer, runningTaskInfo, surfaceControl, new DesktopModeWindowDecoration$$ExternalSyntheticLambda4(0), new EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0(), new DesktopModeWindowDecoration$$ExternalSyntheticLambda4(1), new DesktopModeWindowDecoration$$ExternalSyntheticLambda4(2), new WindowDecoration.AnonymousClass2(), windowDecorViewHostSupplier, new DesktopModeEventLogger(), shellExecutor2);
        captionWindowDecoration.mRelayoutParams = new WindowDecoration.RelayoutParams();
        captionWindowDecoration.mResult = new WindowDecoration.RelayoutResult();
        captionWindowDecoration.mHandler = handler;
        captionWindowDecoration.mMainExecutor = shellExecutor;
        captionWindowDecoration.mChoreographer = choreographer;
        captionWindowDecoration.mDesktopConfig = desktopConfig;
        VarHandle.storeStoreFence();
        factory.getClass();
        WindowDecorationWrapper windowDecorationWrapper2 = new WindowDecorationWrapper(null, null, captionWindowDecoration);
        this.mWindowDecorByTaskId.put(runningTaskInfo.taskId, windowDecorationWrapper2);
        FluidResizeTaskPositioner fluidResizeTaskPositioner = new FluidResizeTaskPositioner(this.mTaskOrganizer, this.mTransitions, windowDecorationWrapper2, this.mDisplayController, new EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0(), this.mDesktopState);
        CaptionTouchEventListener captionTouchEventListener = new CaptionTouchEventListener();
        captionTouchEventListener.this$0 = this;
        captionTouchEventListener.mDragPointerId = -1;
        captionTouchEventListener.mTaskId = runningTaskInfo.taskId;
        captionTouchEventListener.mTaskToken = runningTaskInfo.token;
        captionTouchEventListener.mDragPositioningCallback = fluidResizeTaskPositioner;
        captionTouchEventListener.mDragDetector = new DragDetector(captionTouchEventListener, 0L, ViewConfiguration.get(this.mContext).getScaledTouchSlop());
        captionTouchEventListener.mDisplayId = runningTaskInfo.displayId;
        VarHandle.storeStoreFence();
        windowDecorationWrapper2.setCaptionListeners(captionTouchEventListener, captionTouchEventListener, null, null);
        windowDecorationWrapper2.setDragPositioningCallback(fluidResizeTaskPositioner);
        windowDecorationWrapper2.setTaskDragResizer(fluidResizeTaskPositioner);
        windowDecorationWrapper2.relayout(runningTaskInfo, transaction, transaction2, this.mFocusTransitionObserver.hasGlobalFocus(runningTaskInfo), this.mExclusionRegion, surfaceControl);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public final void destroyWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo) {
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.removeReturnOld(runningTaskInfo.taskId);
        if (windowDecorationWrapper == null) {
            return;
        }
        windowDecorationWrapper.close();
    }

    @Override // com.android.wm.shell.shared.FocusTransitionListener
    public final void onFocusedTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper != null) {
            windowDecorationWrapper.relayout(windowDecorationWrapper.getTaskInfo(), z2, windowDecorationWrapper.getExclusionRegion());
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public final void onTaskChanging(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (!shouldShowWindowDecor$1(runningTaskInfo)) {
            if (windowDecorationWrapper != null) {
                destroyWindowDecoration(runningTaskInfo);
            }
        } else if (windowDecorationWrapper == null) {
            createWindowDecoration$1(runningTaskInfo, surfaceControl, transaction, transaction2);
        } else {
            windowDecorationWrapper.relayout(runningTaskInfo, transaction, transaction2, this.mFocusTransitionObserver.hasGlobalFocus(runningTaskInfo), this.mExclusionRegion, surfaceControl);
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public final void onTaskClosing(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper == null) {
            return;
        }
        windowDecorationWrapper.relayout(runningTaskInfo, transaction, transaction2, this.mFocusTransitionObserver.hasGlobalFocus(runningTaskInfo), this.mExclusionRegion, null);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public final void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper == null) {
            return;
        }
        if (!shouldShowWindowDecor$1(runningTaskInfo)) {
            destroyWindowDecoration(runningTaskInfo);
        } else if (DesktopExperienceFlags.ENABLE_DISPLAY_FOCUS_IN_SHELL_TRANSITIONS.isTrue()) {
            windowDecorationWrapper.relayout(runningTaskInfo, windowDecorationWrapper.getHasGlobalFocus(), windowDecorationWrapper.getExclusionRegion());
        } else {
            windowDecorationWrapper.relayout(runningTaskInfo, runningTaskInfo.isFocused, windowDecorationWrapper.getExclusionRegion());
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public final boolean onTaskOpening(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (!shouldShowWindowDecor$1(runningTaskInfo)) {
            return false;
        }
        createWindowDecoration$1(runningTaskInfo, surfaceControl, transaction, transaction2);
        return true;
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.mTaskOrganizer.getRunningTaskInfo(runningTaskInfo.taskId) == null) {
            destroyWindowDecoration(runningTaskInfo);
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public final void setFreeformTaskTransitionStarter(FreeformTaskTransitionStarter freeformTaskTransitionStarter) {
        this.mTaskOperations = new TaskOperations(freeformTaskTransitionStarter, this.mContext);
    }

    public final boolean shouldShowWindowDecor$1(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.mDisplayController.mDisplayManager.getDisplay(runningTaskInfo.displayId) == null) {
            return false;
        }
        if (runningTaskInfo.getWindowingMode() == 5) {
            return true;
        }
        if (runningTaskInfo.getWindowingMode() == 2 || runningTaskInfo.getActivityType() != 1) {
            return false;
        }
        DisplayAreaInfo displayAreaInfo = this.mRootTaskDisplayAreaOrganizer.getDisplayAreaInfo(runningTaskInfo.displayId);
        if (displayAreaInfo != null) {
            return displayAreaInfo.configuration.windowConfiguration.getWindowingMode() == 5;
        }
        if (this.mContext.getPackageManager().hasSystemFeature("android.hardware.type.pc")) {
            return true;
        }
        return (runningTaskInfo.displayId == 0 || Settings.Global.getInt(this.mContext.getContentResolver(), "force_desktop_mode_on_external_displays", 0) == 0) ? false : true;
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public final void setSplitScreenController(SplitScreenController splitScreenController) {
    }
}
