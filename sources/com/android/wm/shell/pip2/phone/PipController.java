package com.android.wm.shell.pip2.phone;

import android.app.ActivityManager;
import android.app.TaskInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.media.session.MediaSessionManager;
import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.UserHandle;
import android.util.Log;
import android.util.Slog;
import android.view.DisplayCutout;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.view.WindowInsets;
import android.window.DesktopExperienceFlags;
import android.window.DisplayAreaInfo;
import android.window.WindowContainerTransaction;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.internal.util.Preconditions;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticLambda2;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayChangeController;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.HandlerExecutor;
import com.android.wm.shell.common.RemoteCallable;
import com.android.wm.shell.common.ShellExecutor;
import com.android.wm.shell.common.SingleInstanceRemoteListener;
import com.android.wm.shell.common.TabletopModeController;
import com.android.wm.shell.common.TaskStackListenerCallback;
import com.android.wm.shell.common.TaskStackListenerImpl;
import com.android.wm.shell.common.pip.IPip$Stub;
import com.android.wm.shell.common.pip.IPipAnimationListener$PipResources;
import com.android.wm.shell.common.pip.IPipAnimationListener$Stub$Proxy;
import com.android.wm.shell.common.pip.PhonePipKeepClearAlgorithm;
import com.android.wm.shell.common.pip.PipAppOpsListener;
import com.android.wm.shell.common.pip.PipBoundsAlgorithm;
import com.android.wm.shell.common.pip.PipBoundsState;
import com.android.wm.shell.common.pip.PipDisplayLayoutState;
import com.android.wm.shell.common.pip.PipMediaController;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.common.pip.PipUiEventLogger;
import com.android.wm.shell.pip.Pip;
import com.android.wm.shell.pip2.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip2.phone.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipController implements ConfigurationChangeListener, PipTransitionState.PipTransitionStateChangedListener, DisplayController.OnDisplaysChangedListener, DisplayChangeController.OnDisplayChangingListener, RemoteCallable, PipDisplayLayoutState.DisplayIdListener {
    public Context mContext;
    public DisplayController mDisplayController;
    public DisplayInsetsController mDisplayInsetsController;
    public PipImpl mImpl;
    public ShellExecutor mMainExecutor;
    public PipMediaController mMediaController;
    public List mOnIsInPipStateChangedListeners;
    public PipAppOpsListener mPipAppOpsListener;
    public PipBoundsAlgorithm mPipBoundsAlgorithm;
    public PipBoundsState mPipBoundsState;
    public PipDisplayLayoutState mPipDisplayLayoutState;
    public PhonePipKeepClearAlgorithm mPipKeepClearAlgorithm;
    public PhonePipMenuController mPipMenuController;
    public PipAnimationListener mPipRecentsAnimationListener;
    public PipScheduler mPipScheduler;
    public PipSurfaceTransactionHelper mPipSurfaceTransactionHelper;
    public PipTouchHandler mPipTouchHandler;
    public PipTransitionState mPipTransitionState;
    public PipUiEventLogger mPipUiEventLogger;
    public ShellCommandHandler mShellCommandHandler;
    public ShellController mShellController;
    public ShellTaskOrganizer mShellTaskOrganizer;
    public PipSurfaceTransactionHelper.VsyncSurfaceControlTransactionFactory mSurfaceControlTransactionFactory;
    public TabletopModeController mTabletopModeController;
    public TaskStackListenerImpl mTaskStackListener;
    public boolean mWaitingToPlayDisplayChangeBoundsUpdate;

    /* JADX INFO: renamed from: com.android.wm.shell.pip2.phone.PipController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements DisplayInsetsController.OnInsetsChangedListener {
        public DisplayController displayController;
        public int displayId;
        public Insets oldInsets;
        public /* synthetic */ PipController this$0;

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public final void insetsChanged(InsetsState insetsState) {
            Insets insetsCalculateInsets;
            DisplayLayout displayLayout = this.displayController.getDisplayLayout(this.displayId);
            if (displayLayout == null) {
                insetsCalculateInsets = Insets.NONE;
            } else {
                Rect rect = new Rect(0, 0, displayLayout.mWidth, displayLayout.mHeight);
                insetsCalculateInsets = insetsState.calculateInsets(rect, rect, WindowInsets.Type.navigationBars(), true);
            }
            if (Intrinsics.areEqual(insetsCalculateInsets, this.oldInsets)) {
                insetsCalculateInsets = null;
            }
            if (insetsCalculateInsets != null) {
                this.oldInsets = insetsCalculateInsets;
                this.this$0.mPipDisplayLayoutState.mNavigationBarsInsets = insetsCalculateInsets;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.pip2.phone.PipController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements TaskStackListenerCallback {
        public /* synthetic */ PipController this$0;

        @Override // com.android.wm.shell.common.TaskStackListenerCallback
        public final void onActivityRestartAttempt(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
            PipController pipController = this.this$0;
            PipDisplayLayoutState pipDisplayLayoutState = pipController.mPipDisplayLayoutState;
            int i = 1;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 8351877608580070802L, 12, String.valueOf(runningTaskInfo.topActivity), Boolean.valueOf(z2), String.valueOf(runningTaskInfo.displayId), String.valueOf(pipDisplayLayoutState.mDisplayId));
            }
            boolean z3 = DesktopExperienceFlags.ENABLE_CROSS_DISPLAYS_PIP_TASK_LAUNCH.isTrue() && runningTaskInfo.displayId != pipDisplayLayoutState.mDisplayId;
            if (runningTaskInfo.getWindowingMode() == 2 && z2 && !z3) {
                PipScheduler pipScheduler = pipController.mPipScheduler;
                ShellExecutor shellExecutor = pipScheduler.mMainExecutor;
                PipScheduler$$ExternalSyntheticLambda2 pipScheduler$$ExternalSyntheticLambda2 = new PipScheduler$$ExternalSyntheticLambda2(i);
                pipScheduler$$ExternalSyntheticLambda2.f$0 = pipScheduler;
                pipScheduler$$ExternalSyntheticLambda2.f$1 = z2;
                VarHandle.storeStoreFence();
                ((HandlerExecutor) shellExecutor).execute(pipScheduler$$ExternalSyntheticLambda2);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    interface PipAnimationListener {
        void onPipAnimationStarted();

        void onPipResourceDimensionsChanged(IPipAnimationListener$PipResources iPipAnimationListener$PipResources);
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final Context getContext() {
        return this.mContext;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public final void onConfigurationChanged(Configuration configuration) {
        this.mPipDisplayLayoutState.reloadResources();
        PipTouchHandler pipTouchHandler = this.mPipTouchHandler;
        pipTouchHandler.mPipResizeGestureHandler.reloadResources$3();
        PipMotionHelper pipMotionHelper = pipTouchHandler.mMotionHelper;
        pipMotionHelper.cancelPhysicsAnimation();
        pipMotionHelper.mPipBoundsState.mMotionBoundsState.mBoundsInMotion.setEmpty();
        pipTouchHandler.reloadResources$4();
        if (pipTouchHandler.mPipTransitionState.isInPip()) {
            pipTouchHandler.mPipDismissTargetHandler.createOrUpdateDismissTarget();
        }
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public final void onDensityOrFontScaleChanged$1() {
        onPipResourceDimensionsChanged$1();
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayAdded(int i) {
        PipDisplayLayoutState pipDisplayLayoutState = this.mPipDisplayLayoutState;
        if (i != pipDisplayLayoutState.mDisplayId) {
            return;
        }
        pipDisplayLayoutState.mDisplayLayout.set(this.mDisplayController.getDisplayLayout(i));
    }

    @Override // com.android.wm.shell.common.DisplayChangeController.OnDisplayChangingListener
    public final void onDisplayChange(int i, int i2, int i3, DisplayAreaInfo displayAreaInfo, WindowContainerTransaction windowContainerTransaction) {
        int i4;
        PipBoundsAlgorithm pipBoundsAlgorithm = this.mPipBoundsAlgorithm;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        PipDisplayLayoutState pipDisplayLayoutState = this.mPipDisplayLayoutState;
        if (i != pipDisplayLayoutState.mDisplayId) {
            return;
        }
        float snapFraction = pipBoundsAlgorithm.mSnapAlgorithm.getSnapFraction(pipBoundsState.mStashedState, pipBoundsState.getBounds(), pipBoundsAlgorithm.getMovementBounds(pipBoundsState.getBounds()));
        pipDisplayLayoutState.mDisplayLayout.set(this.mDisplayController.getDisplayLayout(i));
        if (i3 != -1) {
            pipDisplayLayoutState.rotateTo(i3);
        }
        if (!pipTransitionState.isInPip() && (i4 = pipTransitionState.mState) != 3 && i4 != 2) {
            if (pipTransitionState.mInFixedRotation && ProtoLogImpl_1322769534.Cache.WM_SHELL_TRANSITIONS_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_TRANSITIONS, 1474744958753324630L, 0, null);
                return;
            }
            return;
        }
        this.mPipMenuController.hideMenu();
        if (pipTransitionState.mInFixedRotation) {
            this.mPipTouchHandler.updateMovementBounds();
            pipTransitionState.mInFixedRotation = false;
            pipTransitionState.maybeRunOnIdlePipTransitionStateCallback();
        } else {
            updateBoundsOnDisplayChange(snapFraction);
        }
        int i5 = 1;
        if (pipTransitionState.getPipTaskToken() == null) {
            Log.d("PipController", "PipController.onDisplayChange no PiP task token state=" + pipTransitionState.mState);
            PipController$$ExternalSyntheticLambda0 pipController$$ExternalSyntheticLambda0 = new PipController$$ExternalSyntheticLambda0(i5);
            pipController$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            pipTransitionState.setOnIdlePipTransitionStateRunnable(pipController$$ExternalSyntheticLambda0);
        } else {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[0]) {
                ProtoLogImpl_1322769534.v(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3462132200645341571L, 12, "PipTransitionState", Boolean.TRUE);
            }
            pipTransitionState.mIsDisplayChangeScheduled = true;
            windowContainerTransaction.setBounds(pipTransitionState.getPipTaskToken(), pipBoundsState.getBounds());
        }
        pipBoundsState.updateMinMaxSize(pipBoundsState.mAspectRatio);
    }

    @Override // com.android.wm.shell.common.pip.PipDisplayLayoutState.DisplayIdListener
    public final void onDisplayIdChanged(Context context) {
        this.mContext = context;
        onPipResourceDimensionsChanged$1();
    }

    @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
    public final void onDisplayRemoved(int i) {
        PipDisplayLayoutState pipDisplayLayoutState = this.mPipDisplayLayoutState;
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        if (DesktopExperienceFlags.ENABLE_CONNECTED_DISPLAYS_PIP.isTrue() && pipTransitionState.isInPip() && i == pipDisplayLayoutState.mDisplayId && i != 0) {
            pipTransitionState.setState(8, null);
            pipTransitionState.setState(9, null);
            pipDisplayLayoutState.setDisplayId(0);
            pipDisplayLayoutState.mDisplayLayout.set(this.mDisplayController.getDisplayLayout(0));
        }
    }

    public final void onPipResourceDimensionsChanged$1() {
        PipAnimationListener pipAnimationListener = this.mPipRecentsAnimationListener;
        if (pipAnimationListener != null) {
            PipSurfaceTransactionHelper pipSurfaceTransactionHelper = this.mPipSurfaceTransactionHelper;
            pipSurfaceTransactionHelper.getClass();
            IPipAnimationListener$PipResources iPipAnimationListener$PipResources = new IPipAnimationListener$PipResources();
            iPipAnimationListener$PipResources.cornerRadius = pipSurfaceTransactionHelper.mCornerRadius;
            iPipAnimationListener$PipResources.shadowRadius = pipSurfaceTransactionHelper.mShadowRadius;
            iPipAnimationListener$PipResources.boxShadowSettings = null;
            iPipAnimationListener$PipResources.borderSettings = null;
            pipAnimationListener.onPipResourceDimensionsChanged(iPipAnimationListener$PipResources);
        }
    }

    @Override // com.android.wm.shell.pip2.phone.PipTransitionState.PipTransitionStateChangedListener
    public final void onPipTransitionStateChanged(int i, int i2, Bundle bundle) {
        ComponentName componentName;
        PipScheduler pipScheduler = this.mPipScheduler;
        PipAppOpsListener pipAppOpsListener = this.mPipAppOpsListener;
        PipUiEventLogger pipUiEventLogger = this.mPipUiEventLogger;
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        if (i2 == 1) {
            Preconditions.checkState(bundle != null, "No extra bundle for " + pipTransitionState);
            SurfaceControl surfaceControl = (SurfaceControl) bundle.getParcelable("swipe_to_pip_overlay", SurfaceControl.class);
            Rect rect = (Rect) bundle.getParcelable("pip_app_bounds", Rect.class);
            Preconditions.checkState(rect != null, "App bounds can't be null for " + pipTransitionState);
            pipTransitionState.mInSwipePipToHomeTransition = true;
            if (surfaceControl == null || rect.isEmpty()) {
                return;
            }
            pipTransitionState.mSwipePipToHomeOverlay = surfaceControl;
            pipTransitionState.mSwipePipToHomeAppBounds.set(rect);
            return;
        }
        if (i2 == 9) {
            pipAppOpsListener.mAppOpsManager.stopWatchingMode(pipAppOpsListener.mAppOpsChangedListener);
            pipUiEventLogger.setTaskInfo(null);
            Iterator it = this.mOnIsInPipStateChangedListeners.iterator();
            while (it.hasNext()) {
                ((Consumer) it.next()).accept(Boolean.FALSE);
            }
            return;
        }
        if (i2 == 4) {
            TaskInfo taskInfo = pipTransitionState.mPipTaskInfo;
            if (taskInfo != null && (componentName = taskInfo.topActivity) != null) {
                pipAppOpsListener.mAppOpsManager.startWatchingMode(67, componentName.getPackageName(), pipAppOpsListener.mAppOpsChangedListener);
                pipUiEventLogger.setTaskInfo(taskInfo);
                PipMediaController pipMediaController = this.mMediaController;
                MediaSessionManager mediaSessionManager = pipMediaController.mMediaSessionManager;
                mediaSessionManager.getClass();
                pipMediaController.resolveActiveMediaController(mediaSessionManager.getActiveSessionsForUser(null, UserHandle.CURRENT));
            }
            if (pipTransitionState.mInSwipePipToHomeTransition) {
                pipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_AUTO_ENTER);
                pipTransitionState.mInSwipePipToHomeTransition = false;
                pipTransitionState.mSwipePipToHomeOverlay = null;
                pipTransitionState.mSwipePipToHomeAppBounds.setEmpty();
            } else if (taskInfo == null || taskInfo.launchIntoPipHostTaskId == -1) {
                pipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_ENTER);
            } else {
                pipUiEventLogger.log(PipUiEventLogger.PipUiEventEnum.PICTURE_IN_PICTURE_ENTER_CONTENT_PIP);
            }
            Iterator it2 = this.mOnIsInPipStateChangedListeners.iterator();
            while (it2.hasNext()) {
                ((Consumer) it2.next()).accept(Boolean.TRUE);
            }
            return;
        }
        if (i2 == 5) {
            boolean z = bundle.getBoolean("display_change_pip_bounds_update");
            this.mWaitingToPlayDisplayChangeBoundsUpdate = z;
            if (z) {
                pipScheduler.scheduleAnimateResizePip(this.mPipBoundsState.getBounds(), false, 0);
                return;
            }
            return;
        }
        if (i2 == 6 && this.mWaitingToPlayDisplayChangeBoundsUpdate) {
            this.mWaitingToPlayDisplayChangeBoundsUpdate = false;
            SurfaceControl.Transaction transaction = (SurfaceControl.Transaction) bundle.getParcelable("pip_start_tx", SurfaceControl.Transaction.class);
            SurfaceControl.Transaction transaction2 = (SurfaceControl.Transaction) bundle.getParcelable("pip_finish_tx", SurfaceControl.Transaction.class);
            Rect rect2 = (Rect) bundle.getParcelable("pip_dest_bounds", Rect.class);
            SurfaceControl surfaceControl2 = pipTransitionState.mPinnedTaskLeash;
            transaction.merge(transaction2);
            transaction.setPosition(surfaceControl2, rect2.left, rect2.top);
            PipSurfaceTransactionHelper pipSurfaceTransactionHelper = this.mPipSurfaceTransactionHelper;
            pipSurfaceTransactionHelper.round(transaction, surfaceControl2, true);
            pipSurfaceTransactionHelper.shadow(transaction, surfaceControl2, true);
            pipSurfaceTransactionHelper.round(transaction2, surfaceControl2, true);
            pipSurfaceTransactionHelper.shadow(transaction2, surfaceControl2, true);
            transaction.apply();
            pipScheduler.scheduleFinishPipBoundsChange(rect2);
        }
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public final void onThemeChanged() {
        Context context = this.mContext;
        this.mPipDisplayLayoutState.mDisplayLayout.set(new DisplayLayout(context, context.getDisplay()));
    }

    public void updateBoundsOnDisplayChange(float f) {
        PipTouchHandler pipTouchHandler = this.mPipTouchHandler;
        PipDisplayLayoutState pipDisplayLayoutState = this.mPipDisplayLayoutState;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        pipBoundsState.updateMinMaxSize(pipBoundsState.mAspectRatio);
        float f2 = pipBoundsState.mBoundsScale;
        Rect rect = new Rect(0, 0, (int) Math.ceil(pipBoundsState.mMaxSize.x * f2), (int) Math.ceil(pipBoundsState.mMaxSize.y * f2));
        int iWidth = rect.width();
        Point point = pipBoundsState.mMinSize;
        int i = point.x;
        if (iWidth < i) {
            rect.set(0, 0, i, point.y);
        }
        if (pipBoundsState.isStashed()) {
            DisplayCutout displayCutout = pipBoundsState.mPipDisplayLayoutState.getDisplayLayout().mCutout;
            if ((pipBoundsState.mStashedState == 1 && displayCutout != null && !displayCutout.getBoundingRectLeft().isEmpty()) || (pipBoundsState.mStashedState == 2 && displayCutout != null && !displayCutout.getBoundingRectRight().isEmpty())) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 3400345465192987430L, 0, null);
                }
                pipBoundsState.setStashed(0);
            }
        }
        PipBoundsAlgorithm pipBoundsAlgorithm = this.mPipBoundsAlgorithm;
        PipSnapAlgorithm pipSnapAlgorithm = pipBoundsAlgorithm.mSnapAlgorithm;
        Rect movementBounds = pipBoundsAlgorithm.getMovementBounds(rect);
        int i2 = pipBoundsState.mStashedState;
        int i3 = pipBoundsState.mStashOffset;
        Rect displayBounds = pipDisplayLayoutState.getDisplayBounds();
        Rect rect2 = pipDisplayLayoutState.getDisplayLayout().mStableInsets;
        pipSnapAlgorithm.getClass();
        PipSnapAlgorithm.applySnapFraction(rect, movementBounds, f, i2, i3, displayBounds, rect2);
        pipBoundsState.setBounds(rect);
        pipTouchHandler.updateMovementBounds();
        pipTouchHandler.mPipResizeGestureHandler.mUserResizeBounds.set(rect);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IPipImpl extends IPip$Stub implements ExternalInterfaceBinder {
        public PipController mController;
        public SingleInstanceRemoteListener mListener;
        public AnonymousClass1 mPipAnimationListener;

        /* JADX INFO: renamed from: com.android.wm.shell.pip2.phone.PipController$IPipImpl$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements PipAnimationListener {
            public /* synthetic */ IPipImpl this$0;

            @Override // com.android.wm.shell.pip2.phone.PipController.PipAnimationListener
            public final void onPipAnimationStarted() {
                IInterface iInterface = this.this$0.mListener.mListener;
                if (iInterface == null) {
                    Slog.e("SingleInstanceRemoteListener", "Failed remote call on null listener");
                    return;
                }
                try {
                    ((IPipAnimationListener$Stub$Proxy) iInterface).onPipAnimationStarted();
                } catch (RemoteException e) {
                    Slog.e("SingleInstanceRemoteListener", "Failed remote call", e);
                }
            }

            @Override // com.android.wm.shell.pip2.phone.PipController.PipAnimationListener
            public final void onPipResourceDimensionsChanged(IPipAnimationListener$PipResources iPipAnimationListener$PipResources) {
                IInterface iInterface = this.this$0.mListener.mListener;
                if (iInterface == null) {
                    Slog.e("SingleInstanceRemoteListener", "Failed remote call on null listener");
                    return;
                }
                try {
                    ((IPipAnimationListener$Stub$Proxy) iInterface).onPipResourceDimensionsChanged(iPipAnimationListener$PipResources);
                } catch (RemoteException e) {
                    Slog.e("SingleInstanceRemoteListener", "Failed remote call", e);
                }
            }
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public final void invalidate() {
            this.mController = null;
            this.mListener.unregister();
        }

        @Override // com.android.wm.shell.common.pip.IPip$Stub
        public final void setLauncherAppIconSize(int i) {
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda1 pipController$IPipImpl$$ExternalSyntheticLambda1 = new PipController$IPipImpl$$ExternalSyntheticLambda1();
            pipController$IPipImpl$$ExternalSyntheticLambda1.f$0 = i;
            VarHandle.storeStoreFence();
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(pipController, "setLauncherAppIconSize", pipController$IPipImpl$$ExternalSyntheticLambda1, false);
        }

        @Override // com.android.wm.shell.common.pip.IPip$Stub
        public final void setLauncherKeepClearAreaHeight(int i, boolean z) {
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda2 pipController$IPipImpl$$ExternalSyntheticLambda2 = new PipController$IPipImpl$$ExternalSyntheticLambda2();
            pipController$IPipImpl$$ExternalSyntheticLambda2.f$0 = z;
            pipController$IPipImpl$$ExternalSyntheticLambda2.f$1 = i;
            VarHandle.storeStoreFence();
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(pipController, "setLauncherKeepClearAreaHeight", pipController$IPipImpl$$ExternalSyntheticLambda2, false);
        }

        @Override // com.android.wm.shell.common.pip.IPip$Stub
        public final void setPipAnimationListener(IPipAnimationListener$Stub$Proxy iPipAnimationListener$Stub$Proxy) {
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda3 pipController$IPipImpl$$ExternalSyntheticLambda3 = new PipController$IPipImpl$$ExternalSyntheticLambda3();
            pipController$IPipImpl$$ExternalSyntheticLambda3.f$0 = this;
            pipController$IPipImpl$$ExternalSyntheticLambda3.f$1 = iPipAnimationListener$Stub$Proxy;
            VarHandle.storeStoreFence();
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(pipController, "setPipAnimationListener", pipController$IPipImpl$$ExternalSyntheticLambda3, false);
        }

        @Override // com.android.wm.shell.common.pip.IPip$Stub
        public final Rect startSwipePipToHome(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect) {
            Rect[] rectArr = new Rect[1];
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda0 pipController$IPipImpl$$ExternalSyntheticLambda0 = new PipController$IPipImpl$$ExternalSyntheticLambda0(1);
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$1 = rectArr;
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$3 = runningTaskInfo;
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$0 = i;
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$4 = rect;
            VarHandle.storeStoreFence();
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(pipController, "startSwipePipToHome", pipController$IPipImpl$$ExternalSyntheticLambda0, true);
            return rectArr[0];
        }

        @Override // com.android.wm.shell.common.pip.IPip$Stub
        public final void stopSwipePipToHome(int i, ComponentName componentName, Rect rect, SurfaceControl surfaceControl, Rect rect2, Rect rect3) {
            if (surfaceControl != null) {
                surfaceControl.setUnreleasedWarningCallSite("PipController.stopSwipePipToHome");
            }
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda0 pipController$IPipImpl$$ExternalSyntheticLambda0 = new PipController$IPipImpl$$ExternalSyntheticLambda0(0);
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$0 = i;
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$1 = componentName;
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$3 = surfaceControl;
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$4 = rect2;
            VarHandle.storeStoreFence();
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(pipController, "stopSwipePipToHome", pipController$IPipImpl$$ExternalSyntheticLambda0, false);
        }

        @Override // com.android.wm.shell.common.pip.IPip$Stub
        public final void setPipAnimationTypeToAlpha() {
        }

        @Override // com.android.wm.shell.common.pip.IPip$Stub
        public final void abortSwipePipToHome(int i, ComponentName componentName) {
        }

        @Override // com.android.wm.shell.common.pip.IPip$Stub
        public final void setShelfHeight(int i, boolean z) {
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PipImpl implements Pip {
        public /* synthetic */ PipController this$0;

        @Override // com.android.wm.shell.pip.Pip
        public final void addOnIsInPipStateChangedListener(Consumer consumer) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            PipController$PipImpl$$ExternalSyntheticLambda0 pipController$PipImpl$$ExternalSyntheticLambda0 = new PipController$PipImpl$$ExternalSyntheticLambda0(2);
            pipController$PipImpl$$ExternalSyntheticLambda0.f$0 = this;
            pipController$PipImpl$$ExternalSyntheticLambda0.f$1 = consumer;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pipController$PipImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.pip.Pip
        public final void addPipExclusionBoundsChangeListener(Consumer consumer) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            PipController$PipImpl$$ExternalSyntheticLambda0 pipController$PipImpl$$ExternalSyntheticLambda0 = new PipController$PipImpl$$ExternalSyntheticLambda0(0);
            pipController$PipImpl$$ExternalSyntheticLambda0.f$0 = this;
            pipController$PipImpl$$ExternalSyntheticLambda0.f$1 = consumer;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pipController$PipImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.pip.Pip
        public final void removeOnIsInPipStateChangedListener(EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda2) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            PipController$PipImpl$$ExternalSyntheticLambda0 pipController$PipImpl$$ExternalSyntheticLambda0 = new PipController$PipImpl$$ExternalSyntheticLambda0(3);
            pipController$PipImpl$$ExternalSyntheticLambda0.f$0 = this;
            pipController$PipImpl$$ExternalSyntheticLambda0.f$1 = edgeBackGestureHandler$$ExternalSyntheticLambda2;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pipController$PipImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.pip.Pip
        public final void removePipExclusionBoundsChangeListener(Consumer consumer) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            PipController$PipImpl$$ExternalSyntheticLambda0 pipController$PipImpl$$ExternalSyntheticLambda0 = new PipController$PipImpl$$ExternalSyntheticLambda0(1);
            pipController$PipImpl$$ExternalSyntheticLambda0.f$0 = this;
            pipController$PipImpl$$ExternalSyntheticLambda0.f$1 = consumer;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pipController$PipImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.pip.Pip
        public final void showPictureInPictureMenu() {
        }

        @Override // com.android.wm.shell.pip.Pip
        public final void onSystemUiStateChanged(long j, boolean z) {
        }
    }
}
