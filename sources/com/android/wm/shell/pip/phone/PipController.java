package com.android.wm.shell.pip.phone;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.media.session.MediaSessionManager;
import android.os.Binder;
import android.os.Handler;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.os.UserHandle;
import android.util.ArraySet;
import android.util.Size;
import android.util.Slog;
import android.view.IWindowManager;
import android.view.InsetsState;
import android.view.SurfaceControl;
import android.view.WindowManagerGlobal;
import android.window.WindowContainerTransaction;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.protolog.ProtoLogImpl_1322769534;
import com.android.systemui.navigationbar.gestural.EdgeBackGestureHandler$$ExternalSyntheticLambda2;
import com.android.systemui.wmshell.WMShell;
import com.android.wm.shell.R;
import com.android.wm.shell.WindowManagerShellWrapper;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ExternalInterfaceBinder;
import com.android.wm.shell.common.FloatingContentCoordinator;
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
import com.android.wm.shell.common.pip.PipMediaController$mSessionsChangedListener$1;
import com.android.wm.shell.common.pip.PipSnapAlgorithm;
import com.android.wm.shell.common.pip.PipUtils;
import com.android.wm.shell.onehanded.OneHandedTransitionCallback;
import com.android.wm.shell.pip.PinnedStackListenerForwarder;
import com.android.wm.shell.pip.Pip;
import com.android.wm.shell.pip.PipAnimationController;
import com.android.wm.shell.pip.PipParamsChangedForwarder;
import com.android.wm.shell.pip.PipSurfaceTransactionHelper;
import com.android.wm.shell.pip.PipTaskOrganizer;
import com.android.wm.shell.pip.PipTransitionController;
import com.android.wm.shell.pip.PipTransitionState;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import com.android.wm.shell.shared.pip.PipFlags;
import com.android.wm.shell.splitscreen.SplitScreenController;
import com.android.wm.shell.sysui.ConfigurationChangeListener;
import com.android.wm.shell.sysui.KeyguardChangeListener;
import com.android.wm.shell.sysui.ShellCommandHandler;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.UserChangeListener;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.Lazy;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class PipController implements PipTransitionController.PipTransitionCallback, RemoteCallable, ConfigurationChangeListener, KeyguardChangeListener, UserChangeListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public static final long PIP_KEEP_CLEAR_AREAS_DELAY = SystemProperties.getLong("persist.wm.debug.pip_keep_clear_areas_delay", 200);
    public PipAppOpsListener mAppOpsListener;
    public Context mContext;
    public DisplayController mDisplayController;
    public DisplayInsetsController mDisplayInsetsController;
    DisplayController.OnDisplaysChangedListener mDisplaysChangedListener;
    public PipController$$ExternalSyntheticLambda3 mEnableTouchCallback;
    public int mEnterAnimationDuration;
    public Handler mHandler;
    public boolean mIsInFixedRotation;
    public boolean mIsKeyguardShowingOrAnimating;
    public ShellExecutor mMainExecutor;
    public PipMediaController mMediaController;
    public PhonePipMenuController mMenuController;
    public PipController$$ExternalSyntheticLambda3 mMovePipInResponseToKeepClearAreasChangeCallback;
    public List mOnIsInPipStateChangedListeners;
    public Optional mOneHandedController;
    public PipAnimationListener mPinnedStackAnimationRecentsCallback;
    public PipControllerPinnedTaskListener mPinnedTaskListener;
    public PipAnimationController mPipAnimationController;
    public PipBoundsAlgorithm mPipBoundsAlgorithm;
    public PipBoundsState mPipBoundsState;
    public PipDisplayLayoutState mPipDisplayLayoutState;
    public PipInputConsumer mPipInputConsumer;
    public PhonePipKeepClearAlgorithm mPipKeepClearAlgorithm;
    public PipParamsChangedForwarder mPipParamsChangedForwarder;
    public PipSurfaceTransactionHelper mPipSurfaceTransactionHelper;
    public PipTaskOrganizer mPipTaskOrganizer;
    public PipTransitionController mPipTransitionController;
    public PipTransitionState mPipTransitionState;
    public PipController$$ExternalSyntheticLambda13 mRotationController;
    public ShellCommandHandler mShellCommandHandler;
    public ShellController mShellController;
    public TabletopModeController mTabletopModeController;
    public TaskStackListenerImpl mTaskStackListener;
    public Rect mTmpInsetBounds;
    public PipTouchHandler mTouchHandler;
    public WindowManagerShellWrapper mWindowManagerShellWrapper;

    /* JADX INFO: renamed from: com.android.wm.shell.pip.phone.PipController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DisplayController.OnDisplaysChangedListener {
        public /* synthetic */ PipController this$0;

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onDisplayAdded(int i) {
            PipController pipController = this.this$0;
            if (i != pipController.mPipDisplayLayoutState.mDisplayId) {
                return;
            }
            pipController.onDisplayChanged(pipController.mDisplayController.getDisplayLayout(i), true);
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onDisplayConfigurationChanged(int i, Configuration configuration) {
            PipController pipController = this.this$0;
            if (i != pipController.mPipDisplayLayoutState.mDisplayId) {
                return;
            }
            pipController.onDisplayChanged(pipController.mDisplayController.getDisplayLayout(i), true);
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onFixedRotationFinished() {
            this.this$0.mIsInFixedRotation = false;
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onFixedRotationStarted(int i) {
            this.this$0.mIsInFixedRotation = true;
        }

        @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
        public final void onKeepClearAreasChanged(int i, Set set, Set set2) {
            PipController pipController = this.this$0;
            PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda3 = pipController.mMovePipInResponseToKeepClearAreasChangeCallback;
            ShellExecutor shellExecutor = pipController.mMainExecutor;
            if (pipController.mPipDisplayLayoutState.mDisplayId == i) {
                PipBoundsState pipBoundsState = pipController.mPipBoundsState;
                ((ArraySet) pipBoundsState.mRestrictedKeepClearAreas).clear();
                ((ArraySet) pipBoundsState.mRestrictedKeepClearAreas).addAll(set);
                ((ArraySet) pipBoundsState.mUnrestrictedKeepClearAreas).clear();
                ((ArraySet) pipBoundsState.mUnrestrictedKeepClearAreas).addAll(set2);
                ((HandlerExecutor) shellExecutor).removeCallbacks(pipController$$ExternalSyntheticLambda3);
                ((HandlerExecutor) shellExecutor).executeDelayed(pipController$$ExternalSyntheticLambda3, PipController.PIP_KEEP_CLEAR_AREAS_DELAY);
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -5881928171608984360L, 0, String.valueOf(set), String.valueOf(set2));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.pip.phone.PipController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements TaskStackListenerCallback {
        public /* synthetic */ PipController this$0;

        @Override // com.android.wm.shell.common.TaskStackListenerCallback
        public final void onActivityPinned(String str) {
            PipController pipController = this.this$0;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -26415654613861651L, 0, String.valueOf(str));
            }
            PipTouchHandler pipTouchHandler = pipController.mTouchHandler;
            pipTouchHandler.mPipDismissTargetHandler.createOrUpdateDismissTarget();
            PipResizeGestureHandler pipResizeGestureHandler = pipTouchHandler.mPipResizeGestureHandler;
            pipResizeGestureHandler.mIsAttached = true;
            pipResizeGestureHandler.updateIsEnabled();
            FloatingContentCoordinator floatingContentCoordinator = pipTouchHandler.mFloatingContentCoordinator;
            PipMotionHelper pipMotionHelper = pipTouchHandler.mMotionHelper;
            floatingContentCoordinator.updateContentBounds();
            floatingContentCoordinator.allContentBounds.put(pipMotionHelper, pipMotionHelper.getFloatingBoundsOnScreen());
            floatingContentCoordinator.maybeMoveConflictingContent(pipMotionHelper);
            PipMediaController pipMediaController = pipController.mMediaController;
            MediaSessionManager mediaSessionManager = pipMediaController.mMediaSessionManager;
            mediaSessionManager.getClass();
            pipMediaController.resolveActiveMediaController(mediaSessionManager.getActiveSessionsForUser(null, UserHandle.CURRENT));
            PipAppOpsListener pipAppOpsListener = pipController.mAppOpsListener;
            pipAppOpsListener.mAppOpsManager.startWatchingMode(67, str, pipAppOpsListener.mAppOpsChangedListener);
            pipController.mPipInputConsumer.registerInputConsumer();
        }

        @Override // com.android.wm.shell.common.TaskStackListenerCallback
        public final void onActivityRestartAttempt(ActivityManager.RunningTaskInfo runningTaskInfo, boolean z, boolean z2) {
            PipController pipController = this.this$0;
            PipTouchHandler pipTouchHandler = pipController.mTouchHandler;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 2590835325021008847L, 12, String.valueOf(runningTaskInfo.topActivity), Boolean.valueOf(z2));
            }
            if (runningTaskInfo.getWindowingMode() == 2 && z2) {
                PipTaskOrganizer pipTaskOrganizer = pipController.mPipTaskOrganizer;
                if (pipTaskOrganizer.mSplitScreenOptional.isPresent() && ((SplitScreenController) pipTaskOrganizer.mSplitScreenOptional.get()).isLaunchToSplit(runningTaskInfo)) {
                    pipTouchHandler.mMotionHelper.expandLeavePip$1(false, true);
                } else {
                    pipTouchHandler.mMotionHelper.expandLeavePip$1(z, false);
                }
            }
        }

        @Override // com.android.wm.shell.common.TaskStackListenerCallback
        public final void onActivityUnpinned() {
            PipController pipController = this.this$0;
            ComponentName componentName = (ComponentName) PipUtils.getTopPipActivity(pipController.mContext).first;
            int i = 1;
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 6066697896891529186L, 0, String.valueOf(componentName));
            }
            PipTouchHandler pipTouchHandler = pipController.mTouchHandler;
            if (componentName == null) {
                pipTouchHandler.mPipDismissTargetHandler.cleanUpDismissTarget();
                FloatingContentCoordinator floatingContentCoordinator = pipTouchHandler.mFloatingContentCoordinator;
                floatingContentCoordinator.allContentBounds.remove(pipTouchHandler.mMotionHelper);
            }
            PipResizeGestureHandler pipResizeGestureHandler = pipTouchHandler.mPipResizeGestureHandler;
            pipResizeGestureHandler.mIsAttached = false;
            pipResizeGestureHandler.mUserResizeBounds.setEmpty();
            pipResizeGestureHandler.updateIsEnabled();
            PipAppOpsListener pipAppOpsListener = pipController.mAppOpsListener;
            pipAppOpsListener.mAppOpsManager.stopWatchingMode(pipAppOpsListener.mAppOpsChangedListener);
            PipInputConsumer pipInputConsumer = pipController.mPipInputConsumer;
            if (pipInputConsumer.mInputEventReceiver == null) {
                return;
            }
            try {
                pipInputConsumer.mWindowManager.destroyInputConsumer(pipInputConsumer.mToken, 0);
            } catch (RemoteException e) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                    ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2654699908319398243L, 0, "PipInputConsumer", String.valueOf(e));
                }
            }
            pipInputConsumer.mInputEventReceiver.dispose();
            pipInputConsumer.mInputEventReceiver = null;
            ShellExecutor shellExecutor = pipInputConsumer.mMainExecutor;
            PipInputConsumer$$ExternalSyntheticLambda1 pipInputConsumer$$ExternalSyntheticLambda1 = new PipInputConsumer$$ExternalSyntheticLambda1(i);
            pipInputConsumer$$ExternalSyntheticLambda1.f$0 = pipInputConsumer;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pipInputConsumer$$ExternalSyntheticLambda1);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.pip.phone.PipController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 {
        public /* synthetic */ PipController this$0;
    }

    /* JADX INFO: renamed from: com.android.wm.shell.pip.phone.PipController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements DisplayInsetsController.OnInsetsChangedListener {
        public /* synthetic */ PipController this$0;

        @Override // com.android.wm.shell.common.DisplayInsetsController.OnInsetsChangedListener
        public final void insetsChanged(InsetsState insetsState) {
            PipController pipController = this.this$0;
            DisplayLayout displayLayout = pipController.mDisplayController.getDisplayLayout(pipController.mPipDisplayLayoutState.mDisplayId);
            if (displayLayout == null) {
                if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
                    ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -6947857911936697226L, 1, Long.valueOf(r1.mDisplayId));
                    return;
                }
                return;
            }
            if (pipController.mIsInFixedRotation || pipController.mIsKeyguardShowingOrAnimating || displayLayout.mRotation != pipController.mPipBoundsState.mPipDisplayLayoutState.getDisplayLayout().mRotation) {
                return;
            }
            ShellExecutor shellExecutor = pipController.mMainExecutor;
            PipController$4$$ExternalSyntheticLambda0 pipController$4$$ExternalSyntheticLambda0 = new PipController$4$$ExternalSyntheticLambda0(0);
            pipController$4$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).executeDelayed(pipController$4$$ExternalSyntheticLambda0, PipController.PIP_KEEP_CLEAR_AREAS_DELAY);
        }
    }

    /* JADX INFO: renamed from: com.android.wm.shell.pip.phone.PipController$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements OneHandedTransitionCallback {
        public /* synthetic */ PipController this$0;

        @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
        public final void onStartFinished(Rect rect) {
            this.this$0.mTouchHandler.mPipResizeGestureHandler.mOhmOffset = rect.top;
        }

        @Override // com.android.wm.shell.onehanded.OneHandedTransitionCallback
        public final void onStopFinished(Rect rect) {
            this.this$0.mTouchHandler.mPipResizeGestureHandler.mOhmOffset = rect.top;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class IPipImpl extends IPip$Stub implements ExternalInterfaceBinder {
        public PipController mController;
        public SingleInstanceRemoteListener mListener;
        public AnonymousClass1 mPipAnimationListener;

        /* JADX INFO: renamed from: com.android.wm.shell.pip.phone.PipController$IPipImpl$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements PipAnimationListener {
            public /* synthetic */ IPipImpl this$0;

            @Override // com.android.wm.shell.pip.phone.PipController.PipAnimationListener
            public final void onExpandPip() {
                IInterface iInterface = this.this$0.mListener.mListener;
                if (iInterface == null) {
                    Slog.e("SingleInstanceRemoteListener", "Failed remote call on null listener");
                    return;
                }
                try {
                    IPipAnimationListener$Stub$Proxy iPipAnimationListener$Stub$Proxy = (IPipAnimationListener$Stub$Proxy) iInterface;
                    Parcel parcelObtain = Parcel.obtain(iPipAnimationListener$Stub$Proxy.mRemote);
                    try {
                        parcelObtain.writeInterfaceToken("com.android.wm.shell.common.pip.IPipAnimationListener");
                        iPipAnimationListener$Stub$Proxy.mRemote.transact(3, parcelObtain, null, 1);
                        parcelObtain.recycle();
                    } catch (Throwable th) {
                        parcelObtain.recycle();
                        throw th;
                    }
                } catch (RemoteException e) {
                    Slog.e("SingleInstanceRemoteListener", "Failed remote call", e);
                }
            }

            @Override // com.android.wm.shell.pip.phone.PipController.PipAnimationListener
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

            @Override // com.android.wm.shell.pip.phone.PipController.PipAnimationListener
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

        @Override // com.android.wm.shell.common.pip.IPip$Stub
        public final void abortSwipePipToHome(int i, ComponentName componentName) {
            PipController pipController = this.mController;
            PipController$$ExternalSyntheticLambda8 pipController$$ExternalSyntheticLambda8 = new PipController$$ExternalSyntheticLambda8(2);
            pipController$$ExternalSyntheticLambda8.f$0 = componentName;
            VarHandle.storeStoreFence();
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(pipController, "abortSwipePipToHome", pipController$$ExternalSyntheticLambda8, false);
        }

        @Override // com.android.wm.shell.common.ExternalInterfaceBinder
        public final void invalidate() {
            this.mController = null;
            this.mListener.unregister();
        }

        @Override // com.android.wm.shell.common.pip.IPip$Stub
        public final void setLauncherAppIconSize(int i) {
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda5 pipController$IPipImpl$$ExternalSyntheticLambda5 = new PipController$IPipImpl$$ExternalSyntheticLambda5();
            pipController$IPipImpl$$ExternalSyntheticLambda5.f$0 = i;
            VarHandle.storeStoreFence();
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(pipController, "setLauncherAppIconSize", pipController$IPipImpl$$ExternalSyntheticLambda5, false);
        }

        @Override // com.android.wm.shell.common.pip.IPip$Stub
        public final void setLauncherKeepClearAreaHeight(int i, boolean z) {
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda6 pipController$IPipImpl$$ExternalSyntheticLambda6 = new PipController$IPipImpl$$ExternalSyntheticLambda6(1);
            pipController$IPipImpl$$ExternalSyntheticLambda6.f$0 = z;
            pipController$IPipImpl$$ExternalSyntheticLambda6.f$1 = i;
            VarHandle.storeStoreFence();
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(pipController, "setLauncherKeepClearAreaHeight", pipController$IPipImpl$$ExternalSyntheticLambda6, false);
        }

        @Override // com.android.wm.shell.common.pip.IPip$Stub
        public final void setPipAnimationListener(IPipAnimationListener$Stub$Proxy iPipAnimationListener$Stub$Proxy) {
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda9 pipController$IPipImpl$$ExternalSyntheticLambda9 = new PipController$IPipImpl$$ExternalSyntheticLambda9();
            pipController$IPipImpl$$ExternalSyntheticLambda9.f$0 = this;
            pipController$IPipImpl$$ExternalSyntheticLambda9.f$1 = iPipAnimationListener$Stub$Proxy;
            VarHandle.storeStoreFence();
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(pipController, "setPipAnimationListener", pipController$IPipImpl$$ExternalSyntheticLambda9, false);
        }

        @Override // com.android.wm.shell.common.pip.IPip$Stub
        public final void setPipAnimationTypeToAlpha() {
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(this.mController, "setPipAnimationTypeToAlpha", new PipController$IPipImpl$$ExternalSyntheticLambda2(0), false);
        }

        @Override // com.android.wm.shell.common.pip.IPip$Stub
        public final void setShelfHeight(int i, boolean z) {
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda6 pipController$IPipImpl$$ExternalSyntheticLambda6 = new PipController$IPipImpl$$ExternalSyntheticLambda6(0);
            pipController$IPipImpl$$ExternalSyntheticLambda6.f$0 = z;
            pipController$IPipImpl$$ExternalSyntheticLambda6.f$1 = i;
            VarHandle.storeStoreFence();
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(pipController, "setShelfHeight", pipController$IPipImpl$$ExternalSyntheticLambda6, false);
        }

        @Override // com.android.wm.shell.common.pip.IPip$Stub
        public final Rect startSwipePipToHome(ActivityManager.RunningTaskInfo runningTaskInfo, int i, Rect rect) {
            Rect[] rectArr = new Rect[1];
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda1 pipController$IPipImpl$$ExternalSyntheticLambda1 = new PipController$IPipImpl$$ExternalSyntheticLambda1();
            pipController$IPipImpl$$ExternalSyntheticLambda1.f$0 = rectArr;
            pipController$IPipImpl$$ExternalSyntheticLambda1.f$1 = runningTaskInfo;
            pipController$IPipImpl$$ExternalSyntheticLambda1.f$2 = i;
            pipController$IPipImpl$$ExternalSyntheticLambda1.f$3 = rect;
            VarHandle.storeStoreFence();
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(pipController, "startSwipePipToHome", pipController$IPipImpl$$ExternalSyntheticLambda1, true);
            return rectArr[0];
        }

        @Override // com.android.wm.shell.common.pip.IPip$Stub
        public final void stopSwipePipToHome(int i, ComponentName componentName, Rect rect, SurfaceControl surfaceControl, Rect rect2, Rect rect3) {
            if (surfaceControl != null) {
                surfaceControl.setUnreleasedWarningCallSite("PipController.stopSwipePipToHome");
            }
            PipController pipController = this.mController;
            PipController$IPipImpl$$ExternalSyntheticLambda0 pipController$IPipImpl$$ExternalSyntheticLambda0 = new PipController$IPipImpl$$ExternalSyntheticLambda0();
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$0 = i;
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$1 = componentName;
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$2 = rect;
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$3 = surfaceControl;
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$4 = rect2;
            pipController$IPipImpl$$ExternalSyntheticLambda0.f$5 = rect3;
            VarHandle.storeStoreFence();
            ExternalInterfaceBinder.executeRemoteCallWithTaskPermission(pipController, "stopSwipePipToHome", pipController$IPipImpl$$ExternalSyntheticLambda0, false);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    interface PipAnimationListener {
        void onExpandPip();

        void onPipAnimationStarted();

        void onPipResourceDimensionsChanged(IPipAnimationListener$PipResources iPipAnimationListener$PipResources);
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PipControllerPinnedTaskListener {
        public /* synthetic */ PipController this$0;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PipImpl implements Pip {
        public /* synthetic */ PipController this$0;

        @Override // com.android.wm.shell.pip.Pip
        public final void addOnIsInPipStateChangedListener(Consumer consumer) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            PipController$$ExternalSyntheticLambda10 pipController$$ExternalSyntheticLambda10 = new PipController$$ExternalSyntheticLambda10(1);
            pipController$$ExternalSyntheticLambda10.f$0 = this;
            pipController$$ExternalSyntheticLambda10.f$1 = consumer;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pipController$$ExternalSyntheticLambda10);
        }

        @Override // com.android.wm.shell.pip.Pip
        public final void addPipExclusionBoundsChangeListener(Consumer consumer) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            PipController$$ExternalSyntheticLambda10 pipController$$ExternalSyntheticLambda10 = new PipController$$ExternalSyntheticLambda10(3);
            pipController$$ExternalSyntheticLambda10.f$0 = this;
            pipController$$ExternalSyntheticLambda10.f$1 = consumer;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pipController$$ExternalSyntheticLambda10);
        }

        @Override // com.android.wm.shell.pip.Pip
        public final void onSystemUiStateChanged(long j, boolean z) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            PipController$PipImpl$$ExternalSyntheticLambda0 pipController$PipImpl$$ExternalSyntheticLambda0 = new PipController$PipImpl$$ExternalSyntheticLambda0();
            pipController$PipImpl$$ExternalSyntheticLambda0.f$0 = this;
            pipController$PipImpl$$ExternalSyntheticLambda0.f$1 = z;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pipController$PipImpl$$ExternalSyntheticLambda0);
        }

        @Override // com.android.wm.shell.pip.Pip
        public final void registerPipTransitionCallback(WMShell.AnonymousClass7 anonymousClass7, Executor executor) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            PipController$PipImpl$$ExternalSyntheticLambda2 pipController$PipImpl$$ExternalSyntheticLambda2 = new PipController$PipImpl$$ExternalSyntheticLambda2();
            pipController$PipImpl$$ExternalSyntheticLambda2.f$0 = this;
            pipController$PipImpl$$ExternalSyntheticLambda2.f$1 = anonymousClass7;
            pipController$PipImpl$$ExternalSyntheticLambda2.f$2 = executor;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pipController$PipImpl$$ExternalSyntheticLambda2);
        }

        @Override // com.android.wm.shell.pip.Pip
        public final void removeOnIsInPipStateChangedListener(EdgeBackGestureHandler$$ExternalSyntheticLambda2 edgeBackGestureHandler$$ExternalSyntheticLambda2) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            PipController$$ExternalSyntheticLambda10 pipController$$ExternalSyntheticLambda10 = new PipController$$ExternalSyntheticLambda10(4);
            pipController$$ExternalSyntheticLambda10.f$0 = this;
            pipController$$ExternalSyntheticLambda10.f$1 = edgeBackGestureHandler$$ExternalSyntheticLambda2;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pipController$$ExternalSyntheticLambda10);
        }

        @Override // com.android.wm.shell.pip.Pip
        public final void removePipExclusionBoundsChangeListener(Consumer consumer) {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            PipController$$ExternalSyntheticLambda10 pipController$$ExternalSyntheticLambda10 = new PipController$$ExternalSyntheticLambda10(2);
            pipController$$ExternalSyntheticLambda10.f$0 = this;
            pipController$$ExternalSyntheticLambda10.f$1 = consumer;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pipController$$ExternalSyntheticLambda10);
        }

        @Override // com.android.wm.shell.pip.Pip
        public final void showPictureInPictureMenu() {
            ShellExecutor shellExecutor = this.this$0.mMainExecutor;
            PipController$4$$ExternalSyntheticLambda0 pipController$4$$ExternalSyntheticLambda0 = new PipController$4$$ExternalSyntheticLambda0(1);
            pipController$4$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor).execute(pipController$4$$ExternalSyntheticLambda0);
        }
    }

    public static PipImpl create(Context context, ShellInit shellInit, ShellCommandHandler shellCommandHandler, ShellController shellController, DisplayController displayController, PipAnimationController pipAnimationController, PipAppOpsListener pipAppOpsListener, PipBoundsAlgorithm pipBoundsAlgorithm, PhonePipKeepClearAlgorithm phonePipKeepClearAlgorithm, PipBoundsState pipBoundsState, PipDisplayLayoutState pipDisplayLayoutState, PipMediaController pipMediaController, PhonePipMenuController phonePipMenuController, PipTaskOrganizer pipTaskOrganizer, PipTransitionState pipTransitionState, PipTouchHandler pipTouchHandler, PipTransitionController pipTransitionController, WindowManagerShellWrapper windowManagerShellWrapper, TaskStackListenerImpl taskStackListenerImpl, PipParamsChangedForwarder pipParamsChangedForwarder, DisplayInsetsController displayInsetsController, TabletopModeController tabletopModeController, Optional optional, ShellExecutor shellExecutor, Handler handler, PipSurfaceTransactionHelper pipSurfaceTransactionHelper) {
        int i = 3;
        if (!context.getPackageManager().hasSystemFeature("android.software.picture_in_picture")) {
            if (!ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[3]) {
                return null;
            }
            ProtoLogImpl_1322769534.w(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -784520377779406630L, 0, "PipController");
            return null;
        }
        PipController pipController = new PipController();
        pipController.mTmpInsetBounds = new Rect();
        PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda3 = new PipController$$ExternalSyntheticLambda3(1);
        pipController$$ExternalSyntheticLambda3.f$0 = pipController;
        VarHandle.storeStoreFence();
        pipController.mMovePipInResponseToKeepClearAreasChangeCallback = pipController$$ExternalSyntheticLambda3;
        PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda32 = new PipController$$ExternalSyntheticLambda3(2);
        pipController$$ExternalSyntheticLambda32.f$0 = pipController;
        VarHandle.storeStoreFence();
        pipController.mEnableTouchCallback = pipController$$ExternalSyntheticLambda32;
        PipControllerPinnedTaskListener pipControllerPinnedTaskListener = new PipControllerPinnedTaskListener();
        pipControllerPinnedTaskListener.this$0 = pipController;
        VarHandle.storeStoreFence();
        pipController.mPinnedTaskListener = pipControllerPinnedTaskListener;
        pipController.mOnIsInPipStateChangedListeners = new ArrayList();
        PipController$$ExternalSyntheticLambda13 pipController$$ExternalSyntheticLambda13 = new PipController$$ExternalSyntheticLambda13();
        pipController$$ExternalSyntheticLambda13.f$0 = pipController;
        VarHandle.storeStoreFence();
        pipController.mRotationController = pipController$$ExternalSyntheticLambda13;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = pipController;
        VarHandle.storeStoreFence();
        pipController.mDisplaysChangedListener = anonymousClass1;
        pipController.mContext = context;
        pipController.mShellCommandHandler = shellCommandHandler;
        pipController.mShellController = shellController;
        pipController.mHandler = handler;
        PipImpl pipImpl = new PipImpl();
        pipImpl.this$0 = pipController;
        VarHandle.storeStoreFence();
        pipController.mWindowManagerShellWrapper = windowManagerShellWrapper;
        pipController.mDisplayController = displayController;
        pipController.mPipBoundsAlgorithm = pipBoundsAlgorithm;
        pipController.mPipKeepClearAlgorithm = phonePipKeepClearAlgorithm;
        pipController.mPipBoundsState = pipBoundsState;
        pipController.mPipDisplayLayoutState = pipDisplayLayoutState;
        pipController.mPipTaskOrganizer = pipTaskOrganizer;
        pipController.mPipTransitionState = pipTransitionState;
        pipController.mMainExecutor = shellExecutor;
        pipController.mMediaController = pipMediaController;
        pipController.mMenuController = phonePipMenuController;
        pipController.mTouchHandler = pipTouchHandler;
        pipController.mPipAnimationController = pipAnimationController;
        pipController.mAppOpsListener = pipAppOpsListener;
        pipController.mOneHandedController = optional;
        pipController.mPipTransitionController = pipTransitionController;
        pipController.mTaskStackListener = taskStackListenerImpl;
        pipController.mEnterAnimationDuration = context.getResources().getInteger(R.integer.config_pipEnterAnimationDuration);
        pipController.mPipParamsChangedForwarder = pipParamsChangedForwarder;
        pipController.mDisplayInsetsController = displayInsetsController;
        pipController.mTabletopModeController = tabletopModeController;
        pipController.mPipSurfaceTransactionHelper = pipSurfaceTransactionHelper;
        Lazy lazy = PipFlags.isPip2ExperimentEnabled$delegate;
        if (PipFlags.Companion.isPip2ExperimentEnabled()) {
            VarHandle.storeStoreFence();
            return pipImpl;
        }
        PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda33 = new PipController$$ExternalSyntheticLambda3(i);
        pipController$$ExternalSyntheticLambda33.f$0 = pipController;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(pipController$$ExternalSyntheticLambda33, pipController);
        VarHandle.storeStoreFence();
        return pipImpl;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final Context getContext() {
        return this.mContext;
    }

    @Override // com.android.wm.shell.common.RemoteCallable
    public final ShellExecutor getRemoteCallExecutor() {
        return this.mMainExecutor;
    }

    public boolean hasPinnedStackAnimationListener() {
        return this.mPinnedStackAnimationRecentsCallback != null;
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public final void onConfigurationChanged(Configuration configuration) {
        this.mPipBoundsAlgorithm.reloadResources$1(this.mContext);
        PipTouchHandler pipTouchHandler = this.mTouchHandler;
        pipTouchHandler.mPipResizeGestureHandler.reloadResources();
        pipTouchHandler.mMotionHelper.synchronizePinnedStackBounds();
        Resources resources = pipTouchHandler.mContext.getResources();
        pipTouchHandler.mBottomOffsetBufferPx = resources.getDimensionPixelSize(R.dimen.pip_bottom_offset_buffer);
        pipTouchHandler.mImeOffset = resources.getDimensionPixelSize(R.dimen.pip_ime_offset);
        PipDismissTargetHandler pipDismissTargetHandler = pipTouchHandler.mPipDismissTargetHandler;
        pipDismissTargetHandler.updateMagneticTargetSize();
        if (pipTouchHandler.mPipTaskOrganizer.isInPip()) {
            pipDismissTargetHandler.createOrUpdateDismissTarget();
        }
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        pipBoundsState.mStashOffset = pipBoundsState.mContext.getResources().getDimensionPixelSize(R.dimen.pip_stash_offset);
        pipBoundsState.mSizeSpecSource.reloadResources();
        this.mPipDisplayLayoutState.reloadResources();
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public final void onDensityOrFontScaleChanged$1() {
        PipTaskOrganizer pipTaskOrganizer = this.mPipTaskOrganizer;
        Context context = this.mContext;
        PipSurfaceTransactionHelper pipSurfaceTransactionHelper = pipTaskOrganizer.mSurfaceTransactionHelper;
        pipSurfaceTransactionHelper.getClass();
        pipSurfaceTransactionHelper.mCornerRadius = context.getResources().getDimensionPixelSize(R.dimen.pip_corner_radius);
        pipSurfaceTransactionHelper.mShadowRadius = context.getResources().getDimensionPixelSize(R.dimen.pip_shadow_radius);
        onPipResourceDimensionsChanged();
    }

    public final void onDisplayChanged(DisplayLayout displayLayout, boolean z) {
        DisplayLayout displayLayout2 = this.mPipDisplayLayoutState.getDisplayLayout();
        if (displayLayout2.mWidth == displayLayout.mWidth && displayLayout2.mHeight == displayLayout.mHeight && displayLayout2.mRotation == displayLayout.mRotation && displayLayout2.mDensityDpi == displayLayout.mDensityDpi && Objects.equals(displayLayout2.mCutout, displayLayout.mCutout)) {
            return;
        }
        PipAnimationController.PipTransitionAnimator pipTransitionAnimator = this.mPipAnimationController.mCurrentAnimator;
        if (pipTransitionAnimator != null && pipTransitionAnimator.isRunning()) {
            pipTransitionAnimator.cancel();
        }
        this.mMenuController.hideMenu();
        onDisplayChangedUncheck(displayLayout, z);
    }

    public final void onDisplayChangedUncheck(DisplayLayout displayLayout, boolean z) {
        PipTaskOrganizer pipTaskOrganizer = this.mPipTaskOrganizer;
        PipBoundsAlgorithm pipBoundsAlgorithm = this.mPipBoundsAlgorithm;
        PipDisplayLayoutState pipDisplayLayoutState = this.mPipDisplayLayoutState;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        if (pipTransitionState.mInSwipePipToHomeTransition) {
            return;
        }
        PipController$$ExternalSyntheticLambda10 pipController$$ExternalSyntheticLambda10 = new PipController$$ExternalSyntheticLambda10(0);
        pipController$$ExternalSyntheticLambda10.f$0 = this;
        pipController$$ExternalSyntheticLambda10.f$1 = displayLayout;
        VarHandle.storeStoreFence();
        if (!pipTransitionState.hasEnteredPip() || !z) {
            pipController$$ExternalSyntheticLambda10.run();
            return;
        }
        this.mMenuController.attachPipMenuView();
        PipSnapAlgorithm pipSnapAlgorithm = pipBoundsAlgorithm.mSnapAlgorithm;
        Rect rect = new Rect(pipBoundsState.getBounds());
        float snapFraction = pipSnapAlgorithm.getSnapFraction(pipBoundsState.mStashedState, rect, pipBoundsAlgorithm.getMovementBounds(rect));
        pipController$$ExternalSyntheticLambda10.run();
        float f = pipBoundsState.mMaxSize.x;
        float f2 = pipBoundsState.mBoundsScale;
        rect.set(0, 0, (int) (f * f2), (int) (r6.y * f2));
        PipSnapAlgorithm.applySnapFraction(rect, pipBoundsAlgorithm.getMovementBounds(rect, false, pipDisplayLayoutState.getDisplayLayout()), snapFraction, pipBoundsState.mStashedState, pipBoundsState.mStashOffset, pipDisplayLayoutState.getDisplayBounds(), pipDisplayLayoutState.getDisplayLayout().mStableInsets);
        pipBoundsState.setHasUserResizedPip();
        this.mTouchHandler.mPipResizeGestureHandler.setUserResizeBounds(rect);
        if (pipDisplayLayoutState.getDisplayLayout().mDensityDpi == 0 || pipDisplayLayoutState.getDisplayLayout().mDensityDpi == displayLayout.mDensityDpi) {
            pipTaskOrganizer.scheduleFinishResizePip(rect, 0, null);
        } else {
            pipTaskOrganizer.scheduleAnimateResizePip(rect, this.mContext.getResources().getInteger(R.integer.config_pipEnterAnimationDuration), 0);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void onInit() {
        DisplayController displayController = this.mDisplayController;
        PipDisplayLayoutState pipDisplayLayoutState = this.mPipDisplayLayoutState;
        ShellController shellController = this.mShellController;
        ShellCommandHandler shellCommandHandler = this.mShellCommandHandler;
        PipController$$ExternalSyntheticLambda0 pipController$$ExternalSyntheticLambda0 = new PipController$$ExternalSyntheticLambda0();
        pipController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellCommandHandler.addDumpCallback(pipController$$ExternalSyntheticLambda0, this);
        IWindowManager windowManagerService = WindowManagerGlobal.getWindowManagerService();
        ShellExecutor shellExecutor = this.mMainExecutor;
        PipInputConsumer pipInputConsumer = new PipInputConsumer();
        pipInputConsumer.mWindowManager = windowManagerService;
        pipInputConsumer.mToken = new Binder();
        pipInputConsumer.mName = "pip_input_consumer";
        pipInputConsumer.mMainExecutor = shellExecutor;
        VarHandle.storeStoreFence();
        this.mPipInputConsumer = pipInputConsumer;
        this.mPipTransitionController.mPipTransitionCallbacks.put(this, shellExecutor);
        PipTaskOrganizer pipTaskOrganizer = this.mPipTaskOrganizer;
        PipController$$ExternalSyntheticLambda1 pipController$$ExternalSyntheticLambda1 = new PipController$$ExternalSyntheticLambda1();
        pipController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        pipTaskOrganizer.mOnDisplayIdChangeCallback = pipController$$ExternalSyntheticLambda1;
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        PipController$$ExternalSyntheticLambda2 pipController$$ExternalSyntheticLambda2 = new PipController$$ExternalSyntheticLambda2();
        pipController$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        pipTransitionState.mOnPipTransitionStateChangedListeners.add(pipController$$ExternalSyntheticLambda2);
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        int i = 0;
        PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda3 = new PipController$$ExternalSyntheticLambda3(i);
        pipController$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        pipBoundsState.mOnMinimalSizeChangeCallback = pipController$$ExternalSyntheticLambda3;
        PipController$$ExternalSyntheticLambda4 pipController$$ExternalSyntheticLambda4 = new PipController$$ExternalSyntheticLambda4();
        pipController$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        pipBoundsState.mOnShelfVisibilityChangeCallback = pipController$$ExternalSyntheticLambda4;
        PipTouchHandler pipTouchHandler = this.mTouchHandler;
        if (pipTouchHandler != null) {
            PipInputConsumer pipInputConsumer2 = this.mPipInputConsumer;
            PipController$$ExternalSyntheticLambda5 pipController$$ExternalSyntheticLambda5 = new PipController$$ExternalSyntheticLambda5();
            pipController$$ExternalSyntheticLambda5.f$0 = pipTouchHandler;
            VarHandle.storeStoreFence();
            pipInputConsumer2.mListener = pipController$$ExternalSyntheticLambda5;
            PipController$$ExternalSyntheticLambda5 pipController$$ExternalSyntheticLambda52 = new PipController$$ExternalSyntheticLambda5();
            pipController$$ExternalSyntheticLambda52.f$0 = pipTouchHandler;
            VarHandle.storeStoreFence();
            pipInputConsumer2.mRegistrationListener = pipController$$ExternalSyntheticLambda52;
            ShellExecutor shellExecutor2 = pipInputConsumer2.mMainExecutor;
            PipInputConsumer$$ExternalSyntheticLambda1 pipInputConsumer$$ExternalSyntheticLambda1 = new PipInputConsumer$$ExternalSyntheticLambda1(i);
            pipInputConsumer$$ExternalSyntheticLambda1.f$0 = pipInputConsumer2;
            VarHandle.storeStoreFence();
            ((HandlerExecutor) shellExecutor2).execute(pipInputConsumer$$ExternalSyntheticLambda1);
        }
        displayController.addDisplayChangingController(this.mRotationController);
        displayController.addDisplayWindowListener(this.mDisplaysChangedListener);
        pipDisplayLayoutState.setDisplayId(this.mContext.getDisplayId());
        Context context = this.mContext;
        pipDisplayLayoutState.mDisplayLayout.set(new DisplayLayout(context, context.getDisplay()));
        try {
            WindowManagerShellWrapper windowManagerShellWrapper = this.mWindowManagerShellWrapper;
            PipControllerPinnedTaskListener pipControllerPinnedTaskListener = this.mPinnedTaskListener;
            PinnedStackListenerForwarder pinnedStackListenerForwarder = windowManagerShellWrapper.mPinnedStackListenerForwarder;
            pinnedStackListenerForwarder.mListeners.add(pipControllerPinnedTaskListener);
            WindowManagerGlobal.getWindowManagerService().registerPinnedTaskListener(0, pinnedStackListenerForwarder.mListenerImpl);
        } catch (RemoteException e) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3110474237468854425L, 0, "PipController", String.valueOf(e));
            }
        }
        try {
            if (ActivityTaskManager.getService().getRootTaskInfo(2, 0) != null) {
                this.mPipInputConsumer.registerInputConsumer();
            }
        } catch (RemoteException | UnsupportedOperationException e2) {
            if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[4]) {
                ProtoLogImpl_1322769534.e(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -3110474237468854425L, 0, "PipController", String.valueOf(e2));
            }
            e2.printStackTrace();
        }
        this.mAppOpsListener.mCallback = pipTouchHandler.mMotionHelper;
        TaskStackListenerImpl taskStackListenerImpl = this.mTaskStackListener;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        taskStackListenerImpl.addListener(anonymousClass2);
        PipParamsChangedForwarder pipParamsChangedForwarder = this.mPipParamsChangedForwarder;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        if (!pipParamsChangedForwarder.mPipParamsChangedListeners.contains(anonymousClass3)) {
            pipParamsChangedForwarder.mPipParamsChangedListeners.add(anonymousClass3);
        }
        DisplayInsetsController displayInsetsController = this.mDisplayInsetsController;
        int i2 = pipDisplayLayoutState.mDisplayId;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        displayInsetsController.addInsetsChangedListener(i2, anonymousClass4);
        TabletopModeController tabletopModeController = this.mTabletopModeController;
        PipController$$ExternalSyntheticLambda7 pipController$$ExternalSyntheticLambda7 = new PipController$$ExternalSyntheticLambda7();
        pipController$$ExternalSyntheticLambda7.f$0 = this;
        VarHandle.storeStoreFence();
        if (!tabletopModeController.mListeners.contains(pipController$$ExternalSyntheticLambda7)) {
            tabletopModeController.mListeners.add(pipController$$ExternalSyntheticLambda7);
            pipController$$ExternalSyntheticLambda7.onTabletopModeChanged(tabletopModeController.isInTabletopMode());
        }
        Optional optional = this.mOneHandedController;
        PipController$$ExternalSyntheticLambda8 pipController$$ExternalSyntheticLambda8 = new PipController$$ExternalSyntheticLambda8(i);
        pipController$$ExternalSyntheticLambda8.f$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(pipController$$ExternalSyntheticLambda8);
        shellController.addConfigurationChangeListener(this);
        shellController.addKeyguardChangeListener(this);
        shellController.addUserChangeListener(this);
        PipController$$ExternalSyntheticLambda9 pipController$$ExternalSyntheticLambda9 = new PipController$$ExternalSyntheticLambda9();
        pipController$$ExternalSyntheticLambda9.f$0 = this;
        VarHandle.storeStoreFence();
        shellController.addExternalInterface("com.android.wm.shell.common.pip.IPip", pipController$$ExternalSyntheticLambda9, this);
    }

    @Override // com.android.wm.shell.sysui.KeyguardChangeListener
    public final void onKeyguardDismissAnimationFinished() {
        PipTaskOrganizer pipTaskOrganizer = this.mPipTaskOrganizer;
        if (pipTaskOrganizer.isInPip()) {
            this.mIsKeyguardShowingOrAnimating = false;
            pipTaskOrganizer.setPipVisibility(true);
        }
    }

    @Override // com.android.wm.shell.sysui.KeyguardChangeListener
    public final void onKeyguardVisibilityChanged(boolean z, boolean z2, boolean z3) {
        PipTaskOrganizer pipTaskOrganizer = this.mPipTaskOrganizer;
        if (this.mPipTransitionState.hasEnteredPip()) {
            if (!z) {
                if (z3) {
                    return;
                }
                this.mIsKeyguardShowingOrAnimating = false;
                pipTaskOrganizer.setPipVisibility(true);
                return;
            }
            this.mIsKeyguardShowingOrAnimating = true;
            PhonePipMenuController phonePipMenuController = this.mMenuController;
            if (phonePipMenuController.isMenuVisible()) {
                phonePipMenuController.mPipMenuView.hideMenu$1();
            }
            pipTaskOrganizer.setPipVisibility(false);
        }
    }

    public final void onPipResourceDimensionsChanged() {
        PipAnimationListener pipAnimationListener = this.mPinnedStackAnimationRecentsCallback;
        if (pipAnimationListener != null) {
            PipSurfaceTransactionHelper pipSurfaceTransactionHelper = this.mPipSurfaceTransactionHelper;
            pipSurfaceTransactionHelper.getClass();
            IPipAnimationListener$PipResources iPipAnimationListener$PipResources = new IPipAnimationListener$PipResources();
            iPipAnimationListener$PipResources.cornerRadius = pipSurfaceTransactionHelper.mCornerRadius;
            iPipAnimationListener$PipResources.shadowRadius = pipSurfaceTransactionHelper.mShadowRadius;
            iPipAnimationListener$PipResources.boxShadowSettings = pipSurfaceTransactionHelper.mBoxShadowSettings;
            iPipAnimationListener$PipResources.borderSettings = pipSurfaceTransactionHelper.mBorderSettings;
            pipAnimationListener.onPipResourceDimensionsChanged(iPipAnimationListener$PipResources);
        }
    }

    @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
    public final void onPipTransitionCanceled(int i) {
        onPipTransitionFinishedOrCanceled(i);
    }

    @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
    public final void onPipTransitionFinished(int i) {
        onPipTransitionFinishedOrCanceled(i);
    }

    public final void onPipTransitionFinishedOrCanceled(int i) {
        InteractionJankMonitor.getInstance().end(35);
        ((HandlerExecutor) this.mMainExecutor).executeDelayed(this.mEnableTouchCallback, 200L);
        PipTouchHandler pipTouchHandler = this.mTouchHandler;
        pipTouchHandler.mMotionHelper.synchronizePinnedStackBounds();
        pipTouchHandler.updateMovementBounds();
        if (i == 2) {
            pipTouchHandler.mPipResizeGestureHandler.setUserResizeBounds(pipTouchHandler.mPipBoundsState.getBounds());
        }
    }

    @Override // com.android.wm.shell.pip.PipTransitionController.PipTransitionCallback
    public final void onPipTransitionStarted(int i, Rect rect) {
        String str;
        InteractionJankMonitor.Configuration.Builder builderWithSurface = InteractionJankMonitor.Configuration.Builder.withSurface(35, this.mContext, this.mPipTaskOrganizer.mLeash, this.mHandler);
        switch (i) {
            case 2:
                str = "TRANSITION_TO_PIP";
                break;
            case 3:
                str = "TRANSITION_LEAVE_PIP";
                break;
            case 4:
                str = "TRANSITION_LEAVE_PIP_TO_SPLIT_SCREEN";
                break;
            case 5:
                str = "TRANSITION_REMOVE_STACK";
                break;
            case 6:
                str = "TRANSITION_SNAP_AFTER_RESIZE";
                break;
            case 7:
                str = "TRANSITION_USER_RESIZE";
                break;
            case 8:
                str = "TRANSITION_EXPAND_OR_UNEXPAND";
                break;
            default:
                str = "TRANSITION_LEAVE_UNKNOWN";
                break;
        }
        InteractionJankMonitor.getInstance().begin(builderWithSurface.setTag(str).setTimeout(2000L));
        if (PipAnimationController.isOutPipDirection(i)) {
            this.mPipBoundsState.saveReentryState(this.mPipBoundsAlgorithm.getSnapFraction(rect));
        }
        ((HandlerExecutor) this.mMainExecutor).removeCallbacks(this.mEnableTouchCallback);
        PipTouchState pipTouchState = this.mTouchHandler.mTouchState;
        pipTouchState.mAllowTouches = false;
        if (pipTouchState.mIsUserInteracting) {
            pipTouchState.reset();
        }
        PipAnimationListener pipAnimationListener = this.mPinnedStackAnimationRecentsCallback;
        if (pipAnimationListener != null) {
            pipAnimationListener.onPipAnimationStarted();
            if (i == 3) {
                this.mPinnedStackAnimationRecentsCallback.onExpandPip();
            }
        }
    }

    @Override // com.android.wm.shell.sysui.ConfigurationChangeListener
    public final void onThemeChanged() {
        this.mTouchHandler.mPipDismissTargetHandler.init();
        Context context = this.mContext;
        onDisplayChanged(new DisplayLayout(context, context.getDisplay()), false);
    }

    @Override // com.android.wm.shell.sysui.UserChangeListener
    public final void onUserChanged(int i, Context context) {
        PipMediaController pipMediaController = this.mMediaController;
        MediaSessionManager mediaSessionManager = pipMediaController.mMediaSessionManager;
        mediaSessionManager.getClass();
        PipMediaController$mSessionsChangedListener$1 pipMediaController$mSessionsChangedListener$1 = pipMediaController.mSessionsChangedListener;
        mediaSessionManager.removeOnActiveSessionsChangedListener(pipMediaController$mSessionsChangedListener$1);
        pipMediaController.mMediaSessionManager.addOnActiveSessionsChangedListener(null, UserHandle.CURRENT, pipMediaController.mHandlerExecutor, pipMediaController$mSessionsChangedListener$1);
    }

    public final void setLauncherKeepClearAreaHeight(int i, boolean z) {
        PipController$$ExternalSyntheticLambda3 pipController$$ExternalSyntheticLambda3 = this.mMovePipInResponseToKeepClearAreasChangeCallback;
        ShellExecutor shellExecutor = this.mMainExecutor;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, -2945141395292145768L, 7, Boolean.valueOf(z), Long.valueOf(i));
        }
        if (z) {
            PipDisplayLayoutState pipDisplayLayoutState = pipBoundsState.mPipDisplayLayoutState;
            PipDisplayLayoutState pipDisplayLayoutState2 = pipBoundsState.mPipDisplayLayoutState;
            pipBoundsState.setNamedUnrestrictedKeepClearArea(0, new Rect(0, pipDisplayLayoutState.getDisplayBounds().bottom - i, pipDisplayLayoutState2.getDisplayBounds().right, pipDisplayLayoutState2.getDisplayBounds().bottom));
            updatePipPositionForKeepClearAreas();
            return;
        }
        pipBoundsState.setNamedUnrestrictedKeepClearArea(0, null);
        HandlerExecutor handlerExecutor = (HandlerExecutor) shellExecutor;
        handlerExecutor.removeCallbacks(pipController$$ExternalSyntheticLambda3);
        handlerExecutor.executeDelayed(pipController$$ExternalSyntheticLambda3, PIP_KEEP_CLEAR_AREAS_DELAY);
    }

    public void setPinnedStackAnimationListener(PipAnimationListener pipAnimationListener) {
        this.mPinnedStackAnimationRecentsCallback = pipAnimationListener;
        onPipResourceDimensionsChanged();
    }

    public final void updateMovementBounds(Rect rect, boolean z, boolean z2, boolean z3, WindowContainerTransaction windowContainerTransaction) {
        int transitionDirection;
        PipTaskOrganizer pipTaskOrganizer = this.mPipTaskOrganizer;
        Rect rect2 = new Rect(rect);
        int i = this.mPipDisplayLayoutState.getDisplayLayout().mRotation;
        PipBoundsAlgorithm pipBoundsAlgorithm = this.mPipBoundsAlgorithm;
        pipBoundsAlgorithm.getInsetBounds(this.mTmpInsetBounds);
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        int i2 = 0;
        pipBoundsState.mNormalBounds.set(pipBoundsAlgorithm.transformBoundsToAspectRatioIfValid(pipBoundsAlgorithm.getDefaultBounds(-1.0f, null), pipBoundsAlgorithm.mPipBoundsState.mAspectRatio, false, false));
        if (rect2.isEmpty()) {
            rect2.set(pipBoundsAlgorithm.getDefaultBounds(-1.0f, null));
        }
        PipTransitionState pipTransitionState = pipTaskOrganizer.mPipTransitionState;
        PipBoundsState pipBoundsState2 = pipTaskOrganizer.mPipBoundsState;
        boolean z4 = pipTaskOrganizer.mWaitForFixedRotation;
        boolean z5 = z4 && pipTransitionState.mState != 4;
        boolean z6 = pipTransitionState.mInSwipePipToHomeTransition;
        if ((!z6 && !z5) || !z) {
            PipAnimationController.PipTransitionAnimator pipTransitionAnimator = pipTaskOrganizer.mPipAnimationController.mCurrentAnimator;
            if (pipTransitionAnimator != null && pipTransitionAnimator.isRunning() && pipTransitionAnimator.getTransitionDirection() == 2) {
                Rect rect3 = pipTransitionAnimator.mDestinationBounds;
                rect2.set(rect3);
                if (z2 || z3 || !pipBoundsState2.mPipDisplayLayoutState.getDisplayBounds().contains(rect3)) {
                    Rect entryDestinationBounds = pipTaskOrganizer.mPipBoundsAlgorithm.getEntryDestinationBounds();
                    if (!entryDestinationBounds.equals(rect3)) {
                        pipTaskOrganizer.updateAnimatorBounds(entryDestinationBounds);
                        rect2.set(entryDestinationBounds);
                    }
                }
            } else {
                boolean z7 = PipTransitionState.isInPip(pipTransitionState.mState) && z;
                if (z7) {
                    pipBoundsState2.setBounds(rect2);
                } else if (z7) {
                    pipBoundsState2.setBounds(rect2);
                    if (pipTransitionAnimator != null) {
                        transitionDirection = pipTransitionAnimator.getTransitionDirection();
                        pipTransitionAnimator.removeAllUpdateListeners();
                        pipTransitionAnimator.removeAllListeners();
                        pipTransitionAnimator.cancel();
                        pipTaskOrganizer.mPipTransitionController.sendOnPipTransitionCancelled$1(transitionDirection);
                        pipTaskOrganizer.sendOnPipTransitionFinished(transitionDirection);
                    } else {
                        transitionDirection = 0;
                    }
                    pipTaskOrganizer.prepareFinishResizeTransaction(rect2, transitionDirection, pipTaskOrganizer.createFinishResizeSurfaceTransaction(rect2), windowContainerTransaction);
                } else if (pipTransitionAnimator == null || !pipTransitionAnimator.isRunning()) {
                    if (!pipBoundsState2.getBounds().isEmpty()) {
                        rect2.set(pipBoundsState2.getBounds());
                    }
                } else if (!pipTransitionAnimator.mDestinationBounds.isEmpty()) {
                    rect2.set(pipTransitionAnimator.mDestinationBounds);
                }
            }
        } else if (ProtoLogImpl_1322769534.Cache.WM_SHELL_PICTURE_IN_PICTURE_enabled[1]) {
            ProtoLogImpl_1322769534.d(ShellProtoLogGroup.WM_SHELL_PICTURE_IN_PICTURE, 1955999652116970868L, 124, "PipTaskOrganizer", Boolean.valueOf(z6), Boolean.valueOf(z4), Long.valueOf(pipTransitionState.mState));
        }
        pipTaskOrganizer.finishResizeForMenu(rect2);
        PipTouchHandler pipTouchHandler = this.mTouchHandler;
        Rect rect4 = this.mTmpInsetBounds;
        Rect rect5 = pipBoundsState.mNormalBounds;
        PipBoundsAlgorithm pipBoundsAlgorithm2 = pipTouchHandler.mPipBoundsAlgorithm;
        PipBoundsState pipBoundsState3 = pipTouchHandler.mPipBoundsState;
        if (pipTouchHandler.mPipResizeGestureHandler.mUserResizeBounds.isEmpty()) {
            pipTouchHandler.mPipResizeGestureHandler.setUserResizeBounds(rect5);
        }
        int i3 = pipTouchHandler.mIsImeShowing ? pipTouchHandler.mImeHeight : 0;
        if (pipTouchHandler.mDisplayRotation != i) {
            pipTouchHandler.mTouchState.reset();
        }
        Rect rect6 = new Rect();
        pipBoundsAlgorithm2.getClass();
        PipBoundsAlgorithm.getMovementBounds(rect5, rect4, rect6, i3);
        if (pipBoundsState3.mMovementBounds.isEmpty()) {
            PipBoundsAlgorithm.getMovementBounds(rect2, rect4, pipBoundsState3.mMovementBounds, 0);
        }
        float fWidth = rect5.width() / rect5.height();
        Size defaultSize = pipTouchHandler.mSizeSpecSource.getDefaultSize(fWidth);
        pipBoundsState3.mExpandedBounds.set(new Rect(0, 0, defaultSize.getWidth(), defaultSize.getHeight()));
        Rect rect7 = new Rect();
        PipBoundsAlgorithm.getMovementBounds(pipBoundsState3.mExpandedBounds, rect4, rect7, i3);
        pipTouchHandler.updatePipSizeConstraints(rect5, fWidth);
        boolean z8 = pipTouchHandler.mIsImeShowing;
        int i4 = z8 ? pipTouchHandler.mImeOffset : 0;
        if (!z8 && pipTouchHandler.mIsShelfShowing) {
            i2 = pipTouchHandler.mShelfHeight;
        }
        int iMax = Math.max(i4, i2);
        pipBoundsState3.mNormalMovementBounds.set(rect6);
        pipBoundsState3.mExpandedMovementBounds.set(rect7);
        pipTouchHandler.mDisplayRotation = i;
        pipTouchHandler.mInsetBounds.set(rect4);
        pipTouchHandler.updateMovementBounds();
        pipTouchHandler.mMovementBoundsExtraOffsets = iMax;
        PipAccessibilityInteractionConnection pipAccessibilityInteractionConnection = pipTouchHandler.mConnection;
        Rect rect8 = pipBoundsState3.mExpandedBounds;
        Rect rect9 = pipBoundsState3.mNormalMovementBounds;
        Rect rect10 = pipBoundsState3.mExpandedMovementBounds;
        pipAccessibilityInteractionConnection.mNormalBounds.set(rect5);
        pipAccessibilityInteractionConnection.mExpandedBounds.set(rect8);
        pipAccessibilityInteractionConnection.mNormalMovementBounds.set(rect9);
        pipAccessibilityInteractionConnection.mExpandedMovementBounds.set(rect10);
        if (pipTouchHandler.mDeferResizeToNormalBoundsUntilRotation == i) {
            pipTouchHandler.mMotionHelper.animateToUnexpandedState(rect5, pipTouchHandler.mSavedSnapFraction, pipBoundsState3.mNormalMovementBounds, pipBoundsState3.mMovementBounds, true);
            pipTouchHandler.mSavedSnapFraction = -1.0f;
            pipTouchHandler.mDeferResizeToNormalBoundsUntilRotation = -1;
        }
    }

    public final void updatePipPositionForKeepClearAreas() {
        int i;
        PipTaskOrganizer pipTaskOrganizer = this.mPipTaskOrganizer;
        PipBoundsState pipBoundsState = this.mPipBoundsState;
        PipTransitionState pipTransitionState = this.mPipTransitionState;
        if (this.mIsKeyguardShowingOrAnimating || (i = pipTransitionState.mState) < 3 || i == 5) {
            return;
        }
        Rect rectAdjust = this.mPipKeepClearAlgorithm.adjust(pipBoundsState, this.mPipBoundsAlgorithm);
        if (rectAdjust.equals(pipBoundsState.getBounds())) {
            return;
        }
        if (pipTransitionState.hasEnteredPip()) {
            pipTaskOrganizer.scheduleAnimateResizePip(rectAdjust, this.mEnterAnimationDuration, 0);
        } else if (pipTransitionState.mState == 3) {
            pipTaskOrganizer.updateAnimatorBounds(rectAdjust);
        }
    }
}
