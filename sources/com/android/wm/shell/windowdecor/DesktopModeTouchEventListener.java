package com.android.wm.shell.windowdecor;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.input.InputManager;
import android.os.SystemProperties;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewRootImpl;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.wm.shell.R;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.desktopmode.DesktopImeHandler;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$InputMethod;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$MinimizeReason;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$UnminimizeReason;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import com.android.wm.shell.desktopmode.common.ToggleTaskSizeInteraction;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel;
import com.android.wm.shell.windowdecor.DragDetector;
import com.android.wm.shell.windowdecor.common.WindowDecorationGestureExclusionTracker;
import com.android.wm.shell.windowdecor.extension.TaskInfoKt;
import java.lang.invoke.VarHandle;
import java.util.function.Supplier;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DesktopModeTouchEventListener extends GestureDetector.SimpleOnGestureListener implements View.OnClickListener, View.OnTouchListener, View.OnLongClickListener, View.OnGenericMotionListener, DragDetector.MotionEventHandler {
    public static final boolean DEBUG_MOTION_EVENTS = SystemProperties.getBoolean("persist.wm.debug.window_decoration_motion_events_debug", false);
    public DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda0 mAppHandleMotionEventHandler;
    public DesktopImeHandler mCaptionTouchStatusListener;
    public Context mContext;
    public Rect mCurrentBounds;
    public int mCurrentPointerIconType;
    public DesktopModeUiEventLogger mDesktopModeUiEventLogger;
    public DesktopTasksController mDesktopTasksController;
    public DesktopUserRepositories mDesktopUserRepositories;
    public boolean mDragInterrupted;
    public int mDragPointerId;
    public TaskPositioner mDragPositioningCallback;
    public FocusTransitionObserver mFocusTransitionObserver;
    public GestureDetector mGestureDetector;
    public WindowDecorationGestureExclusionTracker mGestureExclusionTracker;
    public DragDetector mHandleDragDetector;
    public DragDetector mHeaderDragDetector;
    public InputManager mInputManager;
    public boolean mIsCustomHeaderGesture;
    public boolean mIsDragging;
    public boolean mIsResizeGesture;
    public boolean mLongClickDisabled;
    public MotionEvent mMotionEvent;
    public MultiDisplayDragMoveIndicatorController mMultiDisplayDragMoveIndicatorController;
    public Rect mOnDragStartInitialBounds;
    public ShellDesktopState mShellDesktopState;
    public int mTaskId;
    public TaskOperations mTaskOperations;
    public Supplier mTransactionFactory;
    public WindowDecorationActions mWindowDecorationActions;
    public DesktopModeWindowDecorViewModel.AnonymousClass1 mWindowDecorationFinder;

    public static DesktopModeEventLogger$Companion$InputMethod getInputMethod(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return DesktopModeEventLogger$Companion$InputMethod.UNKNOWN_INPUT_METHOD;
        }
        int toolType = motionEvent.getToolType(motionEvent.findPointerIndex(motionEvent.getPointerId(0)));
        return toolType == 2 ? DesktopModeEventLogger$Companion$InputMethod.STYLUS : toolType == 3 ? DesktopModeEventLogger$Companion$InputMethod.MOUSE : (toolType == 1 && motionEvent.getSource() == 8194) ? DesktopModeEventLogger$Companion$InputMethod.TOUCHPAD : (toolType == 1 && motionEvent.getSource() == 4098) ? DesktopModeEventLogger$Companion$InputMethod.TOUCH : DesktopModeEventLogger$Companion$InputMethod.UNKNOWN_INPUT_METHOD;
    }

    public static String getResourceName(View view) {
        if (view == null) {
            return "null";
        }
        int id = view.getId();
        return id == R.id.back_button ? "back_button" : id == R.id.caption_handle ? "caption_handle" : id == R.id.close_window ? "close_window" : id == R.id.desktop_mode_caption ? "desktop_mode_caption" : id == R.id.maximize_window ? "maximize_window" : id == R.id.minimize_window ? "minimize_window" : id == R.id.open_menu_button ? "open_menu_button" : "unknown";
    }

    public final void debugLogD(String str, Object... objArr) {
        if (DEBUG_MOTION_EVENTS) {
            logD(str, objArr);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x012e, code lost:
    
        if (r11 != 3) goto L89;
     */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0697  */
    @Override // com.android.wm.shell.windowdecor.DragDetector.MotionEventHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean handleMotionEvent(android.view.View r29, android.view.MotionEvent r30) {
        /*
            Method dump skipped, instruction units count: 1952
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DesktopModeTouchEventListener.handleMotionEvent(android.view.View, android.view.MotionEvent):boolean");
    }

    public final void logD(String str, Object... objArr) {
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_WINDOW_DECORATION_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION, 1896451339336234534L, 4, "DesktopModeTouchEventListener", Long.valueOf(this.mTaskId), String.format(str, objArr));
        }
    }

    public final void moveTaskToFront(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.mFocusTransitionObserver.hasGlobalFocus(runningTaskInfo)) {
            debugLogD("moveTaskToFront already had global focus, skipping  display=%d globallyFocusedTaskId=%d globallyFocusedDisplayId=%d", Integer.valueOf(runningTaskInfo.displayId), Integer.valueOf(this.mFocusTransitionObserver.getGloballyFocusedTaskId()), Integer.valueOf(this.mFocusTransitionObserver.getGloballyFocusedDisplayId()));
            return;
        }
        logD("moveTaskToFront display=%d globallyFocusedTaskId=%d globallyFocusedDisplayId=%d", Integer.valueOf(runningTaskInfo.displayId), Integer.valueOf(this.mFocusTransitionObserver.getGloballyFocusedTaskId()), Integer.valueOf(this.mFocusTransitionObserver.getGloballyFocusedDisplayId()));
        this.mDesktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_HEADER_TAP_TO_REFOCUS);
        DesktopTasksController desktopTasksController = this.mDesktopTasksController;
        desktopTasksController.getClass();
        desktopTasksController.moveTaskToFront(runningTaskInfo, null, DesktopModeEventLogger$Companion$UnminimizeReason.UNKNOWN);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String resourceName = getResourceName(view);
        logD("onClick(%s)", resourceName);
        int i = 0;
        if (this.mIsDragging) {
            logD("onClick(%s) while dragging in progress, ignoring", resourceName);
            this.mIsDragging = false;
            return;
        }
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorationFinder.apply(Integer.valueOf(this.mTaskId));
        if (windowDecorationWrapper == null) {
            logD("onClick(%s) but decoration is null, ignoring", resourceName);
            return;
        }
        int id = view.getId();
        if (id == R.id.close_window) {
            WindowDecorationActions windowDecorationActions = this.mWindowDecorationActions;
            ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions).mViewModel.onCloseTask(this.mTaskId);
            return;
        }
        if (id == R.id.back_button) {
            TaskOperations taskOperations = this.mTaskOperations;
            int i2 = windowDecorationWrapper.getTaskInfo().displayId;
            taskOperations.sendBackEvent(0, i2);
            taskOperations.sendBackEvent(1, i2);
            return;
        }
        if (id == R.id.caption_handle || id == R.id.open_menu_button) {
            if (id == R.id.caption_handle && !windowDecorationWrapper.getTaskInfo().isFreeform()) {
                this.mDesktopModeUiEventLogger.log(windowDecorationWrapper.getTaskInfo(), DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_APP_HANDLE_TAP);
            }
            if (windowDecorationWrapper.getHandleMenuController() == null || windowDecorationWrapper.getHandleMenuController().isHandleMenuActive()) {
                return;
            }
            moveTaskToFront(windowDecorationWrapper.getTaskInfo());
            WindowDecorationActions windowDecorationActions2 = this.mWindowDecorationActions;
            int i3 = this.mTaskId;
            DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) windowDecorationActions2).mViewModel;
            WindowDecorationWrapper windowDecorationWrapper2 = (WindowDecorationWrapper) desktopModeWindowDecorViewModel.mWindowDecorByTaskId.get(i3);
            ShellExecutor shellExecutor = desktopModeWindowDecorViewModel.mBgExecutor;
            DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda9 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda9 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda9(i);
            desktopModeWindowDecorViewModel$$ExternalSyntheticLambda9.f$0 = desktopModeWindowDecorViewModel;
            desktopModeWindowDecorViewModel$$ExternalSyntheticLambda9.f$1 = windowDecorationWrapper2;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda9);
            return;
        }
        if (id != R.id.maximize_window) {
            if (id == R.id.minimize_window) {
                if (DesktopExperienceFlags.ENABLE_DESKTOP_APP_HEADER_STATE_CHANGE_ANNOUNCEMENTS.isTrue()) {
                    WindowDecorationWrapper windowDecorationWrapper3 = (WindowDecorationWrapper) this.mWindowDecorationFinder.apply(Integer.valueOf(this.mDesktopTasksController.getNextFocusedTask(windowDecorationWrapper.getTaskInfo())));
                    if (windowDecorationWrapper3 != null) {
                        windowDecorationWrapper3.a11yAnnounceNewFocusedWindow();
                    }
                }
                this.mDesktopTasksController.minimizeTask(windowDecorationWrapper.getTaskInfo(), DesktopModeEventLogger$Companion$MinimizeReason.MINIMIZE_BUTTON);
                return;
            }
            return;
        }
        DesktopRepository profile = this.mDesktopUserRepositories.getProfile(windowDecorationWrapper.getTaskInfo().userId);
        if (DesktopModeFlags.ENABLE_FULLY_IMMERSIVE_IN_DESKTOP.isTrue() && profile.isTaskInFullImmersiveState(windowDecorationWrapper.getTaskInfo().taskId)) {
            ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) this.mWindowDecorationActions).onImmersiveOrRestore(windowDecorationWrapper.getTaskInfo());
        } else {
            ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) this.mWindowDecorationActions).onMaximizeOrRestore(windowDecorationWrapper.getTaskInfo().taskId, ToggleTaskSizeInteraction.AmbiguousSource.HEADER_BUTTON, getInputMethod(this.mMotionEvent));
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.mIsDragging) {
            return false;
        }
        if ((actionMasked != 1 && actionMasked != 3) || this.mDesktopUserRepositories.getCurrent().isTaskInFullImmersiveState(this.mTaskId)) {
            return false;
        }
        ((DesktopModeWindowDecorViewModel.DefaultWindowDecorationActions) this.mWindowDecorationActions).onMaximizeOrRestore(this.mTaskId, ToggleTaskSizeInteraction.AmbiguousSource.DOUBLE_TAP, getInputMethod(this.mMotionEvent));
        return true;
    }

    @Override // android.view.View.OnGenericMotionListener
    public final boolean onGenericMotion(View view, MotionEvent motionEvent) {
        this.mMotionEvent = motionEvent;
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorationFinder.apply(Integer.valueOf(this.mTaskId));
        if (windowDecorationWrapper != null) {
            int id = view.getId();
            if (motionEvent.getAction() == 9 && id == R.id.maximize_window) {
                if (windowDecorationWrapper.getMaximizeMenuController() != null) {
                    windowDecorationWrapper.getMaximizeMenuController().setAppHeaderMaximizeButtonHovered(true);
                    if (!windowDecorationWrapper.getMaximizeMenuController().isMaximizeMenuActive()) {
                        windowDecorationWrapper.getMaximizeMenuController().onMaximizeButtonHoverEnter();
                        return true;
                    }
                    return true;
                }
            } else if (motionEvent.getAction() == 10 && id == R.id.maximize_window && windowDecorationWrapper.getMaximizeMenuController() != null) {
                windowDecorationWrapper.getMaximizeMenuController().setAppHeaderMaximizeButtonHovered(false);
                windowDecorationWrapper.getMaximizeMenuController().onMaximizeHoverStateChanged();
                if (!windowDecorationWrapper.getMaximizeMenuController().isMaximizeMenuActive()) {
                    windowDecorationWrapper.getMaximizeMenuController().onMaximizeButtonHoverExit();
                }
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        String resourceName = getResourceName(view);
        logD("onLongClick(%s)", resourceName);
        if (view.getId() != R.id.maximize_window) {
            logD("onLongClick(%s) but view is unsupported, ignoring", resourceName);
            return false;
        }
        if (this.mLongClickDisabled) {
            logD("onLongClick(%s) but long click is disabled, ignoring", resourceName);
            return false;
        }
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorationFinder.apply(Integer.valueOf(this.mTaskId));
        if (windowDecorationWrapper == null) {
            logD("onLongClick(%s) but decoration is null, ignoring", resourceName);
            return false;
        }
        moveTaskToFront(windowDecorationWrapper.getTaskInfo());
        if (windowDecorationWrapper.getMaximizeMenuController() == null || windowDecorationWrapper.getMaximizeMenuController().isMaximizeMenuActive()) {
            return true;
        }
        logD("onLongClick(%s) creating maximize menu", resourceName);
        windowDecorationWrapper.getMaximizeMenuController().createMaximizeMenu();
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        this.mMotionEvent = motionEvent;
        String resourceName = getResourceName(view);
        debugLogD("onTouch(%s) action=%s", resourceName, MotionEvent.actionToString(motionEvent.getAction()));
        int id = view.getId();
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorationFinder.apply(Integer.valueOf(this.mTaskId));
        if (windowDecorationWrapper == null) {
            debugLogD("onTouch(%s) but decoration is null, ignoring", resourceName);
            return false;
        }
        ActivityManager.RunningTaskInfo taskInfo = windowDecorationWrapper.getTaskInfo();
        boolean z = (motionEvent.getSource() & 4098) == 4098;
        this.mLongClickDisabled = (z || motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) ? false : true;
        debugLogD("onTouch(%s) isTouchscreen=%b longClickDisabled=%b", resourceName, Boolean.valueOf(z), Boolean.valueOf(this.mLongClickDisabled));
        if (id != R.id.caption_handle && id != R.id.desktop_mode_caption && id != R.id.open_menu_button && id != R.id.close_window && id != R.id.maximize_window && id != R.id.minimize_window) {
            debugLogD("onTouch(%s) unsupported view, ignoring", resourceName);
            return false;
        }
        if (motionEvent.isSynthesizedTouchpadGesture()) {
            debugLogD("onTouch(%s) but is touchpad gesture, ignoring", resourceName);
            return false;
        }
        boolean zIsFreeform = taskInfo.isFreeform();
        int actionMasked = motionEvent.getActionMasked();
        boolean z2 = actionMasked == 0;
        boolean z3 = actionMasked == 3 || actionMasked == 1;
        if (z2) {
            moveTaskToFront(taskInfo);
            boolean zCheckTouchEventInCustomizableRegion = windowDecorationWrapper.checkTouchEventInCustomizableRegion(motionEvent);
            boolean zContains = ((Region) this.mGestureExclusionTracker.exclusionRegions.get(Integer.valueOf(motionEvent.getDisplayId()))).contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            boolean zIsTransparentCaptionBarAppearance = TaskInfoKt.isTransparentCaptionBarAppearance(taskInfo);
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            this.mIsResizeGesture = windowDecorationWrapper.shouldResizeListenerHandleEvent(motionEvent, new Point(iArr[0], iArr[1]));
            this.mIsCustomHeaderGesture = zCheckTouchEventInCustomizableRegion && zContains && zIsTransparentCaptionBarAppearance;
        }
        boolean z4 = this.mIsCustomHeaderGesture;
        if (z4 || this.mIsResizeGesture) {
            debugLogD("onTouch(%s) but mIsCustomHeaderGesture=%b mIsResizeGesture=%b, ignoring", resourceName, Boolean.valueOf(z4), Boolean.valueOf(this.mIsResizeGesture));
            return false;
        }
        ViewRootImpl viewRootImpl = view.getViewRootImpl();
        InputManager inputManager = this.mInputManager;
        if (inputManager != null && viewRootImpl != null) {
            inputManager.pilferPointers(viewRootImpl.getInputToken());
        }
        if (z3) {
            this.mIsCustomHeaderGesture = false;
            this.mIsResizeGesture = false;
        }
        return !zIsFreeform ? this.mHandleDragDetector.onMotionEvent(view, motionEvent) : this.mHeaderDragDetector.onMotionEvent(view, motionEvent);
    }

    public final void setIsDragging(WindowDecorationWrapper windowDecorationWrapper, boolean z) {
        this.mIsDragging = z;
        if (windowDecorationWrapper.defaultWindowDecor != null) {
            windowDecorationWrapper.requireDefaultWindowDecor().isDragging = z;
        } else {
            if (windowDecorationWrapper.desktopWindowDecor == null) {
                throw new IllegalStateException("Expected Non-null default or desktop window decoration");
            }
            windowDecorationWrapper.requireDesktopWindowDecor().mIsDragging = z;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void updateDragStatus(com.android.wm.shell.windowdecor.WindowDecorationWrapper r4, android.view.MotionEvent r5) {
        /*
            r3 = this;
            int r0 = r5.getActionMasked()
            if (r0 == 0) goto L18
            r1 = 1
            if (r0 == r1) goto L18
            r2 = 2
            if (r0 == r2) goto L10
            r1 = 3
            if (r0 == r1) goto L18
            goto L1e
        L10:
            boolean r0 = r3.mDragInterrupted
            if (r0 != 0) goto L1e
            r3.setIsDragging(r4, r1)
            goto L1e
        L18:
            r0 = 0
            r3.mDragInterrupted = r0
            r3.setIsDragging(r4, r0)
        L1e:
            int r4 = r5.getAction()
            java.lang.String r4 = android.view.MotionEvent.actionToString(r4)
            boolean r5 = r3.mIsDragging
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            boolean r0 = r3.mDragInterrupted
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5, r0}
            java.lang.String r5 = "updateDragStatus action=%s updated mIsDragging=%b mDragInterrupted=%b"
            r3.debugLogD(r5, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DesktopModeTouchEventListener.updateDragStatus(com.android.wm.shell.windowdecor.WindowDecorationWrapper, android.view.MotionEvent):void");
    }
}
