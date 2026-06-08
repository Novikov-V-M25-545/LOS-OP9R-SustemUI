package com.android.wm.shell.windowdecor;

import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.ActivityTaskManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Region;
import android.hardware.display.DisplayTopology;
import android.hardware.input.InputManager;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.UserHandle;
import android.util.SparseArray;
import android.view.Choreographer;
import android.view.Display;
import android.view.ISystemGestureExclusionListener;
import android.view.IWindowManager;
import android.view.InputChannel;
import android.view.InputEvent;
import android.view.InputEventReceiver;
import android.view.InputMonitor;
import android.view.InsetsState;
import android.view.MotionEvent;
import android.view.SurfaceControl;
import android.view.WindowInsets;
import android.widget.ImageButton;
import android.widget.Toast;
import android.window.DesktopExperienceFlags;
import android.window.DesktopModeFlags;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.policy.DesktopModeCompatPolicy;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.internal.util.LatencyTracker;
import com.android.systemui.clipboardoverlay.ClipboardOverlayController$$ExternalSyntheticLambda6;
import com.android.wm.shell.R;
import com.android.wm.shell.RootTaskDisplayAreaOrganizer;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.apptoweb.AppToWebGenericLinksParser;
import com.android.wm.shell.apptoweb.AppToWebRepository;
import com.android.wm.shell.apptoweb.AppToWebRepositoryImpl;
import com.android.wm.shell.apptoweb.AssistContentRequester;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.LockTaskChangeListener;
import com.android.wm.shell.common.MultiDisplayDragMoveIndicatorController;
import com.android.wm.shell.common.MultiInstanceHelper;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.android.wm.shell.common.UserProfileContexts;
import com.android.wm.shell.compatui.api.CompatUIHandler;
import com.android.wm.shell.desktopmode.DesktopImeHandler;
import com.android.wm.shell.desktopmode.DesktopImmersiveController;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$ExitReason;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$InputMethod;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$ResizeTrigger;
import com.android.wm.shell.desktopmode.DesktopModeEventLogger$Companion$UnminimizeReason;
import com.android.wm.shell.desktopmode.DesktopModeUiEventLogger;
import com.android.wm.shell.desktopmode.DesktopModeUtils;
import com.android.wm.shell.desktopmode.DesktopTasksController;
import com.android.wm.shell.desktopmode.DesktopTasksController$$ExternalSyntheticLambda2;
import com.android.wm.shell.desktopmode.DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1;
import com.android.wm.shell.desktopmode.DesktopTasksController$setSnapEventHandler$1;
import com.android.wm.shell.desktopmode.DesktopUserRepositories;
import com.android.wm.shell.desktopmode.DragToDesktopTransitionHandler;
import com.android.wm.shell.desktopmode.EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0;
import com.android.wm.shell.desktopmode.ShellDesktopState;
import com.android.wm.shell.desktopmode.ShellDesktopStateImpl;
import com.android.wm.shell.desktopmode.WindowDecorCaptionRepository;
import com.android.wm.shell.desktopmode.common.ToggleTaskSizeInteraction;
import com.android.wm.shell.desktopmode.data.DesktopRepository;
import com.android.wm.shell.desktopmode.data.DesktopRepository$removeExclusionRegion$1;
import com.android.wm.shell.desktopmode.education.AppHandleEducationController;
import com.android.wm.shell.desktopmode.multidesks.DesksOrganizer;
import com.android.wm.shell.freeform.FreeformTaskTransitionStarter;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.recents.RecentsTransitionHandler;
import com.android.wm.shell.recents.RecentsTransitionStateListener;
import com.android.wm.shell.shared.FocusTransitionListener;
import com.android.wm.shell.shared.desktopmode.DesktopConfig;
import com.android.wm.shell.shared.desktopmode.DesktopModeTransitionSource;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.transition.FocusTransitionObserver;
import com.android.wm.shell.transition.Transitions;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda2;
import com.android.wm.shell.windowdecor.DesktopModeWindowDecoration;
import com.android.wm.shell.windowdecor.DragPositioningCallbackUtility;
import com.android.wm.shell.windowdecor.WindowDecorationWrapper;
import com.android.wm.shell.windowdecor.caption.AppHandleController;
import com.android.wm.shell.windowdecor.caption.AppHeaderController;
import com.android.wm.shell.windowdecor.caption.CaptionController;
import com.android.wm.shell.windowdecor.common.AppHandleAndHeaderVisibilityHelper;
import com.android.wm.shell.windowdecor.common.WindowDecorTaskResourceLoader;
import com.android.wm.shell.windowdecor.common.WindowDecorationGestureExclusionTracker;
import com.android.wm.shell.windowdecor.common.WindowDecorationGestureExclusionTracker$exclusionRegions$1;
import com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHostSupplier;
import com.android.wm.shell.windowdecor.extension.InsetsStateKt;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingDecorViewModel;
import com.android.wm.shell.windowdecor.tiling.DesktopTilingWindowDecoration;
import com.android.wm.shell.windowdecor.tiling.SnapEventHandler;
import com.android.wm.shell.windowdecor.viewholder.AppHandleViewHolder;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder;
import com.android.wm.shell.windowdecor.viewholder.AppHeaderViewHolder$runOnAppChipGlobalLayout$1;
import java.lang.invoke.VarHandle;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.android.HandlerContext;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class DesktopModeWindowDecorViewModel implements WindowDecorViewModel, FocusTransitionListener, SnapEventHandler, AppToWebRepository {
    public final Optional mActivityOrientationChangeHandler;
    public final ActivityTaskManager mActivityTaskManager;
    public final AppHandleAndHeaderVisibilityHelper mAppHandleAndHeaderVisibilityHelper;
    public final DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda0 mAppHandleMotionEventHandler;
    public final AppHandleViewHolder.Factory mAppHandleViewHolderFactory;
    public final AppHeaderViewHolder.Factory mAppHeaderViewHolderFactory;
    public final AppToWebRepository mAppToWebRepository;
    public final AssistContentRequester mAssistContentRequester;
    public final ShellExecutor mBgExecutor;
    public DesktopImeHandler mCaptionTouchStatusListener;
    public final Context mContext;
    public final DesksOrganizer mDesksOrganizer;
    public final DesktopConfig mDesktopConfig;
    public final DesktopImmersiveController mDesktopImmersiveController;
    public final DesktopModeCompatPolicy mDesktopModeCompatPolicy;
    public final DesktopModeEventLogger mDesktopModeEventLogger;
    public final DesktopModeKeyguardChangeListener mDesktopModeKeyguardChangeListener;
    public final DesktopModeUiEventLogger mDesktopModeUiEventLogger;
    public final DesktopTasksController mDesktopTasksController;
    public final DesktopTilingDecorViewModel mDesktopTilingDecorViewModel;
    public final DesktopUserRepositories mDesktopUserRepositories;
    public final DisplayController mDisplayController;
    public final DisplayInsetsController mDisplayInsetsController;
    public final DesktopModeDragEventListener mDragEventListener;
    public final Rect mDragToDesktopAnimationStartBounds;
    public final SparseArray mEventReceiversByDisplay;
    public final ExclusionRegionListenerImpl mExclusionRegionListener;
    public final FocusTransitionObserver mFocusTransitionObserver;
    public final AppToWebGenericLinksParser mGenericLinksParser;
    public final WindowDecorationGestureExclusionTracker mGestureExclusionTracker;
    public boolean mInImmersiveMode;
    public final InputManager mInputManager;
    public final InputMonitorFactory mInputMonitorFactory;
    public final InteractionJankMonitor mInteractionJankMonitor;
    public final LatencyTracker mLatencyTracker;
    public final LockTaskChangeListener mLockTaskChangeListener;
    public final Choreographer mMainChoreographer;
    public final MainCoroutineDispatcher mMainDispatcher;
    public final ShellExecutor mMainExecutor;
    public final Handler mMainHandler;
    public final CoroutineScope mMainScope;
    public MoveToDesktopAnimator mMoveToDesktopAnimator;
    public final MultiDisplayDragMoveIndicatorController mMultiDisplayDragMoveIndicatorController;
    public final MultiInstanceHelper mMultiInstanceHelper;
    public final DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda1 mOnDisplayChangingListener;
    public final RecentsTransitionHandler mRecentsTransitionHandler;
    public final RootTaskDisplayAreaOrganizer mRootTaskDisplayAreaOrganizer;
    public final ShellCommandHandler mShellCommandHandler;
    public final ShellController mShellController;
    public final ShellDesktopState mShellDesktopState;
    public SplitScreenController mSplitScreenController;
    public final SyncTransactionQueue mSyncQueue;
    public TaskOperations mTaskOperations;
    public final ShellTaskOrganizer mTaskOrganizer;
    public final TaskPositionerFactory mTaskPositionerFactory;
    public final WindowDecorTaskResourceLoader mTaskResourceLoader;
    public final Supplier mTransactionFactory;
    public boolean mTransitionDragActive;
    public final Transitions mTransitions;
    public final UserProfileContexts mUserProfileContexts;
    public final SparseArray mWindowDecorByTaskId;
    public final WindowDecorCaptionRepository mWindowDecorCaptionRepository;
    public final WindowDecorViewHostSupplier mWindowDecorViewHostSupplier;
    public final WindowDecorationWrapper.Factory mWindowDecoratioWrapperFactory;
    public final WindowDecorationActions mWindowDecorationActions;
    public final AnonymousClass1 mWindowDecorationFinder;

    /* JADX INFO: renamed from: com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function {
        public /* synthetic */ DesktopModeWindowDecorViewModel this$0;

        @Override // java.util.function.Function
        public final Object apply(Object obj) {
            return (WindowDecorationWrapper) this.this$0.mWindowDecorByTaskId.get(((Integer) obj).intValue());
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class DefaultWindowDecorationActions implements WindowDecorationActions {
        public CompatUIHandler mCompatUI;
        public Context mContext;
        public DesktopModeUiEventLogger mDesktopModeUiEventLogger;
        public DesktopTasksController mDesktopTasksController;
        public DesktopModeWindowDecorViewModel mViewModel;

        public final void onImmersiveOrRestore(ActivityManager.RunningTaskInfo runningTaskInfo) {
            DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.mViewModel;
            DesktopImmersiveController desktopImmersiveController = desktopModeWindowDecorViewModel.mDesktopImmersiveController;
            DesktopModeUiEventLogger desktopModeUiEventLogger = desktopModeWindowDecorViewModel.mDesktopModeUiEventLogger;
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) desktopModeWindowDecorViewModel.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
            if (windowDecorationWrapper == null) {
                return;
            }
            if (desktopModeWindowDecorViewModel.mDesktopUserRepositories.getProfile(runningTaskInfo.userId).isTaskInFullImmersiveState(runningTaskInfo.taskId)) {
                desktopModeUiEventLogger.log(windowDecorationWrapper.getTaskInfo(), DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_RESTORE);
                desktopImmersiveController.moveTaskToNonImmersive(windowDecorationWrapper.getTaskInfo(), DesktopImmersiveController.ExitReason.USER_INTERACTION);
                return;
            }
            desktopModeUiEventLogger.log(windowDecorationWrapper.getTaskInfo(), DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_IMMERSIVE);
            desktopModeWindowDecorViewModel.removeTaskIfTiled(windowDecorationWrapper.getTaskInfo().displayId, windowDecorationWrapper.getTaskInfo().taskId);
            ActivityManager.RunningTaskInfo taskInfo = windowDecorationWrapper.getTaskInfo();
            desktopImmersiveController.getClass();
            if (!taskInfo.isFreeform()) {
                throw new IllegalStateException("Task must already be in freeform");
            }
            if (!desktopImmersiveController.pendingImmersiveTransitions.isEmpty()) {
                DesktopImmersiveController.logV$3("Cannot start entry because transition(s) already in progress: %s", desktopImmersiveController.pendingImmersiveTransitions);
                return;
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            windowContainerTransaction.setBounds(taskInfo.token, new Rect());
            DesktopImmersiveController.logV$3(ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(taskInfo.taskId, "Moving task ", " into immersive mode"), new Object[0]);
            IBinder iBinderStartTransition = desktopImmersiveController.transitions.startTransition(6, windowContainerTransaction, desktopImmersiveController);
            int i = taskInfo.taskId;
            int i2 = taskInfo.displayId;
            DesktopImmersiveController.Direction direction = DesktopImmersiveController.Direction.ENTER;
            iBinderStartTransition.getClass();
            desktopImmersiveController.addPendingImmersiveTransition(i, i2, direction, iBinderStartTransition, true);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public final void onLeftSnap(int i, DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod) {
            this.mViewModel.onSnapResize(i, true, desktopModeEventLogger$Companion$InputMethod, true);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public final void onMaximizeOrRestore(int i, ToggleTaskSizeInteraction.AmbiguousSource ambiguousSource, DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod) {
            ToggleTaskSizeInteraction.Source source;
            DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.mViewModel;
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) desktopModeWindowDecorViewModel.mWindowDecorByTaskId.get(i);
            if (windowDecorationWrapper == null) {
                return;
            }
            ActivityManager.RunningTaskInfo taskInfo = windowDecorationWrapper.getTaskInfo();
            DisplayLayout displayLayout = desktopModeWindowDecorViewModel.mDisplayController.getDisplayLayout(taskInfo.displayId);
            ToggleTaskSizeInteraction toggleTaskSizeInteraction = null;
            if (displayLayout != null) {
                boolean zIsTaskMaximized = DesktopModeUtils.isTaskMaximized(taskInfo, displayLayout);
                ToggleTaskSizeInteraction.Direction direction = zIsTaskMaximized ? ToggleTaskSizeInteraction.Direction.RESTORE : ToggleTaskSizeInteraction.Direction.MAXIMIZE;
                int iOrdinal = ambiguousSource.ordinal();
                if (iOrdinal == 0) {
                    source = zIsTaskMaximized ? ToggleTaskSizeInteraction.Source.HEADER_BUTTON_TO_RESTORE : ToggleTaskSizeInteraction.Source.HEADER_BUTTON_TO_MAXIMIZE;
                } else if (iOrdinal == 1) {
                    source = zIsTaskMaximized ? ToggleTaskSizeInteraction.Source.MAXIMIZE_MENU_TO_RESTORE : ToggleTaskSizeInteraction.Source.MAXIMIZE_MENU_TO_MAXIMIZE;
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    source = zIsTaskMaximized ? ToggleTaskSizeInteraction.Source.DOUBLE_TAP_TO_RESTORE : ToggleTaskSizeInteraction.Source.DOUBLE_TAP_TO_MAXIMIZE;
                }
                toggleTaskSizeInteraction = new ToggleTaskSizeInteraction(direction, source, desktopModeEventLogger$Companion$InputMethod, null);
            }
            if (toggleTaskSizeInteraction == null) {
                return;
            }
            Integer num = toggleTaskSizeInteraction.cujTracing;
            if (num != null) {
                desktopModeWindowDecorViewModel.mInteractionJankMonitor.begin(windowDecorationWrapper.getTaskSurface(), desktopModeWindowDecorViewModel.mContext, desktopModeWindowDecorViewModel.mMainHandler, num.intValue(), toggleTaskSizeInteraction.jankTag);
            }
            desktopModeWindowDecorViewModel.mDesktopTasksController.toggleDesktopTaskSize(windowDecorationWrapper.getTaskInfo(), toggleTaskSizeInteraction);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public final void onOpenInBrowser(Intent intent, int i) {
            UserHandle user;
            DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.mViewModel;
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) desktopModeWindowDecorViewModel.mWindowDecorByTaskId.get(i);
            if (windowDecorationWrapper == null) {
                return;
            }
            if (windowDecorationWrapper.defaultWindowDecor != null) {
                user = windowDecorationWrapper.requireDefaultWindowDecor().userContext.getUser();
            } else if (windowDecorationWrapper.desktopWindowDecor != null) {
                user = windowDecorationWrapper.requireDesktopWindowDecor().mUserContext.getUser();
            } else {
                if (windowDecorationWrapper.captionWindowDecoration == null) {
                    throw new IllegalStateException("Expected Non-null default or desktop window decoration");
                }
                user = windowDecorationWrapper.requireCaptionWindowDecor().mUserContext.getUser();
            }
            desktopModeWindowDecorViewModel.mContext.startActivityAsUser(intent, ActivityOptions.makeBasic().setLaunchDisplayId(windowDecorationWrapper.getTaskInfo().displayId).toBundle(), user);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public final void onOpenInstance(ActivityManager.RunningTaskInfo runningTaskInfo, int i) {
            DesktopTasksController desktopTasksController = this.mDesktopTasksController;
            desktopTasksController.getClass();
            Integer orCreateDefaultDeskId = desktopTasksController.getOrCreateDefaultDeskId(runningTaskInfo.displayId, runningTaskInfo.userId);
            if (orCreateDefaultDeskId != null) {
                int iIntValue = orCreateDefaultDeskId.intValue();
                if (runningTaskInfo.isFreeform()) {
                    ActivityManager.RunningTaskInfo runningTaskInfo2 = desktopTasksController.shellTaskOrganizer.getRunningTaskInfo(i);
                    if (runningTaskInfo2 == null || !runningTaskInfo2.isFreeform()) {
                        DesktopTasksController.moveTaskToDesk$default(desktopTasksController, i, iIntValue, runningTaskInfo.userId, new WindowContainerTransaction(), DesktopModeTransitionSource.APP_HANDLE_MENU_BUTTON, 96);
                    } else {
                        DesktopTasksController.moveTaskToFront$default(desktopTasksController, i, runningTaskInfo.userId, null, DesktopModeEventLogger$Companion$UnminimizeReason.APP_HANDLE_MENU_BUTTON, 4);
                    }
                } else {
                    ActivityOptions activityOptionsCreateNewWindowOptions = desktopTasksController.createNewWindowOptions(runningTaskInfo, iIntValue);
                    SplitScreenController splitScreenController = desktopTasksController.splitScreenController;
                    if (splitScreenController == null) {
                        splitScreenController = null;
                    }
                    int iDetermineNewInstancePosition = splitScreenController.determineNewInstancePosition(runningTaskInfo);
                    SplitScreenController splitScreenController2 = desktopTasksController.splitScreenController;
                    (splitScreenController2 == null ? null : splitScreenController2).startTask(i, iDetermineNewInstancePosition, activityOptionsCreateNewWindowOptions.toBundle(), null, -1);
                }
            }
            this.mDesktopModeUiEventLogger.log(runningTaskInfo, DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MULTI_INSTANCE_MANAGE_WINDOWS_ICON_CLICK);
        }

        @Override // com.android.wm.shell.windowdecor.WindowDecorationActions
        public final void onRightSnap(int i, DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod) {
            this.mViewModel.onSnapResize(i, false, desktopModeEventLogger$Companion$InputMethod, true);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DesktopModeKeyguardChangeListener implements KeyguardChangeListener {
        public /* synthetic */ DesktopModeWindowDecorViewModel this$0;

        @Override // com.android.wm.shell.sysui.KeyguardChangeListener
        public final void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
            DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.this$0;
            DesktopModeWindowDecorViewModel$DesktopModeKeyguardChangeListener$$ExternalSyntheticLambda0 desktopModeWindowDecorViewModel$DesktopModeKeyguardChangeListener$$ExternalSyntheticLambda0 = new DesktopModeWindowDecorViewModel$DesktopModeKeyguardChangeListener$$ExternalSyntheticLambda0();
            desktopModeWindowDecorViewModel$DesktopModeKeyguardChangeListener$$ExternalSyntheticLambda0.f$0 = z;
            desktopModeWindowDecorViewModel$DesktopModeKeyguardChangeListener$$ExternalSyntheticLambda0.f$1 = z2;
            VarHandle.storeStoreFence();
            desktopModeWindowDecorViewModel.forAllWindowDecorations(desktopModeWindowDecorViewModel$DesktopModeKeyguardChangeListener$$ExternalSyntheticLambda0, true);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class DesktopModeOnInsetsChangedListener implements DisplayInsetsController.OnInsetsChangedListener {
        public /* synthetic */ DesktopModeWindowDecorViewModel this$0;

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public final void insetsChanged(int i, InsetsState insetsState) {
            DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.this$0;
            for (int size = desktopModeWindowDecorViewModel.mWindowDecorByTaskId.size() - 1; size >= 0; size--) {
                WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) desktopModeWindowDecorViewModel.mWindowDecorByTaskId.valueAt(size);
                if (windowDecorationWrapper != null) {
                    if (windowDecorationWrapper.getTaskInfo().displayId == i && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_IMMERSIVE_HANDLE_HIDING.isTrue()) {
                        if (windowDecorationWrapper.defaultWindowDecor != null) {
                            DefaultWindowDecoration defaultWindowDecorationRequireDefaultWindowDecor = windowDecorationWrapper.requireDefaultWindowDecor();
                            boolean z = defaultWindowDecorationRequireDefaultWindowDecor.isStatusBarVisible;
                            boolean zIsVisible = InsetsStateKt.isVisible(WindowInsets.Type.statusBars(), insetsState);
                            defaultWindowDecorationRequireDefaultWindowDecor.isStatusBarVisible = zIsVisible;
                            if (z != zIsVisible) {
                                defaultWindowDecorationRequireDefaultWindowDecor.relayout(defaultWindowDecorationRequireDefaultWindowDecor.taskInfo, defaultWindowDecorationRequireDefaultWindowDecor.hasGlobalFocus, defaultWindowDecorationRequireDefaultWindowDecor.exclusionRegion);
                            }
                        } else {
                            if (windowDecorationWrapper.desktopWindowDecor == null) {
                                throw new IllegalStateException("Expected Non-null default or desktop window decoration");
                            }
                            DesktopModeWindowDecoration desktopModeWindowDecorationRequireDesktopWindowDecor = windowDecorationWrapper.requireDesktopWindowDecor();
                            boolean z2 = desktopModeWindowDecorationRequireDesktopWindowDecor.mIsStatusBarVisible;
                            boolean zIsVisible2 = InsetsStateKt.isVisible(WindowInsets.Type.statusBars(), insetsState);
                            desktopModeWindowDecorationRequireDesktopWindowDecor.mIsStatusBarVisible = zIsVisible2;
                            if (z2 != zIsVisible2) {
                                desktopModeWindowDecorationRequireDesktopWindowDecor.relayout(desktopModeWindowDecorationRequireDesktopWindowDecor.mTaskInfo, desktopModeWindowDecorationRequireDesktopWindowDecor.mHasGlobalFocus, desktopModeWindowDecorationRequireDesktopWindowDecor.mExclusionRegion);
                            }
                        }
                    }
                    if (!DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) {
                        desktopModeWindowDecorViewModel.mInImmersiveMode = !InsetsStateKt.isVisible(WindowInsets.Type.statusBars(), insetsState);
                    }
                }
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DesktopModeRecentsTransitionStateListener implements RecentsTransitionStateListener {
        public Set mAnimatingTaskIds;
        public /* synthetic */ DesktopModeWindowDecorViewModel this$0;

        @Override // com.android.wm.shell.recents.RecentsTransitionStateListener
        public final void onTransitionStateChanged(int i) {
            DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.this$0;
            if (i == 1) {
                Iterator it = ((HashSet) this.mAnimatingTaskIds).iterator();
                while (it.hasNext()) {
                    setIsRecentsTransitionRunningForTask(((Integer) it.next()).intValue(), false);
                }
                this.mAnimatingTaskIds.clear();
                return;
            }
            if (i != 2) {
                return;
            }
            for (int i2 = 0; i2 < desktopModeWindowDecorViewModel.mWindowDecorByTaskId.size(); i2++) {
                int iKeyAt = desktopModeWindowDecorViewModel.mWindowDecorByTaskId.keyAt(i2);
                this.mAnimatingTaskIds.add(Integer.valueOf(iKeyAt));
                setIsRecentsTransitionRunningForTask(iKeyAt, true);
            }
        }

        public final void setIsRecentsTransitionRunningForTask(int i, boolean z) {
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.this$0.mWindowDecorByTaskId.get(i);
            if (windowDecorationWrapper == null) {
                return;
            }
            if (windowDecorationWrapper.defaultWindowDecor != null) {
                DefaultWindowDecoration defaultWindowDecorationRequireDefaultWindowDecor = windowDecorationWrapper.requireDefaultWindowDecor();
                defaultWindowDecorationRequireDefaultWindowDecor.isRecentsTransitionRunning = z;
                CaptionController captionController = defaultWindowDecorationRequireDefaultWindowDecor.captionController;
                if (captionController != null) {
                    captionController.isRecentsTransitionRunning = z;
                    return;
                }
                return;
            }
            if (windowDecorationWrapper.desktopWindowDecor == null) {
                throw new IllegalStateException("Expected Non-null default or desktop window decoration");
            }
            DesktopModeWindowDecoration desktopModeWindowDecorationRequireDesktopWindowDecor = windowDecorationWrapper.requireDesktopWindowDecor();
            desktopModeWindowDecorationRequireDesktopWindowDecor.mIsRecentsTransitionRunning = z;
            if ((desktopModeWindowDecorationRequireDesktopWindowDecor.mWindowDecorViewHolder instanceof AppHandleViewHolder) && DesktopModeFlags.ENABLE_INPUT_LAYER_TRANSITION_FIX.isTrue()) {
                desktopModeWindowDecorationRequireDesktopWindowDecor.updateAppHandleViewHolder();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class EventReceiver extends InputEventReceiver {
        public InputMonitor mInputMonitor;
        public int mTasksOnDisplay;

        public EventReceiver(InputMonitor inputMonitor, InputChannel inputChannel, Looper looper) {
            super(inputChannel, looper);
            this.mInputMonitor = inputMonitor;
            this.mTasksOnDisplay = 1;
        }

        public final void dispose() {
            InputMonitor inputMonitor = this.mInputMonitor;
            if (inputMonitor != null) {
                inputMonitor.dispose();
                this.mInputMonitor = null;
            }
            super.dispose();
        }

        public final void onInputEvent(InputEvent inputEvent) {
            WindowDecorationWrapper focusedDecor;
            boolean zCheckTouchEventInCaption = false;
            if (inputEvent instanceof MotionEvent) {
                DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = DesktopModeWindowDecorViewModel.this;
                MotionEvent motionEvent = (MotionEvent) inputEvent;
                IBinder token = getToken();
                ShellDesktopState shellDesktopState = desktopModeWindowDecorViewModel.mShellDesktopState;
                DragToDesktopTransitionHandler.TransitionState transitionState = desktopModeWindowDecorViewModel.mDesktopTasksController.dragToDesktopTransitionHandler.transitionState;
                int draggedTaskId = transitionState != null ? transitionState.getDraggedTaskId() : -1;
                if (draggedTaskId != -1) {
                    focusedDecor = (WindowDecorationWrapper) desktopModeWindowDecorViewModel.mWindowDecorByTaskId.get(draggedTaskId);
                } else {
                    WindowDecorationWrapper focusedDecor2 = desktopModeWindowDecorViewModel.getFocusedDecor();
                    if (focusedDecor2 == null) {
                        focusedDecor = null;
                    } else {
                        SplitScreenController splitScreenController = desktopModeWindowDecorViewModel.mSplitScreenController;
                        boolean z = splitScreenController != null && splitScreenController.isSplitScreenVisible();
                        SplitScreenController splitScreenController2 = desktopModeWindowDecorViewModel.mSplitScreenController;
                        boolean z2 = splitScreenController2 != null && splitScreenController2.isTaskInSplitScreen$1(focusedDecor2.getTaskInfo().taskId);
                        if (z && z2) {
                            ActivityManager.RunningTaskInfo taskInfo = desktopModeWindowDecorViewModel.mSplitScreenController.getTaskInfo(0);
                            ActivityManager.RunningTaskInfo taskInfo2 = desktopModeWindowDecorViewModel.mSplitScreenController.getTaskInfo(1);
                            if (taskInfo != null && taskInfo.getConfiguration().windowConfiguration.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                focusedDecor = (WindowDecorationWrapper) desktopModeWindowDecorViewModel.mWindowDecorByTaskId.get(taskInfo.taskId);
                            } else if (taskInfo2 == null || !taskInfo2.getConfiguration().windowConfiguration.getBounds().contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                                focusedDecor = null;
                            } else {
                                Rect bounds = taskInfo2.getConfiguration().windowConfiguration.getBounds();
                                motionEvent.offsetLocation(-bounds.left, -bounds.top);
                                focusedDecor = (WindowDecorationWrapper) desktopModeWindowDecorViewModel.mWindowDecorByTaskId.get(taskInfo2.taskId);
                            }
                            if (focusedDecor == null) {
                                focusedDecor = desktopModeWindowDecorViewModel.getFocusedDecor();
                            }
                        } else {
                            focusedDecor = desktopModeWindowDecorViewModel.getFocusedDecor();
                        }
                    }
                }
                ShellDesktopStateImpl shellDesktopStateImpl = (ShellDesktopStateImpl) shellDesktopState;
                if (shellDesktopStateImpl.desktopState.canEnterDesktopMode() && !desktopModeWindowDecorViewModel.mInImmersiveMode && (focusedDecor == null || focusedDecor.getTaskInfo().getWindowingMode() != 5 || desktopModeWindowDecorViewModel.mTransitionDragActive)) {
                    desktopModeWindowDecorViewModel.handleCaptionThroughStatusBar(motionEvent, focusedDecor, new ClipboardOverlayController$$ExternalSyntheticLambda6());
                }
                if (focusedDecor != null) {
                    if (focusedDecor.defaultWindowDecor != null) {
                        CaptionController captionController = focusedDecor.requireDefaultWindowDecor().captionController;
                        AppHandleController appHandleController = captionController instanceof AppHandleController ? (AppHandleController) captionController : null;
                        if (appHandleController != null) {
                            PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
                            ActivityManager.RunningTaskInfo runningTaskInfo = appHandleController.taskOrganizer.getRunningTaskInfo(appHandleController.taskInfo.taskId);
                            if (runningTaskInfo != null) {
                                Point point = runningTaskInfo.positionInParent;
                                pointF.offset(-point.x, -point.y);
                            }
                            float f = pointF.x;
                            CaptionController.CaptionRelayoutResult captionRelayoutResult = appHandleController.captionLayoutResult;
                            if (f >= (captionRelayoutResult != null ? captionRelayoutResult : null).captionX) {
                                if (f <= (captionRelayoutResult != null ? captionRelayoutResult : null).captionX + (captionRelayoutResult != null ? captionRelayoutResult : null).captionWidth) {
                                    float f2 = pointF.y;
                                    if (f2 >= 0.0f) {
                                        if (f2 <= (captionRelayoutResult != null ? captionRelayoutResult : null).captionHeight) {
                                            zCheckTouchEventInCaption = true;
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        if (focusedDecor.desktopWindowDecor == null) {
                            throw new IllegalStateException("Expected Non-null default or desktop window decoration");
                        }
                        zCheckTouchEventInCaption = focusedDecor.requireDesktopWindowDecor().checkTouchEventInCaption(motionEvent);
                    }
                    if (!zCheckTouchEventInCaption) {
                        focusedDecor.updateHoverAndPressStatus(motionEvent);
                    }
                }
                if (shellDesktopStateImpl.desktopState.canEnterDesktopMode() && desktopModeWindowDecorViewModel.mTransitionDragActive) {
                    ((InputManager) desktopModeWindowDecorViewModel.mContext.getSystemService(InputManager.class)).pilferPointers(token);
                }
                zCheckTouchEventInCaption = true;
            }
            finishInputEvent(inputEvent, zCheckTouchEventInCaption);
        }

        public final String toString() {
            return FixedIntInsets$$ExternalSyntheticOutline0.m(new StringBuilder("EventReceiver{tasksOnDisplay="), this.mTasksOnDisplay, "}");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ExclusionRegionListenerImpl {
        public /* synthetic */ DesktopModeWindowDecorViewModel this$0;

        public void onAnimationEnd(int i) {
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.this$0.mWindowDecorByTaskId.get(i);
            if (windowDecorationWrapper == null) {
                return;
            }
            windowDecorationWrapper.hideResizeVeil();
            windowDecorationWrapper.setAnimatingTaskResizeOrReposition(false);
            int i2 = 1;
            if (windowDecorationWrapper.defaultWindowDecor == null) {
                if (windowDecorationWrapper.desktopWindowDecor == null) {
                    throw new IllegalStateException("Expected Non-null default or desktop window decoration");
                }
                AppHeaderViewHolder appHeaderViewHolderAsAppHeader = DesktopModeWindowDecoration.asAppHeader(windowDecorationWrapper.requireDesktopWindowDecor().mWindowDecorViewHolder);
                if (appHeaderViewHolderAsAppHeader != null) {
                    ImageButton imageButton = appHeaderViewHolderAsAppHeader.maximizeWindowButton;
                    AppHeaderViewHolder$runOnAppChipGlobalLayout$1 appHeaderViewHolder$runOnAppChipGlobalLayout$1 = new AppHeaderViewHolder$runOnAppChipGlobalLayout$1(i2);
                    appHeaderViewHolder$runOnAppChipGlobalLayout$1.$runnable = appHeaderViewHolderAsAppHeader;
                    VarHandle.storeStoreFence();
                    imageButton.postDelayed(appHeaderViewHolder$runOnAppChipGlobalLayout$1, 250L);
                    return;
                }
                return;
            }
            CaptionController captionController = windowDecorationWrapper.requireDefaultWindowDecor().captionController;
            AppHeaderController appHeaderController = captionController instanceof AppHeaderController ? (AppHeaderController) captionController : null;
            if (appHeaderController != null) {
                AppHeaderViewHolder appHeaderViewHolder = appHeaderController.viewHolder;
                AppHeaderViewHolder appHeaderViewHolder2 = appHeaderViewHolder != null ? appHeaderViewHolder : null;
                ImageButton imageButton2 = appHeaderViewHolder2.maximizeWindowButton;
                AppHeaderViewHolder$runOnAppChipGlobalLayout$1 appHeaderViewHolder$runOnAppChipGlobalLayout$12 = new AppHeaderViewHolder$runOnAppChipGlobalLayout$1(i2);
                appHeaderViewHolder$runOnAppChipGlobalLayout$12.$runnable = appHeaderViewHolder2;
                VarHandle.storeStoreFence();
                imageButton2.postDelayed(appHeaderViewHolder$runOnAppChipGlobalLayout$12, 250L);
            }
        }

        public void onAnimationStart(int i, SurfaceControl.Transaction transaction, Rect rect) {
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.this$0.mWindowDecorByTaskId.get(i);
            if (windowDecorationWrapper == null) {
                transaction.apply();
                return;
            }
            if (windowDecorationWrapper.defaultWindowDecor != null) {
                DefaultWindowDecoration defaultWindowDecorationRequireDefaultWindowDecor = windowDecorationWrapper.requireDefaultWindowDecor();
                defaultWindowDecorationRequireDefaultWindowDecor.getOrCreateResizeVeil().showVeil(transaction, defaultWindowDecorationRequireDefaultWindowDecor.taskSurface, rect, defaultWindowDecorationRequireDefaultWindowDecor.taskInfo, false);
            } else {
                if (windowDecorationWrapper.desktopWindowDecor == null) {
                    throw new IllegalStateException("Expected Non-null default or desktop window decoration");
                }
                DesktopModeWindowDecoration desktopModeWindowDecorationRequireDesktopWindowDecor = windowDecorationWrapper.requireDesktopWindowDecor();
                desktopModeWindowDecorationRequireDesktopWindowDecor.createResizeVeilIfNeeded();
                desktopModeWindowDecorationRequireDesktopWindowDecor.mResizeVeil.showVeil(transaction, desktopModeWindowDecorationRequireDesktopWindowDecor.getLeash(), rect, desktopModeWindowDecorationRequireDesktopWindowDecor.mTaskInfo, false);
            }
            windowDecorationWrapper.setAnimatingTaskResizeOrReposition(true);
        }

        public void onBoundsChange(int i, SurfaceControl.Transaction transaction, Rect rect) {
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.this$0.mWindowDecorByTaskId.get(i);
            if (windowDecorationWrapper == null) {
                return;
            }
            if (windowDecorationWrapper.defaultWindowDecor != null) {
                ResizeVeil resizeVeil = windowDecorationWrapper.requireDefaultWindowDecor().resizeVeil;
                if (resizeVeil != null) {
                    if (resizeVeil.isVisible) {
                        ValueAnimator valueAnimator = resizeVeil.veilAnimator;
                        if (valueAnimator != null && valueAnimator.isStarted()) {
                            valueAnimator.removeAllUpdateListeners();
                            valueAnimator.end();
                        }
                        resizeVeil.relayout(rect, transaction);
                    }
                    transaction.apply();
                    return;
                }
                return;
            }
            if (windowDecorationWrapper.desktopWindowDecor == null) {
                throw new IllegalStateException("Expected Non-null default or desktop window decoration");
            }
            ResizeVeil resizeVeil2 = windowDecorationWrapper.requireDesktopWindowDecor().mResizeVeil;
            if (resizeVeil2.isVisible) {
                ValueAnimator valueAnimator2 = resizeVeil2.veilAnimator;
                if (valueAnimator2 != null && valueAnimator2.isStarted()) {
                    valueAnimator2.removeAllUpdateListeners();
                    valueAnimator2.end();
                }
                resizeVeil2.relayout(rect, transaction);
            }
            transaction.apply();
        }

        public void onExclusionRegionChanged(int i, Region region) {
            DesktopRepository current = this.this$0.mDesktopTasksController.userRepositories.getCurrent();
            current.desktopExclusionRegions.put(i, region);
            Executor executor = current.desktopGestureExclusionExecutor;
            if (executor != null) {
                DesktopRepository$removeExclusionRegion$1 desktopRepository$removeExclusionRegion$1 = new DesktopRepository$removeExclusionRegion$1(2);
                desktopRepository$removeExclusionRegion$1.this$0 = current;
                VarHandle.storeStoreFence();
                executor.execute(desktopRepository$removeExclusionRegion$1);
            }
        }

        public void onExclusionRegionDismissed(int i) {
            DesktopRepository current = this.this$0.mDesktopTasksController.userRepositories.getCurrent();
            current.desktopExclusionRegions.delete(i);
            Executor executor = current.desktopGestureExclusionExecutor;
            if (executor != null) {
                DesktopRepository$removeExclusionRegion$1 desktopRepository$removeExclusionRegion$1 = new DesktopRepository$removeExclusionRegion$1(0);
                desktopRepository$removeExclusionRegion$1.this$0 = current;
                VarHandle.storeStoreFence();
                executor.execute(desktopRepository$removeExclusionRegion$1);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class InputMonitorFactory {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    class TaskPositionerFactory {
    }

    public DesktopModeWindowDecorViewModel(Context context, ShellExecutor shellExecutor, Handler handler, Choreographer choreographer, HandlerContext handlerContext, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, ShellExecutor shellExecutor2, ShellInit shellInit, ShellCommandHandler shellCommandHandler, IWindowManager iWindowManager, ShellTaskOrganizer shellTaskOrganizer, DesktopUserRepositories desktopUserRepositories, DisplayController displayController, ShellController shellController, DisplayInsetsController displayInsetsController, SyncTransactionQueue syncTransactionQueue, Transitions transitions, Optional optional, DesktopImmersiveController desktopImmersiveController, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, InteractionJankMonitor interactionJankMonitor, AppToWebGenericLinksParser appToWebGenericLinksParser, AppToWebRepositoryImpl appToWebRepositoryImpl, AssistContentRequester assistContentRequester, WindowDecorViewHostSupplier windowDecorViewHostSupplier, MultiInstanceHelper multiInstanceHelper, Optional optional2, AppHandleEducationController appHandleEducationController, AppHandleAndHeaderVisibilityHelper appHandleAndHeaderVisibilityHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, Optional optional3, FocusTransitionObserver focusTransitionObserver, DesktopModeEventLogger desktopModeEventLogger, DesktopModeUiEventLogger desktopModeUiEventLogger, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, RecentsTransitionHandler recentsTransitionHandler, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopTilingDecorViewModel desktopTilingDecorViewModel, MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController, CompatUIHandler compatUIHandler, DesksOrganizer desksOrganizer, ShellDesktopState shellDesktopState, DesktopConfig desktopConfig, UserProfileContexts userProfileContexts, LockTaskChangeListener lockTaskChangeListener) {
        this(context, shellExecutor, handler, choreographer, handlerContext, coroutineScope, coroutineScope2, shellExecutor2, shellInit, shellCommandHandler, iWindowManager, shellTaskOrganizer, desktopUserRepositories, displayController, shellController, displayInsetsController, syncTransactionQueue, transitions, optional, desktopImmersiveController, appToWebGenericLinksParser, appToWebRepositoryImpl, assistContentRequester, windowDecorViewHostSupplier, multiInstanceHelper, new WindowDecorationWrapper.Factory(), new InputMonitorFactory(), new EnterDesktopTaskTransitionHandler$$ExternalSyntheticLambda0(), new AppHeaderViewHolder.Factory(), new AppHandleViewHolder.Factory(), rootTaskDisplayAreaOrganizer, new SparseArray(), interactionJankMonitor, optional2, appHandleEducationController, appHandleAndHeaderVisibilityHelper, windowDecorCaptionRepository, optional3, new TaskPositionerFactory(), focusTransitionObserver, desktopModeEventLogger, desktopModeUiEventLogger, windowDecorTaskResourceLoader, recentsTransitionHandler, desktopModeCompatPolicy, desktopTilingDecorViewModel, multiDisplayDragMoveIndicatorController, compatUIHandler, desksOrganizer, shellDesktopState, desktopConfig, userProfileContexts, lockTaskChangeListener);
    }

    public final void closeTask(ActivityManager.RunningTaskInfo runningTaskInfo) {
        if (this.mTaskOperations == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_WINDOW_DECORATION_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION, 2294773016349652974L, 0, "DesktopModeWindowDecorViewModel");
            }
        } else {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_WINDOW_DECORATION_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION, -3431792533840316077L, 4, "DesktopModeWindowDecorViewModel", Long.valueOf(runningTaskInfo.taskId));
            }
            onCloseTask(runningTaskInfo.taskId);
        }
    }

    /* JADX WARN: Type inference failed for: r10v11, types: [com.android.wm.shell.windowdecor.DefaultWindowDecoration$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r10v9, types: [com.android.wm.shell.windowdecor.DefaultWindowDecoration$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r11v11, types: [com.android.wm.shell.windowdecor.DefaultWindowDecoration$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r11v13, types: [com.android.wm.shell.windowdecor.WindowDecoration2$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r11v9, types: [com.android.wm.shell.windowdecor.DefaultWindowDecoration$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r13v6, types: [com.android.wm.shell.windowdecor.WindowDecoration2$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference failed for: r1v12, types: [com.android.wm.shell.windowdecor.DesktopModeWindowDecoration, com.android.wm.shell.windowdecor.WindowDecoration] */
    /* JADX WARN: Type inference failed for: r9v14, types: [com.android.wm.shell.windowdecor.WindowDecoration2$$ExternalSyntheticLambda0] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v6 com.android.wm.shell.windowdecor.DesktopModeWindowDecoration, still in use, count: 2, list:
          (r1v6 com.android.wm.shell.windowdecor.DesktopModeWindowDecoration) from 0x01e1: MOVE (r26v2 com.android.wm.shell.windowdecor.DesktopModeWindowDecoration) = (r1v6 com.android.wm.shell.windowdecor.DesktopModeWindowDecoration) (LINE:482)
          (r1v6 com.android.wm.shell.windowdecor.DesktopModeWindowDecoration) from 0x01d8: MOVE (r26v4 com.android.wm.shell.windowdecor.DesktopModeWindowDecoration) = (r1v6 com.android.wm.shell.windowdecor.DesktopModeWindowDecoration) (LINE:473)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:57)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public final void createWindowDecoration(android.app.ActivityManager.RunningTaskInfo r60, android.view.SurfaceControl r61, android.view.SurfaceControl.Transaction r62, android.view.SurfaceControl.Transaction r63) {
        /*
            Method dump skipped, instruction units count: 1318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel.createWindowDecoration(android.app.ActivityManager$RunningTaskInfo, android.view.SurfaceControl, android.view.SurfaceControl$Transaction, android.view.SurfaceControl$Transaction):void");
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public final void destroyWindowDecoration(ActivityManager.RunningTaskInfo runningTaskInfo) {
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper == null) {
            return;
        }
        windowDecorationWrapper.close();
        int i = runningTaskInfo.displayId;
        if (this.mEventReceiversByDisplay.contains(i) && !DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) {
            removeTaskFromEventReceiver(i);
        }
        this.mWindowDecorByTaskId.remove(runningTaskInfo.taskId);
    }

    public final void forAllWindowDecorations(Consumer consumer, boolean z) {
        int size = this.mWindowDecorByTaskId.size();
        if (z) {
            for (int i = size - 1; i >= 0; i--) {
                WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.valueAt(i);
                if (windowDecorationWrapper != null) {
                    consumer.accept(windowDecorationWrapper);
                }
            }
            return;
        }
        for (int i2 = 0; i2 < size; i2++) {
            WindowDecorationWrapper windowDecorationWrapper2 = (WindowDecorationWrapper) this.mWindowDecorByTaskId.valueAt(i2);
            if (windowDecorationWrapper2 != null) {
                consumer.accept(windowDecorationWrapper2);
            }
        }
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public final Object getAppToWebIntent(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, Continuation continuation) {
        return null;
    }

    public final Rect getDividerBounds(int i) {
        DesktopTilingWindowDecoration desktopTilingWindowDecoration;
        DesktopTilingDecorViewModel desktopTilingDecorViewModel = this.mDesktopTilingDecorViewModel;
        SparseArray sparseArray = (SparseArray) desktopTilingDecorViewModel.tilingHandlerByUserAndDeskId.get(desktopTilingDecorViewModel.currentUserId);
        if (sparseArray == null || (desktopTilingWindowDecoration = (DesktopTilingWindowDecoration) sparseArray.get(i)) == null) {
            return new Rect();
        }
        Rect snapBounds = desktopTilingWindowDecoration.getSnapBounds(DesktopTasksController.SnapPosition.LEFT);
        Rect snapBounds2 = desktopTilingWindowDecoration.getSnapBounds(DesktopTasksController.SnapPosition.RIGHT);
        Rect rect = new Rect();
        return new Rect(snapBounds.right, rect.top, snapBounds2.left, rect.bottom);
    }

    public final WindowDecorationWrapper getFocusedDecor() {
        boolean z;
        for (int size = this.mWindowDecorByTaskId.size() - 1; size >= 0; size--) {
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.valueAt(size);
            if (windowDecorationWrapper != null) {
                if (windowDecorationWrapper.defaultWindowDecor != null) {
                    z = windowDecorationWrapper.requireDefaultWindowDecor().hasGlobalFocus;
                } else if (windowDecorationWrapper.desktopWindowDecor != null) {
                    z = windowDecorationWrapper.requireDesktopWindowDecor().mHasGlobalFocus;
                } else {
                    if (windowDecorationWrapper.captionWindowDecoration == null) {
                        throw new IllegalStateException("Expected Non-null default or desktop window decoration");
                    }
                    z = windowDecorationWrapper.requireCaptionWindowDecor().mHasGlobalFocus;
                }
                if (z) {
                    return windowDecorationWrapper;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x04ac  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04c7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x020d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void handleCaptionThroughStatusBar(android.view.MotionEvent r23, com.android.wm.shell.windowdecor.WindowDecorationWrapper r24, java.lang.Runnable r25) {
        /*
            Method dump skipped, instruction units count: 1446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.wm.shell.windowdecor.DesktopModeWindowDecorViewModel.handleCaptionThroughStatusBar(android.view.MotionEvent, com.android.wm.shell.windowdecor.WindowDecorationWrapper, java.lang.Runnable):void");
    }

    public final void incrementEventReceiverTasks(int i) {
        if (this.mEventReceiversByDisplay.contains(i)) {
            ((EventReceiver) this.mEventReceiversByDisplay.get(i)).mTasksOnDisplay++;
            return;
        }
        InputManager inputManager = (InputManager) this.mContext.getSystemService(InputManager.class);
        this.mInputMonitorFactory.getClass();
        InputMonitor inputMonitorMonitorGestureInput = inputManager.monitorGestureInput("caption-touch", i);
        this.mEventReceiversByDisplay.put(i, new EventReceiver(inputMonitorMonitorGestureInput, inputMonitorMonitorGestureInput.getInputChannel(), Looper.myLooper()));
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public final Object isBrowserSessionAvailable(ActivityManager.RunningTaskInfo runningTaskInfo, Continuation continuation) {
        DesktopModeWindowDecoration.CapturedLink capturedLink;
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper == null) {
            return Boolean.FALSE;
        }
        boolean z = false;
        if (windowDecorationWrapper.desktopWindowDecor != null) {
            DesktopModeWindowDecoration desktopModeWindowDecorationRequireDesktopWindowDecor = windowDecorationWrapper.requireDesktopWindowDecor();
            if (desktopModeWindowDecorationRequireDesktopWindowDecor.mDecorWindowContext.getPackageManager().getDefaultBrowserPackageNameAsUser(desktopModeWindowDecorationRequireDesktopWindowDecor.mUserContext.getUserId()) != null && (desktopModeWindowDecorationRequireDesktopWindowDecor.mWebUri != null || (((capturedLink = desktopModeWindowDecorationRequireDesktopWindowDecor.mCapturedLink) != null && !capturedLink.mUsed) || desktopModeWindowDecorationRequireDesktopWindowDecor.mGenericLink != null))) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public final boolean isCapturedLinkAvailable(int i) {
        DesktopModeWindowDecoration.CapturedLink capturedLink;
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.get(i);
        return (windowDecorationWrapper == null || windowDecorationWrapper.desktopWindowDecor == null || (capturedLink = windowDecorationWrapper.requireDesktopWindowDecor().mCapturedLink) == null || capturedLink.mUsed) ? false : true;
    }

    public final void onCloseTask(int i) {
        Function1 function1PerformDesktopExitCleanUp$default;
        SplitScreenController splitScreenController = this.mSplitScreenController;
        if (splitScreenController != null && splitScreenController.isTaskInSplitScreen$1(i)) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_WINDOW_DECORATION_enabled[2]) {
                ProtoLogImpl_1322769534.i(ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION, 4325881430022045025L, 4, "DesktopModeWindowDecorViewModel", Long.valueOf(i));
            }
            SplitScreenController splitScreenController2 = this.mSplitScreenController;
            splitScreenController2.moveTaskToFullscreen(this.mSplitScreenController.getTaskInfo(splitScreenController2.getSplitPosition(i) != 1 ? 1 : 0).taskId, 12);
            return;
        }
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.get(i);
        if (windowDecorationWrapper == null) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_WINDOW_DECORATION_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION, 3420438297250642436L, 4, "DesktopModeWindowDecorViewModel", Long.valueOf(i));
                return;
            }
            return;
        }
        if (DesktopExperienceFlags.CLOSE_FULLSCREEN_AND_SPLITSCREEN_KEYBOARD_SHORTCUT.isTrue() && windowDecorationWrapper.getTaskInfo().getWindowingMode() == 1) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_WINDOW_DECORATION_enabled[2]) {
                ProtoLogImpl_1322769534.i(ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION, -1625019879890339761L, 4, "DesktopModeWindowDecorViewModel", Long.valueOf(i));
            }
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            windowContainerTransaction.removeTask(windowDecorationWrapper.getTaskInfo().token);
            this.mTransitions.startTransition(2, windowContainerTransaction, null);
            return;
        }
        boolean zIsTrue = DesktopExperienceFlags.ENABLE_DESKTOP_APP_HEADER_STATE_CHANGE_ANNOUNCEMENTS.isTrue();
        DesktopTasksController desktopTasksController = this.mDesktopTasksController;
        if (zIsTrue) {
            WindowDecorationWrapper windowDecorationWrapper2 = (WindowDecorationWrapper) this.mWindowDecorationFinder.apply(Integer.valueOf(desktopTasksController.getNextFocusedTask(windowDecorationWrapper.getTaskInfo())));
            if (windowDecorationWrapper2 != null) {
                windowDecorationWrapper2.a11yAnnounceNewFocusedWindow();
            }
        }
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_WINDOW_DECORATION_enabled[3]) {
            ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_WINDOW_DECORATION, -2390973278853253878L, 4, "DesktopModeWindowDecorViewModel", Long.valueOf(i));
        }
        WindowContainerTransaction windowContainerTransaction2 = new WindowContainerTransaction();
        int i2 = windowDecorationWrapper.getTaskInfo().displayId;
        ActivityManager.RunningTaskInfo taskInfo = windowDecorationWrapper.getTaskInfo();
        desktopTasksController.getClass();
        int i3 = taskInfo.taskId;
        int i4 = taskInfo.userId;
        DesktopRepository profile = desktopTasksController.userRepositories.getProfile(i4);
        Integer deskIdForTask = profile.getDeskIdForTask(taskInfo.taskId);
        if (deskIdForTask == null && DesktopExperienceFlags.ENABLE_MULTIPLE_DESKTOPS_BACKEND.isTrue()) {
            DesktopTasksController.logW$3(SubMenuBuilder$$ExternalSyntheticOutline0.m(i3, "onDesktopWindowClose: desk not found for task: "), new Object[0]);
        } else {
            DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = desktopTasksController.snapEventHandler;
            if (desktopModeWindowDecorViewModel == null) {
                desktopModeWindowDecorViewModel = null;
            }
            desktopModeWindowDecorViewModel.removeTaskIfTiled(i2, i3);
            if (desktopTasksController.isOnlyVisibleNonClosingTask(i3, i2, i4)) {
                function1PerformDesktopExitCleanUp$default = DesktopTasksController.performDesktopExitCleanUp$default(desktopTasksController, windowContainerTransaction2, deskIdForTask, i2, i4, true, deskIdForTask != null ? profile.isOnlyTaskInDesk(taskInfo.taskId, deskIdForTask.intValue()) : false ? Integer.valueOf(taskInfo.taskId) : null, true, DesktopModeEventLogger$Companion$ExitReason.TASK_FINISHED, 384);
            } else {
                function1PerformDesktopExitCleanUp$default = null;
            }
            profile.addClosingTask(i2, i3, deskIdForTask);
            DesktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 = desktopTasksController.taskbarDesktopTaskListener;
            if (desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1 != null) {
                desktopTasksController$IDesktopModeImpl$taskbarDesktopTaskListener$1.onTaskbarCornerRoundingUpdate(desktopTasksController.doesAnyTaskRequireTaskbarRounding(i2, i4, Integer.valueOf(i3)));
            }
            DesktopImmersiveController.ExitResult.Exit exitAsExit = desktopTasksController.desktopImmersiveController.exitImmersiveIfApplicable(windowContainerTransaction2, taskInfo, DesktopImmersiveController.ExitReason.CLOSED).asExit();
            function1 = exitAsExit != null ? exitAsExit.runOnTransitionStart : null;
            DesktopTasksController$$ExternalSyntheticLambda2 desktopTasksController$$ExternalSyntheticLambda2 = new DesktopTasksController$$ExternalSyntheticLambda2(i);
            desktopTasksController$$ExternalSyntheticLambda2.f$0 = function1;
            desktopTasksController$$ExternalSyntheticLambda2.f$1 = function1PerformDesktopExitCleanUp$default;
            VarHandle.storeStoreFence();
            function1 = desktopTasksController$$ExternalSyntheticLambda2;
        }
        TaskOperations taskOperations = this.mTaskOperations;
        WindowContainerToken windowContainerToken = windowDecorationWrapper.getTaskInfo().token;
        taskOperations.getClass();
        windowContainerTransaction2.removeTask(windowContainerToken);
        IBinder iBinderStartRemoveTransition = taskOperations.mTransitionStarter.startRemoveTransition(windowContainerTransaction2);
        if (iBinderStartRemoveTransition == null || function1 == null) {
            return;
        }
        function1.invoke(iBinderStartRemoveTransition);
    }

    public final void onDeskActivated(int i) {
        DesktopTilingDecorViewModel desktopTilingDecorViewModel = this.mDesktopTilingDecorViewModel;
        SparseArray sparseArray = (SparseArray) desktopTilingDecorViewModel.tilingHandlerByUserAndDeskId.get(desktopTilingDecorViewModel.currentUserId);
        if (sparseArray != null ? sparseArray.contains(i) : false) {
            return;
        }
        DesktopRepository current = this.mDesktopUserRepositories.getCurrent();
        Integer leftTiledTask = current.getLeftTiledTask(i);
        Integer rightTiledTask = current.getRightTiledTask(i);
        if (leftTiledTask != null && this.mWindowDecorByTaskId.get(leftTiledTask.intValue()) != null) {
            ActivityManager.RunningTaskInfo taskInfo = ((WindowDecorationWrapper) this.mWindowDecorByTaskId.get(leftTiledTask.intValue())).getTaskInfo();
            snapPersistedTaskToHalfScreen(taskInfo, taskInfo.configuration.windowConfiguration.getBounds(), DesktopTasksController.SnapPosition.LEFT);
        }
        if (rightTiledTask == null || this.mWindowDecorByTaskId.get(rightTiledTask.intValue()) == null) {
            return;
        }
        ActivityManager.RunningTaskInfo taskInfo2 = ((WindowDecorationWrapper) this.mWindowDecorByTaskId.get(rightTiledTask.intValue())).getTaskInfo();
        snapPersistedTaskToHalfScreen(taskInfo2, taskInfo2.configuration.windowConfiguration.getBounds(), DesktopTasksController.SnapPosition.RIGHT);
    }

    public final void onDeskRemoved(int i) {
        DesktopTilingWindowDecoration desktopTilingWindowDecoration;
        DesktopTilingDecorViewModel desktopTilingDecorViewModel = this.mDesktopTilingDecorViewModel;
        SparseArray sparseArray = (SparseArray) desktopTilingDecorViewModel.tilingHandlerByUserAndDeskId.get(desktopTilingDecorViewModel.currentUserId);
        if (sparseArray != null && (desktopTilingWindowDecoration = (DesktopTilingWindowDecoration) sparseArray.get(i)) != null) {
            desktopTilingWindowDecoration.resetTilingSession(false);
        }
        SparseArray sparseArray2 = (SparseArray) desktopTilingDecorViewModel.tilingHandlerByUserAndDeskId.get(desktopTilingDecorViewModel.currentUserId);
        if (sparseArray2 != null) {
            sparseArray2.remove(i);
        }
    }

    @Override // com.android.wm.shell.shared.FocusTransitionListener
    public final void onFocusedTaskChanged(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper != null) {
            windowDecorationWrapper.relayout(windowDecorationWrapper.getTaskInfo(), z2, windowDecorationWrapper.getExclusionRegion());
        }
    }

    public final void onSnapResize(int i, boolean z, DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod, boolean z2) {
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.get(i);
        if (windowDecorationWrapper == null) {
            return;
        }
        if (z2) {
            this.mDesktopModeUiEventLogger.log(windowDecorationWrapper.getTaskInfo(), z ? DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_TILE_TO_LEFT : DesktopModeUiEventLogger.DesktopUiEventEnum.DESKTOP_WINDOW_MAXIMIZE_BUTTON_MENU_TAP_TO_TILE_TO_RIGHT);
        }
        this.mInteractionJankMonitor.begin(windowDecorationWrapper.getTaskSurface(), this.mContext, this.mMainHandler, 118, "maximize_menu_resizable");
        ActivityManager.RunningTaskInfo taskInfo = windowDecorationWrapper.getTaskInfo();
        DesktopTasksController.SnapPosition snapPosition = z ? DesktopTasksController.SnapPosition.LEFT : DesktopTasksController.SnapPosition.RIGHT;
        DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger = z ? DesktopModeEventLogger$Companion$ResizeTrigger.SNAP_LEFT_MENU : DesktopModeEventLogger$Companion$ResizeTrigger.SNAP_RIGHT_MENU;
        DesktopTasksController desktopTasksController = this.mDesktopTasksController;
        desktopTasksController.getClass();
        if (taskInfo.isResizeable || !DesktopModeFlags.DISABLE_NON_RESIZABLE_APP_SNAP_RESIZE.isTrue()) {
            desktopTasksController.snapToHalfScreen(taskInfo, null, taskInfo.configuration.windowConfiguration.getBounds(), snapPosition, desktopModeEventLogger$Companion$ResizeTrigger, desktopModeEventLogger$Companion$InputMethod);
            return;
        }
        Context displayContext = desktopTasksController.displayController.getDisplayContext(taskInfo.displayId);
        if (displayContext == null) {
            displayContext = desktopTasksController.context;
        }
        Toast.makeText(displayContext, R.string.desktop_mode_non_resizable_snap_text, 0).show();
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public final void onTaskChanging(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (!shouldShowWindowDecor(runningTaskInfo)) {
            if (windowDecorationWrapper != null) {
                destroyWindowDecoration(runningTaskInfo);
                return;
            }
            return;
        }
        if (windowDecorationWrapper != null) {
            windowDecorationWrapper.relayout(runningTaskInfo, transaction, transaction2, this.mFocusTransitionObserver.hasGlobalFocus(runningTaskInfo), (Region) this.mGestureExclusionTracker.exclusionRegions.get(Integer.valueOf(runningTaskInfo.displayId)), surfaceControl);
            return;
        }
        createWindowDecoration(runningTaskInfo, surfaceControl, transaction, transaction2);
        DesktopRepository current = this.mDesktopUserRepositories.getCurrent();
        Integer activeDeskId = current.getActiveDeskId(runningTaskInfo.displayId);
        if (activeDeskId == null) {
            return;
        }
        Integer leftTiledTask = current.getLeftTiledTask(activeDeskId.intValue());
        Integer rightTiledTask = current.getRightTiledTask(activeDeskId.intValue());
        boolean z = DesktopExperienceFlags.ENABLE_TILE_RESIZING.isTrue() && DesktopModeFlags.ENABLE_DESKTOP_WINDOWING_PERSISTENCE.isTrue();
        if (leftTiledTask != null && leftTiledTask.intValue() == runningTaskInfo.taskId && z) {
            snapPersistedTaskToHalfScreen(runningTaskInfo, runningTaskInfo.configuration.windowConfiguration.getBounds(), DesktopTasksController.SnapPosition.LEFT);
        }
        if (rightTiledTask != null && rightTiledTask.intValue() == runningTaskInfo.taskId && z) {
            snapPersistedTaskToHalfScreen(runningTaskInfo, runningTaskInfo.configuration.windowConfiguration.getBounds(), DesktopTasksController.SnapPosition.RIGHT);
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public final void onTaskClosing(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper == null) {
            return;
        }
        windowDecorationWrapper.relayout(runningTaskInfo, transaction, transaction2, this.mFocusTransitionObserver.hasGlobalFocus(runningTaskInfo), (Region) this.mGestureExclusionTracker.exclusionRegions.get(Integer.valueOf(runningTaskInfo.displayId)), null);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public final void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo) {
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.get(runningTaskInfo.taskId);
        if (windowDecorationWrapper == null) {
            return;
        }
        ActivityManager.RunningTaskInfo taskInfo = windowDecorationWrapper.getTaskInfo();
        if (runningTaskInfo.displayId != taskInfo.displayId && !DesktopModeFlags.ENABLE_HANDLE_INPUT_FIX.isTrue()) {
            removeTaskFromEventReceiver(taskInfo.displayId);
            incrementEventReceiverTasks(runningTaskInfo.displayId);
        }
        if (DesktopExperienceFlags.ENABLE_DISPLAY_FOCUS_IN_SHELL_TRANSITIONS.isTrue()) {
            windowDecorationWrapper.relayout(runningTaskInfo, windowDecorationWrapper.getHasGlobalFocus(), windowDecorationWrapper.getExclusionRegion());
        } else {
            windowDecorationWrapper.relayout(runningTaskInfo, runningTaskInfo.isFocused, windowDecorationWrapper.getExclusionRegion());
        }
        Optional optional = this.mActivityOrientationChangeHandler;
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda5 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda5 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda5();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda5.f$0 = taskInfo;
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda5.f$1 = runningTaskInfo;
        VarHandle.storeStoreFence();
        optional.ifPresent(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda5);
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public final boolean onTaskOpening(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl, SurfaceControl.Transaction transaction, SurfaceControl.Transaction transaction2) {
        if (!shouldShowWindowDecor(runningTaskInfo)) {
            return false;
        }
        createWindowDecoration(runningTaskInfo, surfaceControl, transaction, transaction2);
        return true;
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public final void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) {
        boolean z = this.mTaskOrganizer.getRunningTaskInfo(runningTaskInfo.taskId) == null;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_DESKTOP_MODE_enabled[0]) {
            ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_DESKTOP_MODE, -2894319029625802502L, 13, Long.valueOf(runningTaskInfo.taskId), Boolean.valueOf(z));
        }
        if (z) {
            destroyWindowDecoration(runningTaskInfo);
        }
    }

    public final void removeTaskFromEventReceiver(int i) {
        EventReceiver eventReceiver;
        EventReceiver eventReceiver2;
        if (this.mEventReceiversByDisplay.contains(i) && (eventReceiver = (EventReceiver) this.mEventReceiversByDisplay.get(i)) != null) {
            int i2 = eventReceiver.mTasksOnDisplay - 1;
            eventReceiver.mTasksOnDisplay = i2;
            if (i2 != 0 || (eventReceiver2 = (EventReceiver) this.mEventReceiversByDisplay.removeReturnOld(i)) == null) {
                return;
            }
            eventReceiver2.dispose();
        }
    }

    public final void removeTaskIfTiled(int i, int i2) {
        DesktopTilingWindowDecoration desktopTilingWindowDecoration;
        DesktopTilingDecorViewModel desktopTilingDecorViewModel = this.mDesktopTilingDecorViewModel;
        Integer activeDeskId = desktopTilingDecorViewModel.desktopUserRepositories.getCurrent().getActiveDeskId(i);
        if (activeDeskId != null) {
            int iIntValue = activeDeskId.intValue();
            SparseArray sparseArray = (SparseArray) desktopTilingDecorViewModel.tilingHandlerByUserAndDeskId.get(desktopTilingDecorViewModel.currentUserId);
            if (sparseArray == null || (desktopTilingWindowDecoration = (DesktopTilingWindowDecoration) sparseArray.get(iIntValue)) == null) {
                return;
            }
            desktopTilingWindowDecoration.removeTaskIfTiled(i2, false, false);
        }
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public final void setFreeformTaskTransitionStarter(FreeformTaskTransitionStarter freeformTaskTransitionStarter) {
        this.mTaskOperations = new TaskOperations(freeformTaskTransitionStarter, this.mContext);
        this.mDesktopTasksController.freeformTaskTransitionStarter = freeformTaskTransitionStarter;
    }

    @Override // com.android.wm.shell.windowdecor.WindowDecorViewModel
    public final void setSplitScreenController(SplitScreenController splitScreenController) {
        this.mSplitScreenController = splitScreenController;
        this.mAppHandleAndHeaderVisibilityHelper.splitScreenController = splitScreenController;
    }

    public final boolean shouldShowWindowDecor(ActivityManager.RunningTaskInfo runningTaskInfo) {
        AppHandleAndHeaderVisibilityHelper appHandleAndHeaderVisibilityHelper = this.mAppHandleAndHeaderVisibilityHelper;
        DisplayController displayController = appHandleAndHeaderVisibilityHelper.displayController;
        Display display = displayController.mDisplayManager.getDisplay(runningTaskInfo.displayId);
        if (display != null) {
            if (!DesktopExperienceFlags.ENABLE_PROJECTED_DISPLAY_DESKTOP_MODE.isTrue()) {
                return appHandleAndHeaderVisibilityHelper.allowedForTask(runningTaskInfo, display);
            }
            if (appHandleAndHeaderVisibilityHelper.allowedForTask(runningTaskInfo, display)) {
                DesktopState desktopState = appHandleAndHeaderVisibilityHelper.desktopState;
                if (display.getType() != 1) {
                    int displayId = display.getDisplayId();
                    DisplayTopology displayTopology = displayController.mDisplayTopology;
                    if (displayTopology == null || DisplayTopology.findDisplay(displayId, displayTopology.getRoot()) == null) {
                        return false;
                    }
                }
                if (desktopState.isDesktopModeSupportedOnDisplay(display) || (desktopState.overridesShowAppHandle() && display.getMinSizeDimensionDp() >= 600.0f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void snapPersistedTaskToHalfScreen(ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect, DesktopTasksController.SnapPosition snapPosition) {
        this.mDesktopTilingDecorViewModel.snapToHalfScreen(runningTaskInfo, (WindowDecorationWrapper) this.mWindowDecorByTaskId.get(runningTaskInfo.taskId), snapPosition, rect, rect);
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public final boolean updateAppToWebEducationRequestTimestamp(int i, long j) {
        Boolean bool;
        WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) this.mWindowDecorByTaskId.get(i);
        if (windowDecorationWrapper == null || windowDecorationWrapper.desktopWindowDecor == null) {
            return false;
        }
        DesktopModeWindowDecoration desktopModeWindowDecorationRequireDesktopWindowDecor = windowDecorationWrapper.requireDesktopWindowDecor();
        if (j == 0 || j == desktopModeWindowDecorationRequireDesktopWindowDecor.mAppToWebEducationRequestTimestamp) {
            bool = Boolean.FALSE;
        } else {
            desktopModeWindowDecorationRequireDesktopWindowDecor.mAppToWebEducationRequestTimestamp = j;
            bool = Boolean.TRUE;
        }
        return bool.booleanValue();
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [com.android.wm.shell.windowdecor.common.WindowDecorationGestureExclusionTracker$exclusionListener$1] */
    public DesktopModeWindowDecorViewModel(Context context, ShellExecutor shellExecutor, Handler handler, Choreographer choreographer, MainCoroutineDispatcher mainCoroutineDispatcher, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, ShellExecutor shellExecutor2, ShellInit shellInit, ShellCommandHandler shellCommandHandler, IWindowManager iWindowManager, ShellTaskOrganizer shellTaskOrganizer, DesktopUserRepositories desktopUserRepositories, DisplayController displayController, ShellController shellController, DisplayInsetsController displayInsetsController, SyncTransactionQueue syncTransactionQueue, Transitions transitions, Optional optional, DesktopImmersiveController desktopImmersiveController, AppToWebGenericLinksParser appToWebGenericLinksParser, AppToWebRepository appToWebRepository, AssistContentRequester assistContentRequester, WindowDecorViewHostSupplier windowDecorViewHostSupplier, MultiInstanceHelper multiInstanceHelper, WindowDecorationWrapper.Factory factory, InputMonitorFactory inputMonitorFactory, Supplier supplier, AppHeaderViewHolder.Factory factory2, AppHandleViewHolder.Factory factory3, RootTaskDisplayAreaOrganizer rootTaskDisplayAreaOrganizer, SparseArray sparseArray, InteractionJankMonitor interactionJankMonitor, Optional optional2, AppHandleEducationController appHandleEducationController, AppHandleAndHeaderVisibilityHelper appHandleAndHeaderVisibilityHelper, WindowDecorCaptionRepository windowDecorCaptionRepository, Optional optional3, TaskPositionerFactory taskPositionerFactory, FocusTransitionObserver focusTransitionObserver, DesktopModeEventLogger desktopModeEventLogger, DesktopModeUiEventLogger desktopModeUiEventLogger, WindowDecorTaskResourceLoader windowDecorTaskResourceLoader, RecentsTransitionHandler recentsTransitionHandler, DesktopModeCompatPolicy desktopModeCompatPolicy, DesktopTilingDecorViewModel desktopTilingDecorViewModel, MultiDisplayDragMoveIndicatorController multiDisplayDragMoveIndicatorController, CompatUIHandler compatUIHandler, DesksOrganizer desksOrganizer, ShellDesktopState shellDesktopState, DesktopConfig desktopConfig, UserProfileContexts userProfileContexts, LockTaskChangeListener lockTaskChangeListener) {
        this.mEventReceiversByDisplay = new SparseArray();
        ExclusionRegionListenerImpl exclusionRegionListenerImpl = new ExclusionRegionListenerImpl();
        exclusionRegionListenerImpl.this$0 = this;
        VarHandle.storeStoreFence();
        this.mExclusionRegionListener = exclusionRegionListenerImpl;
        DesktopModeDragEventListener desktopModeDragEventListener = new DesktopModeDragEventListener();
        desktopModeDragEventListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDragEventListener = desktopModeDragEventListener;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWindowDecorationFinder = anonymousClass1;
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda0 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda0 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda0();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mAppHandleMotionEventHandler = desktopModeWindowDecorViewModel$$ExternalSyntheticLambda0;
        this.mDragToDesktopAnimationStartBounds = new Rect();
        DesktopModeKeyguardChangeListener desktopModeKeyguardChangeListener = new DesktopModeKeyguardChangeListener();
        desktopModeKeyguardChangeListener.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDesktopModeKeyguardChangeListener = desktopModeKeyguardChangeListener;
        this.mContext = context;
        this.mMainExecutor = shellExecutor;
        this.mMainHandler = handler;
        this.mMainChoreographer = choreographer;
        this.mMainDispatcher = mainCoroutineDispatcher;
        this.mMainScope = coroutineScope;
        this.mBgExecutor = shellExecutor2;
        this.mActivityTaskManager = (ActivityTaskManager) context.getSystemService(ActivityTaskManager.class);
        this.mTaskOrganizer = shellTaskOrganizer;
        this.mDesktopUserRepositories = desktopUserRepositories;
        this.mShellController = shellController;
        this.mDisplayController = displayController;
        this.mDisplayInsetsController = displayInsetsController;
        this.mSyncQueue = syncTransactionQueue;
        this.mTransitions = transitions;
        DesktopTasksController desktopTasksController = (DesktopTasksController) optional.get();
        this.mDesktopTasksController = desktopTasksController;
        this.mDesktopImmersiveController = desktopImmersiveController;
        this.mMultiInstanceHelper = multiInstanceHelper;
        this.mShellCommandHandler = shellCommandHandler;
        this.mWindowDecoratioWrapperFactory = factory;
        this.mInputMonitorFactory = inputMonitorFactory;
        this.mTransactionFactory = supplier;
        this.mAppHeaderViewHolderFactory = factory2;
        this.mAppHandleViewHolderFactory = factory3;
        this.mRootTaskDisplayAreaOrganizer = rootTaskDisplayAreaOrganizer;
        this.mGenericLinksParser = appToWebGenericLinksParser;
        this.mAppToWebRepository = appToWebRepository;
        this.mInputManager = (InputManager) context.getSystemService(InputManager.class);
        this.mWindowDecorByTaskId = sparseArray;
        context.getResources().getString(android.R.string.config_systemUi);
        this.mInteractionJankMonitor = interactionJankMonitor;
        this.mAppHandleAndHeaderVisibilityHelper = appHandleAndHeaderVisibilityHelper;
        this.mWindowDecorCaptionRepository = windowDecorCaptionRepository;
        this.mActivityOrientationChangeHandler = optional3;
        this.mAssistContentRequester = assistContentRequester;
        this.mWindowDecorViewHostSupplier = windowDecorViewHostSupplier;
        this.mUserProfileContexts = userProfileContexts;
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda1 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda1 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda1();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOnDisplayChangingListener = desktopModeWindowDecorViewModel$$ExternalSyntheticLambda1;
        this.mTaskPositionerFactory = taskPositionerFactory;
        this.mFocusTransitionObserver = focusTransitionObserver;
        this.mDesktopModeEventLogger = desktopModeEventLogger;
        this.mDesktopModeUiEventLogger = desktopModeUiEventLogger;
        this.mTaskResourceLoader = windowDecorTaskResourceLoader;
        this.mRecentsTransitionHandler = recentsTransitionHandler;
        this.mDesktopModeCompatPolicy = desktopModeCompatPolicy;
        this.mDesktopTilingDecorViewModel = desktopTilingDecorViewModel;
        desktopTasksController.snapEventHandler = this;
        Optional optional4 = desktopTasksController.desktopTasksLimiter;
        DesktopTasksController$setSnapEventHandler$1 desktopTasksController$setSnapEventHandler$1 = new DesktopTasksController$setSnapEventHandler$1(0);
        desktopTasksController$setSnapEventHandler$1.this$0 = desktopTasksController;
        VarHandle.storeStoreFence();
        optional4.ifPresent(desktopTasksController$setSnapEventHandler$1);
        this.mMultiDisplayDragMoveIndicatorController = multiDisplayDragMoveIndicatorController;
        this.mLatencyTracker = LatencyTracker.getInstance(context);
        this.mDesksOrganizer = desksOrganizer;
        this.mShellDesktopState = shellDesktopState;
        this.mDesktopConfig = desktopConfig;
        DefaultWindowDecorationActions defaultWindowDecorationActions = new DefaultWindowDecorationActions();
        defaultWindowDecorationActions.mViewModel = this;
        defaultWindowDecorationActions.mDesktopTasksController = desktopTasksController;
        defaultWindowDecorationActions.mDesktopModeUiEventLogger = desktopModeUiEventLogger;
        defaultWindowDecorationActions.mCompatUI = compatUIHandler;
        defaultWindowDecorationActions.mContext = context;
        VarHandle.storeStoreFence();
        this.mWindowDecorationActions = defaultWindowDecorationActions;
        final DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda2 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda2 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda2();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        final WindowDecorationGestureExclusionTracker windowDecorationGestureExclusionTracker = new WindowDecorationGestureExclusionTracker();
        windowDecorationGestureExclusionTracker.context = context;
        windowDecorationGestureExclusionTracker.windowManager = iWindowManager;
        windowDecorationGestureExclusionTracker.displayController = displayController;
        windowDecorationGestureExclusionTracker.mainExecutor = shellExecutor;
        windowDecorationGestureExclusionTracker.exclusionRegion = new Region();
        windowDecorationGestureExclusionTracker.exclusionRegions = new WindowDecorationGestureExclusionTracker$exclusionRegions$1(windowDecorationGestureExclusionTracker);
        windowDecorationGestureExclusionTracker.exclusionListener = new ISystemGestureExclusionListener.Stub() { // from class: com.android.wm.shell.windowdecor.common.WindowDecorationGestureExclusionTracker$exclusionListener$1
            public final void onSystemGestureExclusionChanged(int i, Region region, Region region2) {
                if (DesktopExperienceFlags.ENABLE_BUG_FIXES_FOR_SECONDARY_DISPLAY.isTrue()) {
                    WindowDecorationGestureExclusionTracker windowDecorationGestureExclusionTracker2 = windowDecorationGestureExclusionTracker;
                    ShellExecutor shellExecutor3 = windowDecorationGestureExclusionTracker2.mainExecutor;
                    DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda2 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda22 = desktopModeWindowDecorViewModel$$ExternalSyntheticLambda2;
                    WindowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$1 windowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$1 = new WindowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$1(0);
                    windowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$1.this$0 = windowDecorationGestureExclusionTracker2;
                    windowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$1.$displayId = i;
                    windowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$1.$systemGestureExclusion = region;
                    windowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$1.$exclusionRegionChangedCallback = desktopModeWindowDecorViewModel$$ExternalSyntheticLambda22;
                    VarHandle.storeStoreFence();
                    ((HandlerExecutor) shellExecutor3).execute(windowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$1);
                    return;
                }
                if (windowDecorationGestureExclusionTracker.context.getDisplayId() != i) {
                    return;
                }
                WindowDecorationGestureExclusionTracker windowDecorationGestureExclusionTracker3 = windowDecorationGestureExclusionTracker;
                ShellExecutor shellExecutor4 = windowDecorationGestureExclusionTracker3.mainExecutor;
                DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda2 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda23 = desktopModeWindowDecorViewModel$$ExternalSyntheticLambda2;
                WindowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$1 windowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$12 = new WindowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$1(1);
                windowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$12.this$0 = windowDecorationGestureExclusionTracker3;
                windowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$12.$systemGestureExclusion = region;
                windowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$12.$exclusionRegionChangedCallback = desktopModeWindowDecorViewModel$$ExternalSyntheticLambda23;
                windowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$12.$displayId = i;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor4).execute(windowDecorationGestureExclusionTracker$exclusionListener$1$onSystemGestureExclusionChanged$12);
            }
        };
        WindowDecorationGestureExclusionTracker.AnonymousClass1 anonymousClass12 = new WindowDecorationGestureExclusionTracker.AnonymousClass1();
        anonymousClass12.$tmp0 = windowDecorationGestureExclusionTracker;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(anonymousClass12, windowDecorationGestureExclusionTracker);
        VarHandle.storeStoreFence();
        this.mGestureExclusionTracker = windowDecorationGestureExclusionTracker;
        this.mLockTaskChangeListener = lockTaskChangeListener;
        DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda3 desktopModeWindowDecorViewModel$$ExternalSyntheticLambda3 = new DesktopModeWindowDecorViewModel$$ExternalSyntheticLambda3();
        desktopModeWindowDecorViewModel$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(desktopModeWindowDecorViewModel$$ExternalSyntheticLambda3, this);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DesktopModeDragEventListener implements DragPositioningCallbackUtility.DragEventListener {
        public /* synthetic */ DesktopModeWindowDecorViewModel this$0;

        @Override // com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.DragEventListener
        public final void onDragResizeEnded(int i, DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger, DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod, Rect rect) {
            DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.this$0;
            WindowDecorationWrapper windowDecorationWrapper = (WindowDecorationWrapper) desktopModeWindowDecorViewModel.mWindowDecorByTaskId.get(i);
            desktopModeWindowDecorViewModel.mDesktopModeEventLogger.logTaskResizingEnded(desktopModeEventLogger$Companion$ResizeTrigger, desktopModeEventLogger$Companion$InputMethod, windowDecorationWrapper.getTaskInfo(), Integer.valueOf(rect.width()), Integer.valueOf(rect.height()), desktopModeWindowDecorViewModel.mDisplayController, desktopModeWindowDecorViewModel.mDesktopUserRepositories.getProfile(windowDecorationWrapper.getTaskInfo().userId).getDeskIdForTask(i));
        }

        @Override // com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.DragEventListener
        public final void onDragResizeStarted(int i, DesktopModeEventLogger$Companion$ResizeTrigger desktopModeEventLogger$Companion$ResizeTrigger, DesktopModeEventLogger$Companion$InputMethod desktopModeEventLogger$Companion$InputMethod, Rect rect) {
            DesktopModeWindowDecorViewModel desktopModeWindowDecorViewModel = this.this$0;
            ActivityManager.RunningTaskInfo taskInfo = ((WindowDecorationWrapper) desktopModeWindowDecorViewModel.mWindowDecorByTaskId.get(i)).getTaskInfo();
            desktopModeWindowDecorViewModel.mDesktopModeEventLogger.logTaskResizingStarted(desktopModeEventLogger$Companion$ResizeTrigger, desktopModeEventLogger$Companion$InputMethod, taskInfo, Integer.valueOf(rect.width()), Integer.valueOf(rect.height()), desktopModeWindowDecorViewModel.mDisplayController, desktopModeWindowDecorViewModel.mDesktopUserRepositories.getProfile(taskInfo.userId).getDeskIdForTask(i));
        }

        @Override // com.android.wm.shell.windowdecor.DragPositioningCallbackUtility.DragEventListener
        public final void onDragMove(int i) {
        }
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public final void onCapturedLinkUsed(int i) {
    }

    @Override // com.android.wm.shell.apptoweb.AppToWebRepository
    public final void setCapturedLink(int i, Uri uri, long j) {
    }
}
