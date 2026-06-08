package com.android.systemui.keyguard;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.AlarmManager;
import android.app.BroadcastOptions;
import android.app.IActivityTaskManager;
import android.app.PendingIntent;
import android.app.StatusBarManager;
import android.app.trust.TrustManager;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.graphics.Matrix;
import android.hardware.biometrics.BiometricSourceType;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaRouter;
import android.media.SoundPool;
import android.os.Binder;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IRemoteCallback;
import android.os.Looper;
import android.os.Message;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.os.Trace;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.DeviceConfig;
import android.provider.Settings;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.util.Slog;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.IRemoteAnimationFinishedCallback;
import android.view.IRemoteAnimationRunner;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.view.SyncRtSurfaceTransactionApplier;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsetsController;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.window.IRemoteTransitionFinishedCallback;
import android.window.RemoteTransitionStub;
import android.window.TransitionInfo;
import androidx.activity.result.ActivityResultRegistry$register$3$$ExternalSyntheticOutline0;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.TrackTracer;
import com.android.app.viewcapture.data.ViewNode;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.policy.IKeyguardDismissCallback;
import com.android.internal.policy.IKeyguardStateCallback;
import com.android.internal.policy.ScreenDecorationsUtils;
import com.android.internal.statusbar.IStatusBarService;
import com.android.internal.util.LatencyTracker;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardConstants;
import com.android.keyguard.KeyguardDisplayManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticLambda7;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.ViewMediatorCallback;
import com.android.settingslib.bluetooth.BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0;
import com.android.settingslib.mobile.MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.DejankUtils;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.communal.domain.interactor.CommunalSceneInteractor;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.communal.ui.viewmodel.CommunalTransitionViewModel;
import com.android.systemui.communal.ui.viewmodel.CommunalTransitionViewModel$special$$inlined$filter$1;
import com.android.systemui.deviceentry.domain.interactor.SystemUIDeviceEntryFaceAuthInteractor;
import com.android.systemui.dreams.DreamOverlayStateController;
import com.android.systemui.dreams.ui.viewmodel.DreamViewModel;
import com.android.systemui.dreams.ui.viewmodel.DreamViewModel$special$$inlined$map$1;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.flags.SystemPropertiesHelper;
import com.android.systemui.keyguard.KeyguardService;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionBootInteractor;
import com.android.systemui.keyguard.ui.viewmodel.LockscreenToDreamingTransitionViewModel;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.navigationbar.views.NavigationBarView;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.process.ProcessWrapper;
import com.android.systemui.scene.ui.view.WindowRootView;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.systemui.settings.UserTrackerImpl$handleUserSwitchingCoroutines$2;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowState;
import com.android.systemui.shade.ShadeController;
import com.android.systemui.shared.system.QuickStepContract;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.ScreenOffAnimationController;
import com.android.systemui.statusbar.phone.ScrimController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.UserSwitcherController;
import com.android.systemui.user.domain.interactor.GuestUserInteractor;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.DeviceConfigProxy;
import com.android.systemui.util.kotlin.JavaAdapter;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SystemSettingsImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl;
import com.android.wm.shell.R;
import com.android.wm.shell.keyguard.KeyguardTransitions;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import kotlin.Unit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class KeyguardViewMediator implements CoreStartable, StatusBarStateController.StateListener {
    public static final boolean DEBUG = KeyguardConstants.DEBUG;
    public static final Intent USER_PRESENT_INTENT = new Intent("android.intent.action.USER_PRESENT").addFlags(606076928);
    public static final Bundle USER_PRESENT_INTENT_OPTIONS = BroadcastOptions.makeBasic().setDeferralPolicy(2).setDeliveryGroupPolicy(1).toBundle();
    public final IActivityTaskManager mActivityTaskManagerService;
    public final Lazy mActivityTransitionAnimator;
    public AlarmManager mAlarmManager;
    public boolean mAnimatingScreenOff;
    public boolean mAodShowing;
    public final AnonymousClass8 mAppearAnimationRunner;
    public final CoroutineScope mApplicationScope;
    public AudioManager mAudioManager;
    public boolean mBootCompleted;
    public boolean mBootSendUserPresent;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public final AnonymousClass12 mBroadcastReceiver;
    public CentralSurfacesImpl mCentralSurfaces;
    public final Lazy mCommunalSceneInteractor;
    public final Lazy mCommunalSettingsInteractor;
    public final Lazy mCommunalTransitionViewModel;
    public final Context mContext;
    public CharSequence mCustomMessage;
    public final AnonymousClass12 mDelayedLockBroadcastReceiver;
    public int mDelayedProfileShowingSequence;
    public int mDelayedShowingSequence;
    public boolean mDeviceInteractive;
    public final DismissCallbackRegistry mDismissCallbackRegistry;
    public final DozeParameters mDozeParameters;
    public boolean mDozing;
    public final int mDreamOpenAnimationDuration;
    public boolean mDreamOverlayShowing;
    public final DreamOverlayStateController.Callback mDreamOverlayStateCallback;
    public final DreamOverlayStateController mDreamOverlayStateController;
    public final Lazy mDreamViewModel;
    public final AnonymousClass7 mExitAnimationRunner;
    public final FalsingCollector mFalsingCollector;
    public boolean mGoingToSleep;
    public final AnonymousClass14 mHandler;
    public Animation mHideAnimation;
    public boolean mHiding;
    public boolean mInGestureNavigationMode;
    public boolean mInputRestricted;
    public final InteractionJankMonitor mInteractionJankMonitor;
    public boolean mIsKeyguardStateRelevantToDream;
    public boolean mIsOccludingWithTranslucentTask;
    public final JavaAdapter mJavaAdapter;
    public final KeyguardDisplayManager mKeyguardDisplayManager;
    public ActivityTransitionAnimator.Runner mKeyguardExitAnimationRunner;
    public final AnonymousClass15 mKeyguardGoingAwayRunnable;
    public final KeyguardInteractor mKeyguardInteractor;
    public final KeyguardStateController mKeyguardStateController;
    public final AnonymousClass11 mKeyguardStateControllerCallback;
    public final KeyguardTransitions mKeyguardTransitions;
    public final Lazy mKeyguardUnlockAnimationControllerLazy;
    public final Lazy mKeyguardViewControllerLazy;
    public boolean mLockLater;
    public final LockPatternUtils mLockPatternUtils;
    public int mLockSoundId;
    public int mLockSoundStreamId;
    public float mLockSoundVolume;
    public SoundPool mLockSounds;
    public final Lazy mNotificationShadeWindowControllerLazy;
    final ActivityTransitionAnimator.Controller mOccludeAnimationController;
    public final OccludeActivityLaunchRemoteAnimationRunner mOccludeAnimationRunner;
    public final AnonymousClass9 mOccludeByDreamAnimationRunner;
    public final OccludeActivityLaunchRemoteTransition mOccludeTransition;
    public RemoteAnimationTarget mOccludingRemoteAnimationTarget;
    public final AnonymousClass1 mOnPropertiesChangedListener;
    public final boolean mOrderUnlockAndWake;
    public final PowerManager mPM;
    public boolean mPendingLock;
    public boolean mPendingReset;
    public final float mPowerButtonY;
    public final ProcessWrapper mProcessWrapper;
    public RemoteAnimationTarget mRemoteAnimationTarget;
    public final ScreenOffAnimationController mScreenOffAnimationController;
    public final Lazy mScrimControllerLazy;
    public final SecureSettings mSecureSettings;
    public final SelectedUserInteractor mSelectedUserInteractor;
    public final SessionTracker mSessionTracker;
    public final Lazy mShadeController;
    public boolean mShowCommunalWhenUnoccluding;
    public boolean mShowHomeOverLockscreen;
    public final PowerManager.WakeLock mShowKeyguardWakeLock;
    public boolean mShowing;
    public boolean mShuttingDown;
    public StatusBarManager mStatusBarManager;
    public final IStatusBarService mStatusBarService;
    public final StatusBarStateControllerImpl mStatusBarStateController;
    public IRemoteAnimationFinishedCallback mSurfaceBehindRemoteAnimationFinishedCallback;
    public boolean mSurfaceBehindRemoteAnimationRunning;
    public final SystemClock mSystemClock;
    public final SystemPropertiesHelper mSystemPropertiesHelper;
    public boolean mSystemReady;
    public final SystemSettingsImpl mSystemSettings;
    public final KeyguardTransitionBootInteractor mTransitionBootInteractor;
    public final TrustManager mTrustManager;
    public int mTrustedSoundId;
    public final Executor mUiBgExecutor;
    public final UiEventLogger mUiEventLogger;
    public int mUiSoundsStreamType;
    public int mUnlockSoundId;
    public final AnonymousClass10 mUnoccludeAnimationRunner;
    public IRemoteAnimationFinishedCallback mUnoccludeFinishedCallback;
    public KeyguardUpdateMonitorCallback mUpdateCallback;
    public final KeyguardUpdateMonitor mUpdateMonitor;
    protected UserTracker.Callback mUserChangedCallback;
    public final UserSwitcherController mUserSwitcherController;
    public final UserTracker mUserTracker;
    public final AnonymousClass5 mViewMediatorCallback;
    public final WallpaperRepositoryImpl mWallpaperRepository;
    public boolean mWallpaperSupportsAmbientMode;
    public final float mWindowCornerRadius;
    public final List mLockNowCallbacks = new ArrayList();
    public final IBinder mStatusBarDisableToken = new Binder();
    public int mGoingAwayRequestedForUserId = -1;
    public boolean mExternallyEnabled = true;
    public boolean mNeedToReshowWhenReenabled = false;
    public boolean mOccluded = false;
    public boolean mOccludeAnimationPlaying = false;
    public boolean mWakeAndUnlocking = false;
    public final SparseIntArray mLastSimStates = new SparseIntArray();
    public final SparseBooleanArray mSimWasLocked = new SparseBooleanArray();
    public final Object mDismissToken = new Object();
    public final String mPhoneState = TelephonyManager.EXTRA_STATE_IDLE;
    public int mLastShowRequest = 0;
    public int mLastHideRequest = 0;
    public boolean mWaitingUntilKeyguardVisible = false;
    public int mKeyguardDonePendingForUser = -10000;
    public boolean mUnlockingAndWakingFromDream = false;
    public boolean mHideAnimationRun = false;
    public boolean mHideAnimationRunning = false;
    public boolean mIsKeyguardExitAnimationCanceled = false;
    public final ArrayList mKeyguardStateCallbacks = new ArrayList();
    public boolean mPendingPinLock = false;
    public boolean mPowerGestureIntercepted = false;
    public boolean mSurfaceBehindRemoteAnimationRequested = false;

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardViewMediator$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements DeviceConfig.OnPropertiesChangedListener {
        public /* synthetic */ KeyguardViewMediator this$0;

        public final void onPropertiesChanged(DeviceConfig.Properties properties) {
            if (properties.getKeyset().contains("nav_bar_handle_show_over_lockscreen")) {
                this.this$0.mShowHomeOverLockscreen = properties.getBoolean("nav_bar_handle_show_over_lockscreen", true);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardViewMediator$10, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass10 extends IRemoteAnimationRunner.Stub {
        public ValueAnimator mUnoccludeAnimator;
        public final Matrix mUnoccludeMatrix = new Matrix();

        public AnonymousClass10() {
        }

        public final void onAnimationCancelled() {
            Executor mainExecutor = KeyguardViewMediator.this.mContext.getMainExecutor();
            KeyguardViewMediator$$ExternalSyntheticLambda7 keyguardViewMediator$$ExternalSyntheticLambda7 = new KeyguardViewMediator$$ExternalSyntheticLambda7(1);
            keyguardViewMediator$$ExternalSyntheticLambda7.f$0 = this;
            VarHandle.storeStoreFence();
            mainExecutor.execute(keyguardViewMediator$$ExternalSyntheticLambda7);
            Log.d("KeyguardViewMediator", "Unocclude animation cancelled.");
            KeyguardViewMediator.this.mInteractionJankMonitor.cancel(64);
        }

        public final void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            RemoteAnimationTarget remoteAnimationTarget;
            Log.d("KeyguardViewMediator", "UnoccludeAnimator#onAnimationStart. Set occluded = false.");
            KeyguardViewMediator keyguardViewMediator = KeyguardViewMediator.this;
            keyguardViewMediator.mInteractionJankMonitor.begin(keyguardViewMediator.createInteractionJankMonitorConf(64, null).setTag("UNOCCLUDE"));
            boolean z = false;
            KeyguardViewMediator.this.setOccluded(false, true);
            DreamViewModel dreamViewModel = (DreamViewModel) KeyguardViewMediator.this.mDreamViewModel.get();
            CommunalSettingsInteractor communalSettingsInteractor = dreamViewModel.communalSettingsInteractor;
            dreamViewModel.fromDreamingTransitionInteractor.startToLockscreenOrGlanceableHubTransition(communalSettingsInteractor.repository.getV2FlagEnabled() ? ((Boolean) communalSettingsInteractor.autoOpenEnabled.$$delegate_0.getValue()).booleanValue() : ((Boolean) dreamViewModel.communalInteractor.isCommunalEnabled.$$delegate_0.getValue()).booleanValue() && !dreamViewModel.keyguardUpdateMonitor.isEncryptedOrLockdown(((UserTrackerImpl) dreamViewModel.userTracker).getUserId()));
            if (remoteAnimationTargetArr == null || remoteAnimationTargetArr.length == 0 || (remoteAnimationTarget = remoteAnimationTargetArr[0]) == null) {
                Log.d("KeyguardViewMediator", "No apps provided to unocclude runner; skipping animation and unoccluding.");
                iRemoteAnimationFinishedCallback.onAnimationFinished();
                return;
            }
            KeyguardViewMediator keyguardViewMediator2 = KeyguardViewMediator.this;
            keyguardViewMediator2.mRemoteAnimationTarget = remoteAnimationTarget;
            ActivityManager.RunningTaskInfo runningTaskInfo = remoteAnimationTarget.taskInfo;
            if (runningTaskInfo != null && runningTaskInfo.topActivityType == 5) {
                z = true;
            }
            SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier = new SyncRtSurfaceTransactionApplier(((StatusBarKeyguardViewManager) keyguardViewMediator2.mKeyguardViewControllerLazy.get()).getViewRootImpl().getView());
            Executor mainExecutor = KeyguardViewMediator.this.mContext.getMainExecutor();
            KeyguardViewMediator$10$$ExternalSyntheticLambda1 keyguardViewMediator$10$$ExternalSyntheticLambda1 = new KeyguardViewMediator$10$$ExternalSyntheticLambda1();
            keyguardViewMediator$10$$ExternalSyntheticLambda1.f$0 = this;
            keyguardViewMediator$10$$ExternalSyntheticLambda1.f$1 = z;
            keyguardViewMediator$10$$ExternalSyntheticLambda1.f$2 = remoteAnimationTargetArr2;
            keyguardViewMediator$10$$ExternalSyntheticLambda1.f$3 = iRemoteAnimationFinishedCallback;
            keyguardViewMediator$10$$ExternalSyntheticLambda1.f$4 = syncRtSurfaceTransactionApplier;
            VarHandle.storeStoreFence();
            mainExecutor.execute(keyguardViewMediator$10$$ExternalSyntheticLambda1);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardViewMediator$11, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass11 implements KeyguardStateController.Callback {
        public /* synthetic */ KeyguardViewMediator this$0;

        @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
        public final void onPrimaryBouncerShowingChanged() {
            synchronized (this.this$0) {
                try {
                    KeyguardViewMediator keyguardViewMediator = this.this$0;
                    KeyguardStateController keyguardStateController = keyguardViewMediator.mKeyguardStateController;
                    if (((KeyguardStateControllerImpl) keyguardStateController).mPrimaryBouncerShowing && !((KeyguardStateControllerImpl) keyguardStateController).mKeyguardGoingAway) {
                        keyguardViewMediator.mPendingPinLock = false;
                    }
                    keyguardViewMediator.adjustStatusBarLocked(((KeyguardStateControllerImpl) keyguardStateController).mPrimaryBouncerShowing, false);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardViewMediator$14, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass14 extends Handler {
        public AnonymousClass14(Looper looper) {
            super(looper, null, true);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            KeyguardViewMediator keyguardViewMediator;
            WindowInsetsController windowInsetsController;
            String str = "";
            switch (message.what) {
                case 1:
                    str = "SHOW";
                    KeyguardViewMediator keyguardViewMediator2 = KeyguardViewMediator.this;
                    Bundle bundle = (Bundle) message.obj;
                    Trace.beginSection("KeyguardViewMediator#handleShow");
                    try {
                        keyguardViewMediator2.handleShowInner(bundle);
                    } finally {
                        Trace.endSection();
                    }
                    break;
                case 2:
                    str = "HIDE";
                    KeyguardViewMediator.this.handleHide();
                    break;
                case 3:
                    str = "RESET";
                    KeyguardViewMediator.m2315$$Nest$mhandleReset(KeyguardViewMediator.this, message.arg1 != 0);
                    break;
                case 5:
                    str = "NOTIFY_FINISHED_GOING_TO_SLEEP";
                    KeyguardViewMediator.m2313$$Nest$mhandleNotifyFinishedGoingToSleep(KeyguardViewMediator.this);
                    break;
                case 7:
                    str = "KEYGUARD_DONE";
                    Trace.beginSection("KeyguardViewMediator#handleMessage KEYGUARD_DONE");
                    KeyguardViewMediator.this.handleKeyguardDone();
                    Trace.endSection();
                    break;
                case 8:
                    str = "KEYGUARD_DONE_DRAWING";
                    Trace.beginSection("KeyguardViewMediator#handleMessage KEYGUARD_DONE_DRAWING");
                    KeyguardViewMediator.m2312$$Nest$mhandleKeyguardDoneDrawing(KeyguardViewMediator.this);
                    Trace.endSection();
                    break;
                case ViewNode.SCROLLX_FIELD_NUMBER /* 9 */:
                    str = "SET_OCCLUDED";
                    Trace.beginSection("KeyguardViewMediator#handleMessage SET_OCCLUDED");
                    KeyguardViewMediator.m2316$$Nest$mhandleSetOccluded(KeyguardViewMediator.this, message.arg1 != 0, message.arg2 != 0);
                    Trace.endSection();
                    break;
                case ViewNode.SCROLLY_FIELD_NUMBER /* 10 */:
                    str = "KEYGUARD_TIMEOUT";
                    synchronized (KeyguardViewMediator.this) {
                        KeyguardViewMediator.this.doKeyguardLocked((Bundle) message.obj, true);
                        break;
                    }
                    break;
                case ViewNode.TRANSLATIONX_FIELD_NUMBER /* 11 */:
                    DismissMessage dismissMessage = (DismissMessage) message.obj;
                    KeyguardViewMediator keyguardViewMediator3 = KeyguardViewMediator.this;
                    IKeyguardDismissCallback iKeyguardDismissCallback = dismissMessage.mCallback;
                    CharSequence charSequence = dismissMessage.mMessage;
                    if (keyguardViewMediator3.mShowing) {
                        if (iKeyguardDismissCallback != null) {
                            DismissCallbackRegistry dismissCallbackRegistry = keyguardViewMediator3.mDismissCallbackRegistry;
                            dismissCallbackRegistry.getClass();
                            Log.d("DismissCallbackRegistry", "Adding callback: " + iKeyguardDismissCallback);
                            ArrayList arrayList = dismissCallbackRegistry.mDismissCallbacks;
                            DismissCallbackWrapper dismissCallbackWrapper = new DismissCallbackWrapper();
                            dismissCallbackWrapper.mCallback = iKeyguardDismissCallback;
                            arrayList.add(dismissCallbackWrapper);
                        }
                        keyguardViewMediator3.mCustomMessage = charSequence;
                        ((StatusBarKeyguardViewManager) keyguardViewMediator3.mKeyguardViewControllerLazy.get()).mActivityStarter.executeRunnableDismissingKeyguard(null, null, true, false, true);
                    } else {
                        Log.w("KeyguardViewMediator", "Ignoring request to DISMISS because mShowing=false");
                        if (iKeyguardDismissCallback != null) {
                            try {
                                iKeyguardDismissCallback.onDismissError();
                            } catch (RemoteException e) {
                                Log.i("DismissCallbackWrapper", "Failed to call callback", e);
                            }
                        }
                    }
                    str = "DISMISS";
                    break;
                case ViewNode.TRANSLATIONY_FIELD_NUMBER /* 12 */:
                    str = "START_KEYGUARD_EXIT_ANIM";
                    Trace.beginSection("KeyguardViewMediator#handleMessage START_KEYGUARD_EXIT_ANIM");
                    synchronized (KeyguardViewMediator.this) {
                        keyguardViewMediator = KeyguardViewMediator.this;
                        keyguardViewMediator.mHiding = true;
                        break;
                    }
                    StartKeyguardExitAnimParams startKeyguardExitAnimParams = (StartKeyguardExitAnimParams) message.obj;
                    NotificationShadeWindowController notificationShadeWindowController = (NotificationShadeWindowController) keyguardViewMediator.mNotificationShadeWindowControllerLazy.get();
                    KeyguardViewMediator$14$$ExternalSyntheticLambda0 keyguardViewMediator$14$$ExternalSyntheticLambda0 = new KeyguardViewMediator$14$$ExternalSyntheticLambda0();
                    keyguardViewMediator$14$$ExternalSyntheticLambda0.f$0 = this;
                    keyguardViewMediator$14$$ExternalSyntheticLambda0.f$1 = startKeyguardExitAnimParams;
                    VarHandle.storeStoreFence();
                    ((NotificationShadeWindowControllerImpl) notificationShadeWindowController).batchApplyWindowLayoutParams(keyguardViewMediator$14$$ExternalSyntheticLambda0);
                    Trace.endSection();
                    break;
                case ViewNode.SCALEX_FIELD_NUMBER /* 13 */:
                    str = "KEYGUARD_DONE_PENDING_TIMEOUT";
                    Trace.beginSection("KeyguardViewMediator#handleMessage KEYGUARD_DONE_PENDING_TIMEOUT");
                    Log.w("KeyguardViewMediator", "Timeout while waiting for activity drawn!");
                    Trace.endSection();
                    break;
                case ViewNode.SCALEY_FIELD_NUMBER /* 14 */:
                    str = "NOTIFY_STARTED_WAKING_UP";
                    Trace.beginSection("KeyguardViewMediator#handleMessage NOTIFY_STARTED_WAKING_UP");
                    KeyguardViewMediator.m2314$$Nest$mhandleNotifyStartedWakingUp(KeyguardViewMediator.this);
                    Trace.endSection();
                    break;
                case ViewNode.CLIPCHILDREN_FIELD_NUMBER /* 17 */:
                    str = "NOTIFY_STARTED_GOING_TO_SLEEP";
                    KeyguardViewMediator keyguardViewMediator4 = KeyguardViewMediator.this;
                    synchronized (keyguardViewMediator4) {
                        try {
                            if (KeyguardViewMediator.DEBUG) {
                                Log.d("KeyguardViewMediator", "handleNotifyStartedGoingToSleep");
                            }
                            StatusBarKeyguardViewManager statusBarKeyguardViewManager = (StatusBarKeyguardViewManager) keyguardViewMediator4.mKeyguardViewControllerLazy.get();
                            statusBarKeyguardViewManager.mIsSleeping = true;
                            WindowRootView windowRootView = ((NotificationShadeWindowControllerImpl) statusBarKeyguardViewManager.mNotificationShadeWindowController).mWindowRootView;
                            if (windowRootView != null && (windowInsetsController = windowRootView.getWindowInsetsController()) != null) {
                                windowInsetsController.setAnimationsDisabled(true);
                            }
                            NavigationBarView navigationBarView = statusBarKeyguardViewManager.mCentralSurfaces.getNavigationBarView();
                            if (navigationBarView != null) {
                                View view = navigationBarView.mVertical;
                                if (view != null) {
                                    view.animate().alpha(0.0f).setDuration(125L).start();
                                }
                                View view2 = navigationBarView.mHorizontal;
                                if (view2 != null) {
                                    view2.animate().alpha(0.0f).setDuration(125L).start();
                                }
                            }
                        } finally {
                        }
                        break;
                    }
                    break;
                case ViewNode.VISIBILITY_FIELD_NUMBER /* 18 */:
                    str = "SYSTEM_READY";
                    KeyguardViewMediator keyguardViewMediator5 = KeyguardViewMediator.this;
                    synchronized (keyguardViewMediator5) {
                        try {
                            if (KeyguardViewMediator.DEBUG) {
                                Log.d("KeyguardViewMediator", "onSystemReady");
                            }
                            keyguardViewMediator5.mSystemReady = true;
                            keyguardViewMediator5.doKeyguardLocked(null, true);
                            keyguardViewMediator5.mUpdateMonitor.registerCallback(keyguardViewMediator5.mUpdateCallback);
                            keyguardViewMediator5.adjustStatusBarLocked(false, false);
                            keyguardViewMediator5.mDreamOverlayStateController.addCallback(keyguardViewMediator5.mDreamOverlayStateCallback);
                            keyguardViewMediator5.mHandler.obtainMessage(20).sendToTarget();
                            DreamViewModel dreamViewModel = (DreamViewModel) keyguardViewMediator5.mDreamViewModel.get();
                            CommunalTransitionViewModel communalTransitionViewModel = (CommunalTransitionViewModel) keyguardViewMediator5.mCommunalTransitionViewModel.get();
                            JavaAdapter javaAdapter = keyguardViewMediator5.mJavaAdapter;
                            SafeFlow safeFlow = dreamViewModel.dreamAlpha;
                            KeyguardViewMediator$$ExternalSyntheticLambda14 keyguardViewMediator$$ExternalSyntheticLambda14 = new KeyguardViewMediator$$ExternalSyntheticLambda14(5);
                            keyguardViewMediator$$ExternalSyntheticLambda14.f$0 = keyguardViewMediator5;
                            VarHandle.storeStoreFence();
                            javaAdapter.alwaysCollectFlow(safeFlow, keyguardViewMediator$$ExternalSyntheticLambda14);
                            JavaAdapter javaAdapter2 = keyguardViewMediator5.mJavaAdapter;
                            DreamViewModel$special$$inlined$map$1 dreamViewModel$special$$inlined$map$1 = dreamViewModel.transitionEnded;
                            keyguardViewMediator5.mIsKeyguardStateRelevantToDream = false;
                            int i = 4;
                            KeyguardViewMediator$$ExternalSyntheticLambda14 keyguardViewMediator$$ExternalSyntheticLambda142 = new KeyguardViewMediator$$ExternalSyntheticLambda14(i);
                            keyguardViewMediator$$ExternalSyntheticLambda142.f$0 = keyguardViewMediator5;
                            VarHandle.storeStoreFence();
                            javaAdapter2.alwaysCollectFlow(dreamViewModel$special$$inlined$map$1, keyguardViewMediator$$ExternalSyntheticLambda142);
                            JavaAdapter javaAdapter3 = keyguardViewMediator5.mJavaAdapter;
                            Flow flow = dreamViewModel.transitioningFromOrToDream;
                            KeyguardViewMediator$$ExternalSyntheticLambda14 keyguardViewMediator$$ExternalSyntheticLambda143 = new KeyguardViewMediator$$ExternalSyntheticLambda14(2);
                            keyguardViewMediator$$ExternalSyntheticLambda143.f$0 = keyguardViewMediator5;
                            VarHandle.storeStoreFence();
                            javaAdapter3.alwaysCollectFlow(flow, keyguardViewMediator$$ExternalSyntheticLambda143);
                            JavaAdapter javaAdapter4 = keyguardViewMediator5.mJavaAdapter;
                            ReadonlyStateFlow readonlyStateFlow = communalTransitionViewModel.showCommunalFromOccluded;
                            KeyguardViewMediator$$ExternalSyntheticLambda14 keyguardViewMediator$$ExternalSyntheticLambda144 = new KeyguardViewMediator$$ExternalSyntheticLambda14(3);
                            keyguardViewMediator$$ExternalSyntheticLambda144.f$0 = keyguardViewMediator5;
                            VarHandle.storeStoreFence();
                            javaAdapter4.alwaysCollectFlow(readonlyStateFlow, keyguardViewMediator$$ExternalSyntheticLambda144);
                            JavaAdapter javaAdapter5 = keyguardViewMediator5.mJavaAdapter;
                            CommunalTransitionViewModel$special$$inlined$filter$1 communalTransitionViewModel$special$$inlined$filter$1 = communalTransitionViewModel.transitionFromOccludedEnded;
                            KeyguardViewMediator$$ExternalSyntheticLambda14 keyguardViewMediator$$ExternalSyntheticLambda145 = new KeyguardViewMediator$$ExternalSyntheticLambda14(i);
                            keyguardViewMediator$$ExternalSyntheticLambda145.f$0 = keyguardViewMediator5;
                            VarHandle.storeStoreFence();
                            javaAdapter5.alwaysCollectFlow(communalTransitionViewModel$special$$inlined$filter$1, keyguardViewMediator$$ExternalSyntheticLambda145);
                            UserTracker userTracker = keyguardViewMediator5.mUserTracker;
                            if (((UserTrackerImpl) userTracker).isUserSwitching) {
                                keyguardViewMediator5.mUserChangedCallback.onUserChanging(((UserTrackerImpl) userTracker).getUserId(), keyguardViewMediator5.mContext, new KeyguardViewMediator$$ExternalSyntheticLambda13());
                            }
                        } finally {
                        }
                        break;
                    }
                    keyguardViewMediator5.maybeSendUserPresentBroadcast();
                    break;
                case ViewNode.ELEVATION_FIELD_NUMBER /* 19 */:
                    str = "CANCEL_KEYGUARD_EXIT_ANIM";
                    Trace.beginSection("KeyguardViewMediator#handleMessage CANCEL_KEYGUARD_EXIT_ANIM");
                    KeyguardViewMediator keyguardViewMediator6 = KeyguardViewMediator.this;
                    int i2 = keyguardViewMediator6.mGoingAwayRequestedForUserId;
                    SelectedUserInteractor selectedUserInteractor = keyguardViewMediator6.mSelectedUserInteractor;
                    if (i2 != selectedUserInteractor.getSelectedUserId()) {
                        Log.e("KeyguardViewMediator", "Setting pendingLock = true due to userId mismatch. Requested: " + keyguardViewMediator6.mGoingAwayRequestedForUserId + ", current: " + selectedUserInteractor.getSelectedUserId());
                        keyguardViewMediator6.setPendingLock(true);
                    }
                    if (keyguardViewMediator6.mPendingLock) {
                        Log.d("KeyguardViewMediator", "#handleCancelKeyguardExitAnimation: keyguard exit animation cancelled. There's a pending lock, so we were cancelled because the device was locked again during the unlock sequence. We should end up locked.");
                        keyguardViewMediator6.mIsKeyguardExitAnimationCanceled = true;
                        keyguardViewMediator6.finishSurfaceBehindRemoteAnimation(true);
                        keyguardViewMediator6.maybeHandlePendingLock();
                    } else {
                        Log.d("KeyguardViewMediator", "#handleCancelKeyguardExitAnimation: keyguard exit animation cancelled. No pending lock, we should end up unlocked with the app/launcher visible.");
                        keyguardViewMediator6.showSurfaceBehindKeyguard();
                        keyguardViewMediator6.exitKeyguardAndFinishSurfaceBehindRemoteAnimation();
                    }
                    Trace.endSection();
                    break;
                case 20:
                    str = "BOOT_INTERACTOR";
                    KeyguardViewMediator.this.mTransitionBootInteractor.start();
                    break;
                case 21:
                    str = "BEFORE_USER_SWITCHING";
                    KeyguardViewMediator.this.handleBeforeUserSwitching(message.arg1, (Runnable) message.obj);
                    break;
                case 22:
                    str = "USER_SWITCHING";
                    KeyguardViewMediator.this.handleUserSwitching(message.arg1, (Runnable) message.obj);
                    break;
                case 23:
                    str = "USER_SWITCH_COMPLETE";
                    KeyguardViewMediator.this.handleUserSwitchComplete(message.arg1);
                    break;
            }
            Log.d("KeyguardViewMediator", "KeyguardViewMediator queue processing message: ".concat(str));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardViewMediator$15, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass15 implements Runnable {
        public /* synthetic */ KeyguardViewMediator this$0;

        /* JADX WARN: Removed duplicated region for block: B:18:0x0061  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                Method dump skipped, instruction units count: 236
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.KeyguardViewMediator.AnonymousClass15.run():void");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardViewMediator$16, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass16 implements IRemoteAnimationFinishedCallback {
        public /* synthetic */ KeyguardViewMediator this$0;
        public /* synthetic */ IRemoteAnimationFinishedCallback val$finishedCallback;

        public final IBinder asBinder() {
            return this.val$finishedCallback.asBinder();
        }

        public final void onAnimationFinished() {
            try {
                this.val$finishedCallback.onAnimationFinished();
            } catch (RemoteException e) {
                Slog.w("KeyguardViewMediator", "Failed to call onAnimationFinished", e);
            }
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            if (!keyguardViewMediator.mIsKeyguardExitAnimationCanceled) {
                keyguardViewMediator.onKeyguardExitFinished("onRemoteAnimationFinished");
                ((StatusBarKeyguardViewManager) this.this$0.mKeyguardViewControllerLazy.get()).hide(0L, 0L);
            }
            this.this$0.mInteractionJankMonitor.end(29);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardViewMediator$17, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass17 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Object this$0;
        public final /* synthetic */ IRemoteAnimationFinishedCallback val$finishedCallback;

        public /* synthetic */ AnonymousClass17(Object obj, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback, int i) {
            this.$r8$classId = i;
            this.this$0 = obj;
            this.val$finishedCallback = iRemoteAnimationFinishedCallback;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    try {
                        try {
                            this.val$finishedCallback.onAnimationFinished();
                            break;
                        } catch (RemoteException unused) {
                            Slog.e("KeyguardViewMediator", "RemoteException");
                            break;
                        }
                        return;
                    } finally {
                        ((KeyguardViewMediator) this.this$0).mInteractionJankMonitor.cancel(29);
                    }
                default:
                    super.onAnimationCancel(animator);
                    return;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    try {
                        try {
                            this.val$finishedCallback.onAnimationFinished();
                            break;
                        } catch (RemoteException unused) {
                            Slog.e("KeyguardViewMediator", "RemoteException");
                        }
                        return;
                    } finally {
                        ((KeyguardViewMediator) this.this$0).mInteractionJankMonitor.end(29);
                    }
                default:
                    try {
                        this.val$finishedCallback.onAnimationFinished();
                        AnonymousClass10 anonymousClass10 = (AnonymousClass10) this.this$0;
                        anonymousClass10.mUnoccludeAnimator = null;
                        KeyguardViewMediator.this.mInteractionJankMonitor.end(64);
                        return;
                    } catch (RemoteException e) {
                        Log.e("KeyguardViewMediator", "Failed to finish transition", e);
                        return;
                    }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardViewMediator$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements DreamOverlayStateController.Callback {
        public /* synthetic */ KeyguardViewMediator this$0;

        @Override // com.android.systemui.dreams.DreamOverlayStateController.Callback
        public final void onStateChanged() {
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            keyguardViewMediator.mDreamOverlayShowing = keyguardViewMediator.mDreamOverlayStateController.containsState(1);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardViewMediator$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements UserTracker.Callback {
        public /* synthetic */ KeyguardViewMediator this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onBeforeUserSwitching(int i, UserTrackerImpl$handleUserSwitchingCoroutines$2.AnonymousClass2.AnonymousClass1 anonymousClass1) {
            AnonymousClass14 anonymousClass14 = this.this$0.mHandler;
            anonymousClass14.sendMessage(anonymousClass14.obtainMessage(21, i, 0, anonymousClass1));
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            AnonymousClass14 anonymousClass14 = this.this$0.mHandler;
            anonymousClass14.sendMessage(anonymousClass14.obtainMessage(23, i, 0));
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanging(int i, Context context, Runnable runnable) {
            AnonymousClass14 anonymousClass14 = this.this$0.mHandler;
            anonymousClass14.sendMessage(anonymousClass14.obtainMessage(22, i, 0, runnable));
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardViewMediator$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ KeyguardViewMediator this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAuthFailed(BiometricSourceType biometricSourceType) {
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            int selectedUserId = keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId();
            if (keyguardViewMediator.mLockPatternUtils.isSecure(selectedUserId)) {
                keyguardViewMediator.mLockPatternUtils.getDevicePolicyManager().reportFailedBiometricAttempt(selectedUserId);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onBiometricAuthenticated(int i, BiometricSourceType biometricSourceType, boolean z) {
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            if (i != keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId()) {
                StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, "onBiometricAuthenticated() invoked for userId: ", ", current userId: ");
                sbM.append(keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId());
                Log.w("KeyguardViewMediator", sbM.toString());
            } else if (keyguardViewMediator.mLockPatternUtils.isSecure(i)) {
                keyguardViewMediator.mLockPatternUtils.getDevicePolicyManager().reportSuccessfulBiometricAttempt(i);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onDeviceProvisioned() {
            this.this$0.sendUserPresentBroadcast();
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onKeyguardVisibilityChanged(boolean z) {
            synchronized (this.this$0) {
                if (!z) {
                    try {
                        if (this.this$0.mPendingPinLock) {
                            Log.i("KeyguardViewMediator", "PIN lock requested, starting keyguard");
                            KeyguardViewMediator keyguardViewMediator = this.this$0;
                            keyguardViewMediator.mPendingPinLock = false;
                            keyguardViewMediator.doKeyguardLocked(null, true);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onSimStateChanged(int i, int i2, int i3) {
            boolean z;
            StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "onSimStateChanged(subId=", ", slotId=", ",state=");
            sbM.append(TelephonyManager.simStateToString(i3));
            sbM.append(")");
            Log.d("KeyguardViewMediator", sbM.toString());
            int size = this.this$0.mKeyguardStateCallbacks.size();
            boolean zIsSimPinSecure = this.this$0.mUpdateMonitor.isSimPinSecure();
            for (int i4 = size - 1; i4 >= 0; i4--) {
                try {
                    ((IKeyguardStateCallback) this.this$0.mKeyguardStateCallbacks.get(i4)).onSimSecureStateChanged(zIsSimPinSecure);
                } catch (RemoteException e) {
                    Slog.w("KeyguardViewMediator", "Failed to call onSimSecureStateChanged", e);
                    if (e instanceof DeadObjectException) {
                        this.this$0.mKeyguardStateCallbacks.remove(i4);
                    }
                }
            }
            synchronized (this.this$0) {
                int i5 = this.this$0.mLastSimStates.get(i2);
                z = i5 == 2 || i5 == 3;
                this.this$0.mLastSimStates.append(i2, i3);
            }
            if (i3 != 0 && i3 != 1) {
                if (i3 == 2 || i3 == 3) {
                    synchronized (this.this$0) {
                        try {
                            this.this$0.mSimWasLocked.append(i2, true);
                            KeyguardViewMediator keyguardViewMediator = this.this$0;
                            keyguardViewMediator.mPendingPinLock = true;
                            if (keyguardViewMediator.mShowing) {
                                keyguardViewMediator.resetStateLocked(true);
                            } else {
                                Log.d("KeyguardViewMediator", "INTENT_VALUE_ICC_LOCKED and keygaurd isn't showing; need to show keyguard so user can enter sim pin");
                                this.this$0.doKeyguardLocked(null, true);
                            }
                        } finally {
                        }
                    }
                    return;
                }
                if (i3 == 5) {
                    synchronized (this.this$0) {
                        try {
                            Log.d("KeyguardViewMediator", "READY, reset state? " + this.this$0.mShowing);
                            KeyguardViewMediator keyguardViewMediator2 = this.this$0;
                            if (keyguardViewMediator2.mShowing && keyguardViewMediator2.mSimWasLocked.get(i2, false)) {
                                Log.d("KeyguardViewMediator", "SIM moved to READY when the previously was locked. Reset the state.");
                                this.this$0.mSimWasLocked.append(i2, false);
                                this.this$0.resetStateLocked(true);
                            }
                        } finally {
                        }
                    }
                    return;
                }
                if (i3 != 6) {
                    if (i3 != 7) {
                        return;
                    }
                    synchronized (this.this$0) {
                        try {
                            if (this.this$0.mShowing) {
                                Log.d("KeyguardViewMediator", "PERM_DISABLED, resetStateLocked toshow permanently disabled message in lockscreen.");
                                this.this$0.resetStateLocked(true);
                            } else {
                                Log.d("KeyguardViewMediator", "PERM_DISABLED and keygaurd isn't showing.");
                                this.this$0.doKeyguardLocked(null, true);
                            }
                        } finally {
                        }
                    }
                    return;
                }
            }
            KeyguardViewMediator keyguardViewMediator3 = this.this$0;
            keyguardViewMediator3.mPendingPinLock = false;
            synchronized (keyguardViewMediator3) {
                try {
                    if (this.this$0.shouldWaitForProvisioning()) {
                        KeyguardViewMediator keyguardViewMediator4 = this.this$0;
                        if (keyguardViewMediator4.mShowing) {
                            keyguardViewMediator4.resetStateLocked(true);
                        } else {
                            Log.d("KeyguardViewMediator", "ICC_ABSENT isn't showing, we need to show the keyguard since the device isn't provisioned yet.");
                            this.this$0.doKeyguardLocked(null, true);
                        }
                    }
                    if (i3 == 1) {
                        if (z) {
                            Log.d("KeyguardViewMediator", "SIM moved to ABSENT when the previous state was locked. Reset the state.");
                            this.this$0.resetStateLocked(true);
                        }
                        this.this$0.mSimWasLocked.append(i2, false);
                    } else if (i3 == 6 && z) {
                        Log.d("KeyguardViewMediator", "SIM moved to NOT_READY when the previous state was locked. Reset the state.");
                        this.this$0.resetStateLocked(true);
                    }
                } finally {
                }
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onStrongAuthStateChanged(int i) {
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            if (i == keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId() && keyguardViewMediator.mUpdateMonitor.isUserInLockdown(i)) {
                keyguardViewMediator.doKeyguardLocked(null, true);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTrustChanged(int i) {
            if (i == this.this$0.mSelectedUserInteractor.getSelectedUserId()) {
                synchronized (this.this$0) {
                    KeyguardViewMediator keyguardViewMediator = this.this$0;
                    keyguardViewMediator.notifyTrustedChangedLocked(keyguardViewMediator.mUpdateMonitor.getUserHasTrust(i));
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardViewMediator$5, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass5 implements ViewMediatorCallback {
        public /* synthetic */ KeyguardViewMediator this$0;

        public final void keyguardGone() {
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            Lazy lazy = keyguardViewMediator.mKeyguardViewControllerLazy;
            Trace.beginSection("KeyguardViewMediator.mViewMediatorCallback#keyguardGone");
            if (KeyguardViewMediator.DEBUG) {
                Log.d("KeyguardViewMediator", "keyguardGone");
            }
            NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) ((StatusBarKeyguardViewManager) lazy.get()).mNotificationShadeWindowController;
            NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
            notificationShadeWindowState.keyguardGoingAway = false;
            notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
            KeyguardDisplayManager keyguardDisplayManager = keyguardViewMediator.mKeyguardDisplayManager;
            if (keyguardDisplayManager.mShowing) {
                MediaRouter mediaRouter = keyguardDisplayManager.mMediaRouter;
                if (mediaRouter != null) {
                    mediaRouter.removeCallback(keyguardDisplayManager.mMediaRouterCallback);
                }
                keyguardDisplayManager.updateDisplays(false);
            }
            keyguardDisplayManager.mShowing = false;
            KeyguardUpdateMonitor keyguardUpdateMonitor = keyguardViewMediator.mUpdateMonitor;
            Executor executor = keyguardUpdateMonitor.mBackgroundExecutor;
            KeyguardUpdateMonitor$$ExternalSyntheticLambda7 keyguardUpdateMonitor$$ExternalSyntheticLambda7 = new KeyguardUpdateMonitor$$ExternalSyntheticLambda7(6);
            keyguardUpdateMonitor$$ExternalSyntheticLambda7.f$0 = keyguardUpdateMonitor;
            VarHandle.storeStoreFence();
            executor.execute(keyguardUpdateMonitor$$ExternalSyntheticLambda7);
            if (keyguardViewMediator.mUnlockingAndWakingFromDream) {
                Log.d("KeyguardViewMediator", "waking from dream after unlock");
                keyguardViewMediator.setUnlockAndWakeFromDream(2, false);
                if (((KeyguardStateControllerImpl) keyguardViewMediator.mKeyguardStateController).mShowing) {
                    Log.d("KeyguardViewMediator", "keyguard showing after keyguardGone, dismiss");
                    ((StatusBarKeyguardViewManager) lazy.get()).notifyKeyguardAuthenticated(!keyguardViewMediator.mWakeAndUnlocking);
                } else {
                    Log.d("KeyguardViewMediator", "keyguard gone, waking up from dream");
                    PowerManager powerManager = keyguardViewMediator.mPM;
                    ((SystemClockImpl) keyguardViewMediator.mSystemClock).getClass();
                    powerManager.wakeUp(android.os.SystemClock.uptimeMillis(), keyguardViewMediator.mWakeAndUnlocking ? 17 : 4, "com.android.systemui:UNLOCK_DREAMING");
                }
            }
            Trace.endSection();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardViewMediator$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 implements ActivityTransitionAnimator.Controller {
        public /* synthetic */ KeyguardViewMediator this$0;

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final TransitionAnimator.State createAnimatorState() {
            int width = getTransitionContainer().getWidth();
            int height = getTransitionContainer().getHeight();
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            if (keyguardViewMediator.mUpdateMonitor.mSecureCameraLaunched) {
                float f = height / 3.0f;
                float f2 = width;
                float f3 = keyguardViewMediator.mPowerButtonY;
                float f4 = f / 2.0f;
                float f5 = keyguardViewMediator.mWindowCornerRadius;
                return new TransitionAnimator.State((int) (f3 - f4), (int) (f3 + f4), (int) (f2 - (f2 / 3.0f)), width, f5, f5);
            }
            ActivityTransitionAnimator.Companion companion = ActivityTransitionAnimator.Companion;
            RemoteAnimationTarget remoteAnimationTarget = keyguardViewMediator.mOccludingRemoteAnimationTarget;
            if (remoteAnimationTarget != null && remoteAnimationTarget.isTranslucent) {
                keyguardViewMediator.mIsOccludingWithTranslucentTask = false;
                return new TransitionAnimator.State(0, height, 0, width, 0.0f, 0.0f);
            }
            float f6 = height;
            float f7 = f6 / 2.0f;
            float f8 = width;
            float f9 = f8 / 2.0f;
            float f10 = f6 - f7;
            float f11 = f8 - f9;
            float f12 = keyguardViewMediator.mWindowCornerRadius;
            return new TransitionAnimator.State(((int) f10) / 2, (int) ((f10 / 2.0f) + f7), ((int) f11) / 2, (int) ((f11 / 2.0f) + f9), f12, f12);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final ViewGroup getTransitionContainer() {
            return (ViewGroup) ((StatusBarKeyguardViewManager) this.this$0.mKeyguardViewControllerLazy.get()).getViewRootImpl().getView();
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final boolean isLaunching() {
            return true;
        }

        @Override // com.android.systemui.animation.ActivityTransitionAnimator.Controller
        public final void onTransitionAnimationCancelled() {
            StringBuilder sb = new StringBuilder("Occlude launch animation cancelled. Occluded state is now: ");
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            sb.append(keyguardViewMediator.mOccluded);
            Log.d("KeyguardViewMediator", sb.toString());
            keyguardViewMediator.mOccludeAnimationPlaying = false;
            keyguardViewMediator.mCentralSurfaces.updateIsKeyguard(false);
            ((ScrimController) keyguardViewMediator.mScrimControllerLazy.get()).setOccludeAnimationPlaying(false);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationEnd(boolean z) {
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            if (z) {
                ((ShadeController) keyguardViewMediator.mShadeController.get()).instantCollapseShade();
            }
            keyguardViewMediator.mOccludeAnimationPlaying = false;
            keyguardViewMediator.mCentralSurfaces.updateIsKeyguard(false);
            ((ScrimController) keyguardViewMediator.mScrimControllerLazy.get()).setOccludeAnimationPlaying(false);
            keyguardViewMediator.mInteractionJankMonitor.end(64);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void onTransitionAnimationStart(boolean z) {
            KeyguardViewMediator keyguardViewMediator = this.this$0;
            keyguardViewMediator.mOccludeAnimationPlaying = true;
            ((ScrimController) keyguardViewMediator.mScrimControllerLazy.get()).setOccludeAnimationPlaying(true);
        }

        @Override // com.android.systemui.animation.TransitionAnimator.Controller
        public final void setTransitionContainer(ViewGroup viewGroup) {
            Log.wtf("KeyguardViewMediator", "Someone tried to change the launch container for the ActivityTransitionAnimator, which should never happen.");
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardViewMediator$9, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass9 extends IRemoteAnimationRunner.Stub {
        public final /* synthetic */ int $r8$classId = 0;
        public Object mOccludeByDreamAnimator;

        public AnonymousClass9() {
        }

        public final void onAnimationCancelled() {
            switch (this.$r8$classId) {
                case 0:
                    Executor mainExecutor = KeyguardViewMediator.this.mContext.getMainExecutor();
                    KeyguardViewMediator$$ExternalSyntheticLambda7 keyguardViewMediator$$ExternalSyntheticLambda7 = new KeyguardViewMediator$$ExternalSyntheticLambda7(2);
                    keyguardViewMediator$$ExternalSyntheticLambda7.f$0 = this;
                    VarHandle.storeStoreFence();
                    mainExecutor.execute(keyguardViewMediator$$ExternalSyntheticLambda7);
                    Log.d("KeyguardViewMediator", "OccludeByDreamAnimator#onAnimationCancelled. Set occluded = true");
                    KeyguardViewMediator.this.setOccluded(true, false);
                    break;
                default:
                    ((IRemoteAnimationRunner) this.mOccludeByDreamAnimator).onAnimationCancelled();
                    break;
            }
        }

        public final void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            RemoteAnimationTarget remoteAnimationTarget;
            switch (this.$r8$classId) {
                case 0:
                    if (remoteAnimationTargetArr == null || remoteAnimationTargetArr.length == 0 || (remoteAnimationTarget = remoteAnimationTargetArr[0]) == null) {
                        Log.d("KeyguardViewMediator", "No apps provided to the OccludeByDream runner; skipping occluding animation.");
                    } else {
                        ActivityManager.RunningTaskInfo runningTaskInfo = remoteAnimationTarget.taskInfo;
                        if (runningTaskInfo != null && runningTaskInfo.topActivityType == 5) {
                            SyncRtSurfaceTransactionApplier syncRtSurfaceTransactionApplier = new SyncRtSurfaceTransactionApplier(((StatusBarKeyguardViewManager) KeyguardViewMediator.this.mKeyguardViewControllerLazy.get()).getViewRootImpl().getView());
                            Executor mainExecutor = KeyguardViewMediator.this.mContext.getMainExecutor();
                            KeyguardViewMediator$9$$ExternalSyntheticLambda1 keyguardViewMediator$9$$ExternalSyntheticLambda1 = new KeyguardViewMediator$9$$ExternalSyntheticLambda1();
                            keyguardViewMediator$9$$ExternalSyntheticLambda1.f$0 = this;
                            keyguardViewMediator$9$$ExternalSyntheticLambda1.f$1 = remoteAnimationTarget;
                            keyguardViewMediator$9$$ExternalSyntheticLambda1.f$2 = syncRtSurfaceTransactionApplier;
                            keyguardViewMediator$9$$ExternalSyntheticLambda1.f$3 = iRemoteAnimationFinishedCallback;
                            VarHandle.storeStoreFence();
                            mainExecutor.execute(keyguardViewMediator$9$$ExternalSyntheticLambda1);
                        } else {
                            Log.w("KeyguardViewMediator", "The occluding app isn't Dream; finishing up. Please check that the config is correct.");
                        }
                    }
                    KeyguardViewMediator.this.setOccluded(true, false);
                    iRemoteAnimationFinishedCallback.onAnimationFinished();
                    break;
                default:
                    if (((StatusBarKeyguardViewManager) KeyguardViewMediator.this.mKeyguardViewControllerLazy.get()).getViewRootImpl() == null) {
                        Log.w("KeyguardViewMediator", "Skipping remote animation - view root not ready");
                        iRemoteAnimationFinishedCallback.onAnimationFinished();
                    } else {
                        ((IRemoteAnimationRunner) this.mOccludeByDreamAnimator).onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
                    }
                    break;
            }
        }

        public AnonymousClass9(IRemoteAnimationRunner iRemoteAnimationRunner) {
            this.mOccludeByDreamAnimator = iRemoteAnimationRunner;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DismissMessage {
        public IKeyguardDismissCallback mCallback;
        public CharSequence mMessage;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class LockNowCallback {
        public IRemoteCallback mRemoteCallback;
        public int mUserId;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OccludeActivityLaunchRemoteAnimationRunner extends IRemoteAnimationRunner.Stub {
        public final AnonymousClass6 mActivityLaunchController;
        public ActivityTransitionAnimator.Runner mRunner;
        public final /* synthetic */ KeyguardViewMediator this$0$1;

        public OccludeActivityLaunchRemoteAnimationRunner(AnonymousClass6 anonymousClass6) {
            this.this$0$1 = KeyguardViewMediator.this;
            this.mActivityLaunchController = anonymousClass6;
        }

        public final void onAnimationCancelled() {
            onAnimationCancelled$com$android$systemui$keyguard$KeyguardViewMediator$ActivityLaunchRemoteAnimationRunner();
            Log.d("KeyguardViewMediator", "Occlude animation cancelled by WM.");
            KeyguardViewMediator.this.mInteractionJankMonitor.cancel(64);
        }

        public final void onAnimationCancelled$com$android$systemui$keyguard$KeyguardViewMediator$ActivityLaunchRemoteAnimationRunner() {
            ActivityTransitionAnimator.Runner runner = this.mRunner;
            if (runner != null) {
                runner.onAnimationCancelled();
            }
        }

        public final void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            if (remoteAnimationTargetArr.length > 0) {
                KeyguardViewMediator.this.mOccludingRemoteAnimationTarget = remoteAnimationTargetArr[0];
            }
            onAnimationStart$com$android$systemui$keyguard$KeyguardViewMediator$ActivityLaunchRemoteAnimationRunner(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
            KeyguardViewMediator keyguardViewMediator = KeyguardViewMediator.this;
            keyguardViewMediator.mInteractionJankMonitor.begin(keyguardViewMediator.createInteractionJankMonitorConf(64, null).setTag("OCCLUDE"));
            Log.d("KeyguardViewMediator", "OccludeAnimator#onAnimationStart. Set occluded = true.");
            KeyguardViewMediator.this.setOccluded(true, false);
        }

        public final void onAnimationStart$com$android$systemui$keyguard$KeyguardViewMediator$ActivityLaunchRemoteAnimationRunner(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            ActivityTransitionAnimator.Runner runnerCreateEphemeralRunner = ((ActivityTransitionAnimator) this.this$0$1.mActivityTransitionAnimator.get()).createEphemeralRunner(this.mActivityLaunchController);
            this.mRunner = runnerCreateEphemeralRunner;
            runnerCreateEphemeralRunner.onAnimationStart(i, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OccludeActivityLaunchRemoteTransition extends RemoteTransitionStub {
        public final AnonymousClass6 mController;

        public OccludeActivityLaunchRemoteTransition(AnonymousClass6 anonymousClass6) {
            this.mController = anonymousClass6;
        }

        public final void mergeAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IBinder iBinder2, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            Log.d("KeyguardViewMediator", "Occlude animation cancelled by WM (mergeAnimation).");
            throw null;
        }

        public final void onTransitionConsumed(IBinder iBinder, boolean z) {
            Log.d("KeyguardViewMediator", "Occlude animation cancelled by WM (onTransitionConsumed).");
            throw null;
        }

        public final void startAnimation(IBinder iBinder, TransitionInfo transitionInfo, SurfaceControl.Transaction transaction, IRemoteTransitionFinishedCallback iRemoteTransitionFinishedCallback) {
            for (TransitionInfo.Change change : transitionInfo.getChanges()) {
                KeyguardViewMediator.this.mIsOccludingWithTranslucentTask = (change.getMode() == 1 || change.getMode() == 3) && (change.getFlags() & 4) != 0;
                if (KeyguardViewMediator.this.mIsOccludingWithTranslucentTask) {
                    break;
                }
            }
            ActivityTransitionAnimator activityTransitionAnimator = (ActivityTransitionAnimator) KeyguardViewMediator.this.mActivityTransitionAnimator.get();
            this.mController.getClass();
            new LinkedHashMap();
            activityTransitionAnimator.getClass();
            throw new IllegalStateException("Attempted to use the new APIs, but the animationLibraryShellMigration flag is disabled");
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class OnHideAnimationFinished implements Runnable {
        public final int mUserId;

        public OnHideAnimationFinished(int i) {
            this.mUserId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Log.d("KeyguardViewMediator", "OnHideAnimationFinished.run(" + this.mUserId + ")");
            KeyguardViewMediator keyguardViewMediator = KeyguardViewMediator.this;
            keyguardViewMediator.mHideAnimationRunning = false;
            int selectedUserId = keyguardViewMediator.mSelectedUserInteractor.getSelectedUserId();
            int i = this.mUserId;
            if (i == selectedUserId) {
                KeyguardViewMediator.m2317$$Nest$mtryKeyguardDone(KeyguardViewMediator.this, i);
                return;
            }
            Log.e("KeyguardViewMediator", "Not executing OnHideAnimationFinished.run() due to userId mismatch. Requested: " + this.mUserId + ", current: " + selectedUserId);
            ((ShadeController) KeyguardViewMediator.this.mShadeController.get()).instantCollapseShade();
            KeyguardViewMediator.this.resetStateLocked(true);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class StartKeyguardExitAnimParams {
        public long fadeoutDuration;
        public RemoteAnimationTarget[] mApps;
        public IRemoteAnimationFinishedCallback mFinishedCallback;
        public RemoteAnimationTarget[] mNonApps;
        public RemoteAnimationTarget[] mWallpapers;
        public long startTime;
    }

    /* JADX INFO: renamed from: -$$Nest$mhandleKeyguardDoneDrawing, reason: not valid java name */
    public static void m2312$$Nest$mhandleKeyguardDoneDrawing(KeyguardViewMediator keyguardViewMediator) {
        Trace.beginSection("KeyguardViewMediator#handleKeyguardDoneDrawing");
        synchronized (keyguardViewMediator) {
            try {
                boolean z = DEBUG;
                if (z) {
                    Log.d("KeyguardViewMediator", "handleKeyguardDoneDrawing");
                }
                if (keyguardViewMediator.mWaitingUntilKeyguardVisible) {
                    if (z) {
                        Log.d("KeyguardViewMediator", "handleKeyguardDoneDrawing: notifying mWaitingUntilKeyguardVisible");
                    }
                    keyguardViewMediator.mWaitingUntilKeyguardVisible = false;
                    keyguardViewMediator.notifyAll();
                    keyguardViewMediator.mHandler.removeMessages(8);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Trace.endSection();
    }

    /* JADX INFO: renamed from: -$$Nest$mhandleNotifyFinishedGoingToSleep, reason: not valid java name */
    public static void m2313$$Nest$mhandleNotifyFinishedGoingToSleep(KeyguardViewMediator keyguardViewMediator) {
        synchronized (keyguardViewMediator) {
            try {
                if (DEBUG) {
                    Log.d("KeyguardViewMediator", "handleNotifyFinishedGoingToSleep");
                }
                ((StatusBarKeyguardViewManager) keyguardViewMediator.mKeyguardViewControllerLazy.get()).mPrimaryBouncerInteractor.hide();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mhandleNotifyStartedWakingUp, reason: not valid java name */
    public static void m2314$$Nest$mhandleNotifyStartedWakingUp(KeyguardViewMediator keyguardViewMediator) {
        WindowInsetsController windowInsetsController;
        Trace.beginSection("KeyguardViewMediator#handleMotifyStartedWakingUp");
        synchronized (keyguardViewMediator) {
            try {
                if (DEBUG) {
                    Log.d("KeyguardViewMediator", "handleNotifyWakingUp");
                }
                StatusBarKeyguardViewManager statusBarKeyguardViewManager = (StatusBarKeyguardViewManager) keyguardViewMediator.mKeyguardViewControllerLazy.get();
                statusBarKeyguardViewManager.mIsSleeping = false;
                WindowRootView windowRootView = ((NotificationShadeWindowControllerImpl) statusBarKeyguardViewManager.mNotificationShadeWindowController).mWindowRootView;
                if (windowRootView != null && (windowInsetsController = windowRootView.getWindowInsetsController()) != null) {
                    windowInsetsController.setAnimationsDisabled(false);
                }
                NavigationBarView navigationBarView = statusBarKeyguardViewManager.mCentralSurfaces.getNavigationBarView();
                if (navigationBarView != null) {
                    View view = navigationBarView.mVertical;
                    if (view != null) {
                        view.animate().alpha(1.0f).setDuration(125L).start();
                    }
                    View view2 = navigationBarView.mHorizontal;
                    if (view2 != null) {
                        view2.animate().alpha(1.0f).setDuration(125L).start();
                    }
                }
                if (statusBarKeyguardViewManager.needsFullscreenBouncer()) {
                    statusBarKeyguardViewManager.showBouncerOrKeyguard(false, "onStartedWakingUp", false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Trace.endSection();
    }

    /* JADX INFO: renamed from: -$$Nest$mhandleReset, reason: not valid java name */
    public static void m2315$$Nest$mhandleReset(KeyguardViewMediator keyguardViewMediator, boolean z) {
        synchronized (keyguardViewMediator) {
            try {
                if (DEBUG) {
                    Log.d("KeyguardViewMediator", "handleReset");
                }
                ((StatusBarKeyguardViewManager) keyguardViewMediator.mKeyguardViewControllerLazy.get()).reset(z, false);
            } catch (Throwable th) {
                throw th;
            }
        }
        keyguardViewMediator.scheduleNonStrongBiometricIdleTimeout();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0047  */
    /* JADX INFO: renamed from: -$$Nest$mhandleSetOccluded, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m2316$$Nest$mhandleSetOccluded(com.android.systemui.keyguard.KeyguardViewMediator r4, boolean r5, boolean r6) {
        /*
            java.lang.String r0 = "isOccluded="
            java.lang.String r1 = "KeyguardViewMediator#handleSetOccluded"
            android.os.Trace.beginSection(r1)
            java.lang.String r1 = "KeyguardViewMediator"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "handleSetOccluded("
            r2.<init>(r3)
            r2.append(r5)
            java.lang.String r3 = ")"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            android.util.Log.d(r1, r2)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r6)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            r2 = 36080(0x8cf0, float:5.0559E-41)
            android.util.EventLog.writeEvent(r2, r1)
            com.android.internal.jank.InteractionJankMonitor r1 = r4.mInteractionJankMonitor
            r2 = 23
            r1.cancel(r2)
            monitor-enter(r4)
            r1 = 1
            r2 = 0
            if (r5 == 0) goto L47
            com.android.keyguard.KeyguardUpdateMonitor r3 = r4.mUpdateMonitor     // Catch: java.lang.Throwable -> L45
            boolean r3 = r3.mSecureCameraLaunched     // Catch: java.lang.Throwable -> L45
            if (r3 == 0) goto L47
            r3 = r1
            goto L48
        L45:
            r5 = move-exception
            goto L8a
        L47:
            r3 = r2
        L48:
            r4.mPowerGestureIntercepted = r3     // Catch: java.lang.Throwable -> L45
            boolean r3 = r4.mOccluded     // Catch: java.lang.Throwable -> L45
            if (r3 == r5) goto L66
            r4.mOccluded = r5     // Catch: java.lang.Throwable -> L45
            dagger.Lazy r3 = r4.mKeyguardViewControllerLazy     // Catch: java.lang.Throwable -> L45
            java.lang.Object r3 = r3.get()     // Catch: java.lang.Throwable -> L45
            com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager r3 = (com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager) r3     // Catch: java.lang.Throwable -> L45
            if (r6 == 0) goto L5f
            boolean r6 = r4.mDeviceInteractive     // Catch: java.lang.Throwable -> L45
            if (r6 == 0) goto L5f
            goto L60
        L5f:
            r1 = r2
        L60:
            r3.setOccluded(r5, r1)     // Catch: java.lang.Throwable -> L45
            r4.adjustStatusBarLocked(r2, r2)     // Catch: java.lang.Throwable -> L45
        L66:
            boolean r6 = com.android.systemui.keyguard.KeyguardViewMediator.DEBUG     // Catch: java.lang.Throwable -> L45
            if (r6 == 0) goto L85
            java.lang.String r6 = "KeyguardViewMediator"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L45
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L45
            r1.append(r5)     // Catch: java.lang.Throwable -> L45
            java.lang.String r5 = ",mPowerGestureIntercepted="
            r1.append(r5)     // Catch: java.lang.Throwable -> L45
            boolean r5 = r4.mPowerGestureIntercepted     // Catch: java.lang.Throwable -> L45
            r1.append(r5)     // Catch: java.lang.Throwable -> L45
            java.lang.String r5 = r1.toString()     // Catch: java.lang.Throwable -> L45
            android.util.Log.d(r6, r5)     // Catch: java.lang.Throwable -> L45
        L85:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L45
            android.os.Trace.endSection()
            return
        L8a:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L45
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.KeyguardViewMediator.m2316$$Nest$mhandleSetOccluded(com.android.systemui.keyguard.KeyguardViewMediator, boolean, boolean):void");
    }

    /* JADX INFO: renamed from: -$$Nest$mtryKeyguardDone, reason: not valid java name */
    public static void m2317$$Nest$mtryKeyguardDone(KeyguardViewMediator keyguardViewMediator, int i) {
        String str;
        if (keyguardViewMediator.mKeyguardDonePendingForUser == -10000) {
            str = "NO_KEYGUARD_DONE_PENDING";
        } else {
            str = "" + keyguardViewMediator.mKeyguardDonePendingForUser;
        }
        StringBuilder sbM = ActivityResultRegistry$register$3$$ExternalSyntheticOutline0.m("tryKeyguardDone: pendingForUser - ", str, ", animRan - ");
        sbM.append(keyguardViewMediator.mHideAnimationRun);
        sbM.append(" animRunning - ");
        sbM.append(keyguardViewMediator.mHideAnimationRunning);
        Log.d("KeyguardViewMediator", sbM.toString());
        if (keyguardViewMediator.mKeyguardDonePendingForUser == -10000 && keyguardViewMediator.mHideAnimationRun && !keyguardViewMediator.mHideAnimationRunning) {
            keyguardViewMediator.handleKeyguardDone();
            return;
        }
        if (keyguardViewMediator.mSurfaceBehindRemoteAnimationRunning) {
            keyguardViewMediator.exitKeyguardAndFinishSurfaceBehindRemoteAnimation();
            return;
        }
        if (keyguardViewMediator.mHideAnimationRun) {
            return;
        }
        if (DEBUG) {
            Log.d("KeyguardViewMediator", "tryKeyguardDone: starting pre-hide animation");
        }
        keyguardViewMediator.mHideAnimationRun = true;
        keyguardViewMediator.mHideAnimationRunning = true;
        ((StatusBarKeyguardViewManager) keyguardViewMediator.mKeyguardViewControllerLazy.get()).startPreHideAnimation(keyguardViewMediator.new OnHideAnimationFinished(i));
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [com.android.systemui.keyguard.KeyguardViewMediator$7] */
    /* JADX WARN: Type inference failed for: r6v4, types: [com.android.systemui.keyguard.KeyguardViewMediator$12] */
    /* JADX WARN: Type inference failed for: r6v5, types: [com.android.systemui.keyguard.KeyguardViewMediator$12] */
    public KeyguardViewMediator(IActivityTaskManager iActivityTaskManager, TrustManager trustManager, Context context, PowerManager powerManager, InteractionJankMonitor interactionJankMonitor, UiEventLogger uiEventLogger, IStatusBarService iStatusBarService, LockPatternUtils lockPatternUtils, KeyguardDisplayManager keyguardDisplayManager, KeyguardUpdateMonitor keyguardUpdateMonitor, BroadcastDispatcher broadcastDispatcher, FalsingCollector falsingCollector, DreamOverlayStateController dreamOverlayStateController, DumpManager dumpManager, SystemPropertiesHelper systemPropertiesHelper, DismissCallbackRegistry dismissCallbackRegistry, WindowManagerOcclusionManager windowManagerOcclusionManager, KeyguardInteractor keyguardInteractor, KeyguardTransitionBootInteractor keyguardTransitionBootInteractor, SessionTracker sessionTracker, NavigationModeController navigationModeController, ProcessWrapper processWrapper, UserTracker userTracker, StatusBarStateControllerImpl statusBarStateControllerImpl, DozeParameters dozeParameters, ScreenOffAnimationController screenOffAnimationController, KeyguardStateController keyguardStateController, UserSwitcherController userSwitcherController, SelectedUserInteractor selectedUserInteractor, DeviceConfigProxy deviceConfigProxy, JavaAdapter javaAdapter, SecureSettings secureSettings, SystemSettingsImpl systemSettingsImpl, SystemClock systemClock, WallpaperRepositoryImpl wallpaperRepositoryImpl, KeyguardTransitions keyguardTransitions, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8, Lazy lazy9, Lazy lazy10, Lazy lazy11, Lazy lazy12, Executor executor, CoroutineScope coroutineScope) {
        final int i = 1;
        final int i2 = 0;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnPropertiesChangedListener = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mDreamOverlayStateCallback = anonymousClass2;
        AnonymousClass3 anonymousClass3 = new AnonymousClass3();
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass3;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateCallback = anonymousClass4;
        AnonymousClass5 anonymousClass5 = new AnonymousClass5();
        anonymousClass5.this$0 = this;
        VarHandle.storeStoreFence();
        this.mViewMediatorCallback = anonymousClass5;
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOccludeAnimationController = anonymousClass6;
        this.mExitAnimationRunner = new IRemoteAnimationRunner.Stub() { // from class: com.android.systemui.keyguard.KeyguardViewMediator.7
            public final void onAnimationCancelled() {
                KeyguardViewMediator keyguardViewMediator = KeyguardViewMediator.this;
                Trace.beginSection("KeyguardViewMediator#cancelKeyguardExitAnimation");
                AnonymousClass14 anonymousClass14 = keyguardViewMediator.mHandler;
                anonymousClass14.sendMessage(anonymousClass14.obtainMessage(19));
                Trace.endSection();
            }

            public final void onAnimationStart(int i3, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
                Trace.beginSection("mExitAnimationRunner.onAnimationStart#startKeyguardExitAnimation");
                KeyguardViewMediator.this.startKeyguardExitAnimation(0L, 0L, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, iRemoteAnimationFinishedCallback);
                Trace.endSection();
            }
        };
        this.mAppearAnimationRunner = new AnonymousClass8();
        this.mOccludeTransition = new OccludeActivityLaunchRemoteTransition(anonymousClass6);
        this.mOccludeAnimationRunner = new OccludeActivityLaunchRemoteAnimationRunner(anonymousClass6);
        this.mOccludeByDreamAnimationRunner = new AnonymousClass9();
        this.mUnoccludeAnimationRunner = new AnonymousClass10();
        AnonymousClass11 anonymousClass11 = new AnonymousClass11();
        anonymousClass11.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardStateControllerCallback = anonymousClass11;
        this.mIsOccludingWithTranslucentTask = false;
        this.mShowCommunalWhenUnoccluding = false;
        this.mIsKeyguardStateRelevantToDream = false;
        this.mDelayedLockBroadcastReceiver = new BroadcastReceiver(this) { // from class: com.android.systemui.keyguard.KeyguardViewMediator.12
            public final /* synthetic */ KeyguardViewMediator this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                switch (i2) {
                    case 0:
                        if ("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_KEYGUARD".equals(intent.getAction())) {
                            this.this$0.doDelayedKeyguardAction(intent.getIntExtra("seq", 0));
                            return;
                        }
                        if ("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_LOCK".equals(intent.getAction())) {
                            int intExtra = intent.getIntExtra("seq", 0);
                            int intExtra2 = intent.getIntExtra("android.intent.extra.USER_ID", 0);
                            if (intExtra2 != 0) {
                                synchronized (this.this$0) {
                                    KeyguardViewMediator keyguardViewMediator = this.this$0;
                                    if (keyguardViewMediator.mDelayedProfileShowingSequence == intExtra) {
                                        keyguardViewMediator.mTrustManager.setDeviceLockedForUser(intExtra2, true);
                                    }
                                    break;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if ("android.intent.action.ACTION_SHUTDOWN".equals(intent.getAction())) {
                            synchronized (this.this$0) {
                                this.this$0.mShuttingDown = true;
                                break;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        this.mBroadcastReceiver = new BroadcastReceiver(this) { // from class: com.android.systemui.keyguard.KeyguardViewMediator.12
            public final /* synthetic */ KeyguardViewMediator this$0;

            {
                this.this$0 = this;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                switch (i) {
                    case 0:
                        if ("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_KEYGUARD".equals(intent.getAction())) {
                            this.this$0.doDelayedKeyguardAction(intent.getIntExtra("seq", 0));
                            return;
                        }
                        if ("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_LOCK".equals(intent.getAction())) {
                            int intExtra = intent.getIntExtra("seq", 0);
                            int intExtra2 = intent.getIntExtra("android.intent.extra.USER_ID", 0);
                            if (intExtra2 != 0) {
                                synchronized (this.this$0) {
                                    KeyguardViewMediator keyguardViewMediator = this.this$0;
                                    if (keyguardViewMediator.mDelayedProfileShowingSequence == intExtra) {
                                        keyguardViewMediator.mTrustManager.setDeviceLockedForUser(intExtra2, true);
                                    }
                                    break;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    default:
                        if ("android.intent.action.ACTION_SHUTDOWN".equals(intent.getAction())) {
                            synchronized (this.this$0) {
                                this.this$0.mShuttingDown = true;
                                break;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        AnonymousClass14 anonymousClass14 = new AnonymousClass14(Looper.myLooper());
        this.mHandler = anonymousClass14;
        AnonymousClass15 anonymousClass15 = new AnonymousClass15();
        anonymousClass15.this$0 = this;
        VarHandle.storeStoreFence();
        this.mKeyguardGoingAwayRunnable = anonymousClass15;
        this.mContext = context;
        this.mUserTracker = userTracker;
        this.mFalsingCollector = falsingCollector;
        this.mLockPatternUtils = lockPatternUtils;
        this.mBroadcastDispatcher = broadcastDispatcher;
        this.mKeyguardViewControllerLazy = lazy;
        this.mDismissCallbackRegistry = dismissCallbackRegistry;
        this.mUiBgExecutor = executor;
        this.mUpdateMonitor = keyguardUpdateMonitor;
        this.mPM = powerManager;
        this.mTrustManager = trustManager;
        this.mUserSwitcherController = userSwitcherController;
        this.mSecureSettings = secureSettings;
        this.mSystemSettings = systemSettingsImpl;
        this.mSystemClock = systemClock;
        this.mProcessWrapper = processWrapper;
        this.mSystemPropertiesHelper = systemPropertiesHelper;
        this.mStatusBarService = iStatusBarService;
        this.mKeyguardDisplayManager = keyguardDisplayManager;
        this.mShadeController = lazy4;
        dumpManager.registerDumpable(this);
        this.mKeyguardTransitions = keyguardTransitions;
        this.mNotificationShadeWindowControllerLazy = lazy5;
        deviceConfigProxy.getClass();
        this.mShowHomeOverLockscreen = DeviceConfig.getBoolean("systemui", "nav_bar_handle_show_over_lockscreen", true);
        KeyguardViewMediator$$ExternalSyntheticLambda3 keyguardViewMediator$$ExternalSyntheticLambda3 = new KeyguardViewMediator$$ExternalSyntheticLambda3();
        keyguardViewMediator$$ExternalSyntheticLambda3.f$0 = anonymousClass14;
        VarHandle.storeStoreFence();
        DeviceConfig.addOnPropertiesChangedListener("systemui", keyguardViewMediator$$ExternalSyntheticLambda3, anonymousClass1);
        KeyguardViewMediator$$ExternalSyntheticLambda4 keyguardViewMediator$$ExternalSyntheticLambda4 = new KeyguardViewMediator$$ExternalSyntheticLambda4();
        keyguardViewMediator$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        this.mInGestureNavigationMode = QuickStepContract.isGesturalMode(navigationModeController.addListener(keyguardViewMediator$$ExternalSyntheticLambda4));
        this.mDozeParameters = dozeParameters;
        this.mSelectedUserInteractor = selectedUserInteractor;
        this.mKeyguardInteractor = keyguardInteractor;
        this.mTransitionBootInteractor = keyguardTransitionBootInteractor;
        this.mCommunalSceneInteractor = lazy11;
        this.mCommunalSettingsInteractor = lazy12;
        this.mStatusBarStateController = statusBarStateControllerImpl;
        statusBarStateControllerImpl.addCallback((StatusBarStateController.StateListener) this);
        this.mKeyguardStateController = keyguardStateController;
        ((KeyguardStateControllerImpl) keyguardStateController).addCallback(anonymousClass11);
        this.mKeyguardUnlockAnimationControllerLazy = lazy2;
        this.mScreenOffAnimationController = screenOffAnimationController;
        this.mInteractionJankMonitor = interactionJankMonitor;
        this.mDreamOverlayStateController = dreamOverlayStateController;
        this.mJavaAdapter = javaAdapter;
        this.mWallpaperRepository = wallpaperRepositoryImpl;
        this.mActivityTransitionAnimator = lazy6;
        this.mScrimControllerLazy = lazy7;
        this.mActivityTaskManagerService = iActivityTaskManager;
        this.mPowerButtonY = context.getResources().getDimensionPixelSize(R.dimen.physical_power_button_center_screen_location_y);
        this.mWindowCornerRadius = ScreenDecorationsUtils.getWindowCornerRadius(context);
        this.mDreamOpenAnimationDuration = (int) LockscreenToDreamingTransitionViewModel.DREAMING_ANIMATION_DURATION_MS;
        this.mUiEventLogger = uiEventLogger;
        this.mSessionTracker = sessionTracker;
        this.mDreamViewModel = lazy8;
        this.mCommunalTransitionViewModel = lazy9;
        this.mApplicationScope = coroutineScope;
        this.mOrderUnlockAndWake = context.getResources().getBoolean(android.R.bool.config_remoteInsetsControllerSystemBarsCanBeShownByUserAction);
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "show keyguard");
        this.mShowKeyguardWakeLock = wakeLockNewWakeLock;
        wakeLockNewWakeLock.setReferenceCounted(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void adjustStatusBarLocked(boolean r7, boolean r8) {
        /*
            Method dump skipped, instruction units count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.KeyguardViewMediator.adjustStatusBarLocked(boolean, boolean):void");
    }

    public final InteractionJankMonitor.Configuration.Builder createInteractionJankMonitorConf(int i, String str) {
        InteractionJankMonitor.Configuration.Builder builderWithView = InteractionJankMonitor.Configuration.Builder.withView(i, ((StatusBarKeyguardViewManager) this.mKeyguardViewControllerLazy.get()).getViewRootImpl().getView());
        return str != null ? builderWithView.setTag(str) : builderWithView;
    }

    public final void dismiss(IKeyguardDismissCallback iKeyguardDismissCallback, CharSequence charSequence) {
        if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway) {
            Log.i("KeyguardViewMediator", "Ignoring dismiss because we're already going away.");
            return;
        }
        DismissMessage dismissMessage = new DismissMessage();
        dismissMessage.mCallback = iKeyguardDismissCallback;
        dismissMessage.mMessage = charSequence;
        VarHandle.storeStoreFence();
        this.mHandler.obtainMessage(11, dismissMessage).sendToTarget();
    }

    public void doDelayedKeyguardAction(int i) {
        if (DEBUG) {
            BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(i, "received DELAYED_KEYGUARD_ACTION with seq = ", ", mDelayedShowingSequence = "), this.mDelayedShowingSequence, "KeyguardViewMediator");
        }
        synchronized (this) {
            try {
                if (this.mDelayedShowingSequence == i) {
                    doKeyguardLocked(null, !this.mUpdateMonitor.mIsDreaming);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void doKeyguardForChildProfilesLocked() {
        for (UserInfo userInfo : ((UserTrackerImpl) this.mUserTracker).getUserProfiles()) {
            if (userInfo.isEnabled()) {
                int i = userInfo.id;
                if (this.mLockPatternUtils.isSeparateProfileChallengeEnabled(i)) {
                    this.mTrustManager.setDeviceLockedForUser(i, true);
                }
            }
        }
    }

    public final void doKeyguardLaterLocked(long j) {
        SystemClock systemClock = this.mSystemClock;
        ((SystemClockImpl) systemClock).getClass();
        long jElapsedRealtime = android.os.SystemClock.elapsedRealtime() + j;
        Intent intent = new Intent("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_KEYGUARD");
        intent.setPackage(this.mContext.getPackageName());
        intent.putExtra("seq", this.mDelayedShowingSequence);
        intent.addFlags(268435456);
        this.mAlarmManager.setExactAndAllowWhileIdle(2, jElapsedRealtime, PendingIntent.getBroadcast(this.mContext, 0, intent, 335544320));
        if (DEBUG) {
            BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0.m(new StringBuilder("setting alarm to turn off keyguard, seq = "), this.mDelayedShowingSequence, "KeyguardViewMediator");
        }
        for (UserInfo userInfo : ((UserTrackerImpl) this.mUserTracker).getUserProfiles()) {
            if (userInfo.isEnabled()) {
                int i = userInfo.id;
                if (this.mLockPatternUtils.isSeparateProfileChallengeEnabled(i)) {
                    long lockTimeout = getLockTimeout(i);
                    if (lockTimeout == 0) {
                        doKeyguardForChildProfilesLocked();
                    } else {
                        ((SystemClockImpl) systemClock).getClass();
                        long jElapsedRealtime2 = android.os.SystemClock.elapsedRealtime() + lockTimeout;
                        Intent intent2 = new Intent("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_LOCK");
                        intent2.setPackage(this.mContext.getPackageName());
                        intent2.putExtra("seq", this.mDelayedProfileShowingSequence);
                        intent2.putExtra("android.intent.extra.USER_ID", i);
                        intent2.addFlags(268435456);
                        this.mAlarmManager.setExactAndAllowWhileIdle(2, jElapsedRealtime2, PendingIntent.getBroadcast(this.mContext, 0, intent2, 335544320));
                    }
                }
            }
        }
    }

    public final void doKeyguardLocked(Bundle bundle, boolean z) {
        boolean z2 = false;
        if (bundle != null && bundle.getBoolean("extra_trigger_hub")) {
            if (!((Boolean) ((CommunalSettingsInteractor) this.mCommunalSettingsInteractor.get()).autoOpenEnabled.$$delegate_0.getValue()).booleanValue()) {
                this.mPM.goToSleep(android.os.SystemClock.uptimeMillis(), 4, 0);
                return;
            }
            ((CommunalSceneInteractor) this.mCommunalSceneInteractor.get()).showHubFromPowerButton();
        }
        int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
        if (bundle != null && bundle.getBinder("onSwitchCallback") != null) {
            IRemoteCallback iRemoteCallbackAsInterface = IRemoteCallback.Stub.asInterface(bundle.getBinder("onSwitchCallback"));
            LockNowCallback lockNowCallback = new LockNowCallback();
            lockNowCallback.mUserId = selectedUserId;
            lockNowCallback.mRemoteCallback = iRemoteCallbackAsInterface;
            VarHandle.storeStoreFence();
            synchronized (this.mLockNowCallbacks) {
                this.mLockNowCallbacks.add(lockNowCallback);
            }
            ExifInterface$$ExternalSyntheticOutline0.m(selectedUserId, "LockNowCallback required for user: ", "KeyguardViewMediator");
        }
        if (!this.mExternallyEnabled && !this.mUpdateMonitor.isUserInLockdown(this.mSelectedUserInteractor.getSelectedUserId())) {
            if (DEBUG) {
                Log.d("KeyguardViewMediator", "doKeyguard: not showing because externally disabled");
            }
            notifyLockNowCallback();
            this.mNeedToReshowWhenReenabled = true;
            return;
        }
        if (this.mShowing && ((KeyguardStateControllerImpl) this.mKeyguardStateController).mShowing) {
            if (!this.mPM.isInteractive() || this.mHiding) {
                Log.e("KeyguardViewMediator", "doKeyguard: already showing, but re-showing because we're interactive or were in the middle of hiding.");
                notifyLockNowCallback();
            } else {
                if (!((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway) {
                    if (DEBUG) {
                        Log.d("KeyguardViewMediator", "doKeyguard: not showing (instead, resetting) because it is already showing, we're interactive, we were not previously hiding. It should be safe to short-circuit here.");
                    }
                    if (z) {
                        resetStateLocked(false);
                    }
                    notifyLockNowCallback();
                    return;
                }
                Log.e("KeyguardViewMediator", "doKeyguard: we're still showing, but going away. Re-show the keyguard rather than short-circuiting and resetting.");
            }
        }
        boolean z3 = this.mUpdateMonitor.isSimPinSecure() || ((SubscriptionManager.isValidSubscriptionId(this.mUpdateMonitor.getNextSubIdForState(1)) || SubscriptionManager.isValidSubscriptionId(this.mUpdateMonitor.getNextSubIdForState(7))) && !SystemProperties.getBoolean("keyguard.no_require_sim", false));
        if (!z3 && shouldWaitForProvisioning()) {
            if (DEBUG) {
                Log.d("KeyguardViewMediator", "doKeyguard: not showing because device isn't provisioned and the sim is not locked or missing");
            }
            notifyLockNowCallback();
            return;
        }
        if (bundle != null && bundle.getBoolean("force_show", false)) {
            z2 = true;
        }
        if (!this.mLockPatternUtils.isLockScreenDisabled(this.mSelectedUserInteractor.getSelectedUserId()) || z3 || z2) {
            if (DEBUG) {
                Log.d("KeyguardViewMediator", "doKeyguard: showing the lock screen");
            }
            showKeyguard(bundle);
        } else {
            if (DEBUG) {
                Log.d("KeyguardViewMediator", "doKeyguard: not showing because lockscreen is off");
            }
            notifyLockNowCallback();
        }
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.print("  mSystemReady: ");
        printWriter.println(this.mSystemReady);
        printWriter.print("  mBootCompleted: ");
        printWriter.println(this.mBootCompleted);
        printWriter.print("  mBootSendUserPresent: ");
        printWriter.println(this.mBootSendUserPresent);
        printWriter.print("  mExternallyEnabled: ");
        printWriter.println(this.mExternallyEnabled);
        printWriter.print("  mShuttingDown: ");
        printWriter.println(this.mShuttingDown);
        printWriter.print("  mNeedToReshowWhenReenabled: ");
        printWriter.println(this.mNeedToReshowWhenReenabled);
        printWriter.print("  mShowing: ");
        printWriter.println(this.mShowing);
        printWriter.print("  mInputRestricted: ");
        printWriter.println(this.mInputRestricted);
        printWriter.print("  mOccluded: ");
        printWriter.println(this.mOccluded);
        printWriter.print("  mDelayedShowingSequence: ");
        printWriter.println(this.mDelayedShowingSequence);
        printWriter.print("  mDeviceInteractive: ");
        printWriter.println(this.mDeviceInteractive);
        printWriter.print("  mGoingToSleep: ");
        printWriter.println(this.mGoingToSleep);
        printWriter.print("  mHiding: ");
        printWriter.println(this.mHiding);
        printWriter.print("  mDozing: ");
        printWriter.println(this.mDozing);
        printWriter.print("  mAodShowing: ");
        printWriter.println(this.mAodShowing);
        printWriter.print("  mWaitingUntilKeyguardVisible: ");
        printWriter.println(this.mWaitingUntilKeyguardVisible);
        printWriter.print("  mKeyguardDonePendingForUser: ");
        printWriter.println(this.mKeyguardDonePendingForUser);
        printWriter.print("  mHideAnimationRun: ");
        printWriter.println(this.mHideAnimationRun);
        printWriter.print("  mPendingReset: ");
        printWriter.println(this.mPendingReset);
        printWriter.print("  mPendingLock: ");
        printWriter.println(this.mPendingLock);
        printWriter.print("  wakeAndUnlocking: ");
        printWriter.println(this.mWakeAndUnlocking);
        printWriter.print("  mPendingPinLock: ");
        printWriter.println(this.mPendingPinLock);
        printWriter.print("  mPowerGestureIntercepted: ");
        printWriter.println(this.mPowerGestureIntercepted);
    }

    public final void exitKeyguardAndFinishSurfaceBehindRemoteAnimation() {
        Log.d("KeyguardViewMediator", "exitKeyguardAndFinishSurfaceBehindRemoteAnimation");
        if (!this.mSurfaceBehindRemoteAnimationRunning && !this.mSurfaceBehindRemoteAnimationRequested) {
            Log.d("KeyguardViewMediator", "skip onKeyguardExitRemoteAnimationFinished showKeyguard=false surfaceAnimationRunning=" + this.mSurfaceBehindRemoteAnimationRunning + " surfaceAnimationRequested=" + this.mSurfaceBehindRemoteAnimationRequested);
            return;
        }
        ((StatusBarKeyguardViewManager) this.mKeyguardViewControllerLazy.get()).mShadeLockscreenInteractor.blockExpansionForCurrentTouch();
        boolean z = this.mShowing;
        InteractionJankMonitor.getInstance().end(29);
        KeyguardViewMediator$$ExternalSyntheticLambda1 keyguardViewMediator$$ExternalSyntheticLambda1 = new KeyguardViewMediator$$ExternalSyntheticLambda1(0);
        keyguardViewMediator$$ExternalSyntheticLambda1.f$0 = this;
        keyguardViewMediator$$ExternalSyntheticLambda1.f$1 = z;
        VarHandle.storeStoreFence();
        postAfterTraversal(keyguardViewMediator$$ExternalSyntheticLambda1);
    }

    public final void finishSurfaceBehindRemoteAnimation(boolean z) {
        ((KeyguardUnlockAnimationController) this.mKeyguardUnlockAnimationControllerLazy.get()).notifyFinishedKeyguardExitAnimation(z);
        this.mSurfaceBehindRemoteAnimationRequested = false;
        this.mSurfaceBehindRemoteAnimationRunning = false;
        ((KeyguardStateControllerImpl) this.mKeyguardStateController).notifyKeyguardGoingAway(false);
        IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.mSurfaceBehindRemoteAnimationFinishedCallback;
        if (iRemoteAnimationFinishedCallback != null) {
            try {
                iRemoteAnimationFinishedCallback.onAnimationFinished();
            } finally {
                try {
                } finally {
                }
            }
        }
        if (z) {
            this.mKeyguardInteractor.showKeyguard();
        }
    }

    public final void finishUnoccludeAnimation() {
        IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback = this.mUnoccludeFinishedCallback;
        if (iRemoteAnimationFinishedCallback == null) {
            return;
        }
        try {
            iRemoteAnimationFinishedCallback.onAnimationFinished();
            this.mUnoccludeFinishedCallback = null;
        } catch (RemoteException e) {
            Log.e("KeyguardViewMediator", "Wasn't able to callback", e);
        }
        this.mInteractionJankMonitor.end(64);
    }

    public final long getLockTimeout(int i) {
        long intForUser = this.mSecureSettings.getIntForUser(5000, "lock_screen_lock_after_timeout", i);
        long maximumTimeToLock = this.mLockPatternUtils.getDevicePolicyManager().getMaximumTimeToLock(null, i);
        return maximumTimeToLock <= 0 ? intForUser : Math.max(Math.min(maximumTimeToLock - Math.max(this.mSystemSettings.getIntForUser(30000, "screen_off_timeout", i), 0L), intForUser), 0L);
    }

    public void handleBeforeUserSwitching(int i, Runnable runnable) {
        Log.d("KeyguardViewMediator", String.format("onBeforeUserSwitching %d", Integer.valueOf(i)));
        synchronized (this) {
            try {
                this.mHandler.removeCallbacksAndMessages(this.mDismissToken);
                this.mHandler.removeMessages(12);
                this.mHandler.removeMessages(11);
                this.mHandler.removeMessages(2);
                this.mIsKeyguardExitAnimationCanceled = true;
                notifyTrustedChangedLocked(this.mUpdateMonitor.getUserHasTrust(i));
                resetKeyguardDonePendingLocked();
                adjustStatusBarLocked(false, false);
                ((KeyguardStateControllerImpl) this.mKeyguardStateController).notifyKeyguardGoingAway(false);
                if (!this.mLockPatternUtils.isSecure(i) || this.mShowing) {
                    resetStateLocked(true);
                } else {
                    doKeyguardLocked(null, true);
                }
                runnable.run();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void handleHide() {
        Trace.beginSection("KeyguardViewMediator#handleHide");
        if (this.mAodShowing) {
            PowerManager powerManager = this.mPM;
            ((SystemClockImpl) this.mSystemClock).getClass();
            powerManager.wakeUp(android.os.SystemClock.uptimeMillis(), 4, "com.android.systemui:BOUNCER_DOZING");
        }
        synchronized (this) {
            try {
                if (DEBUG) {
                    Log.d("KeyguardViewMediator", "handleHide");
                }
                if (!this.mWakeAndUnlocking) {
                    setUnlockAndWakeFromDream(0, this.mStatusBarStateController.mIsDreaming && this.mPM.isInteractive());
                }
                if (!this.mBootCompleted || ((!this.mShowing || this.mOccluded) && !this.mUnlockingAndWakingFromDream)) {
                    StatusBarKeyguardViewManager statusBarKeyguardViewManager = (StatusBarKeyguardViewManager) this.mKeyguardViewControllerLazy.get();
                    ((SystemClockImpl) this.mSystemClock).getClass();
                    statusBarKeyguardViewManager.hide(android.os.SystemClock.uptimeMillis() + this.mHideAnimation.getStartOffset(), this.mHideAnimation.getDuration());
                    onKeyguardExitFinished("Hiding keyguard while occluded. Just hide the keyguard view and exit.");
                } else {
                    if (this.mUnlockingAndWakingFromDream) {
                        Log.d("KeyguardViewMediator", "hiding keyguard before waking from dream");
                    }
                    this.mHiding = true;
                    this.mLastHideRequest = this.mLastShowRequest;
                    this.mKeyguardGoingAwayRunnable.run();
                }
                if ((this.mDreamOverlayShowing || this.mUpdateMonitor.mIsDreaming) && !this.mOrderUnlockAndWake) {
                    PowerManager powerManager2 = this.mPM;
                    ((SystemClockImpl) this.mSystemClock).getClass();
                    powerManager2.wakeUp(android.os.SystemClock.uptimeMillis(), 4, "com.android.systemui:UNLOCK_DREAMING");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Trace.endSection();
    }

    public final void handleKeyguardDone() {
        Trace.beginSection("KeyguardViewMediator#handleKeyguardDone");
        int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
        Executor executor = this.mUiBgExecutor;
        KeyguardViewMediator$$ExternalSyntheticLambda9 keyguardViewMediator$$ExternalSyntheticLambda9 = new KeyguardViewMediator$$ExternalSyntheticLambda9(2);
        keyguardViewMediator$$ExternalSyntheticLambda9.f$0 = this;
        keyguardViewMediator$$ExternalSyntheticLambda9.f$1 = selectedUserId;
        VarHandle.storeStoreFence();
        executor.execute(keyguardViewMediator$$ExternalSyntheticLambda9);
        if (DEBUG) {
            Log.d("KeyguardViewMediator", "handleKeyguardDone");
        }
        synchronized (this) {
            resetKeyguardDonePendingLocked();
        }
        if (this.mGoingToSleep) {
            this.mUpdateMonitor.clearFingerprintRecognized(selectedUserId);
            Log.i("KeyguardViewMediator", "Device is going to sleep, aborting keyguardDone");
        } else {
            setPendingLock(false);
            handleHide();
            this.mKeyguardInteractor.repository.keyguardDoneAnimationsFinished.tryEmit(Unit.INSTANCE);
            this.mUpdateMonitor.clearFingerprintRecognized(selectedUserId);
        }
        Trace.endSection();
    }

    public final void handleShowInner(Bundle bundle) {
        boolean z = bundle != null && bundle.getBoolean("show_dismissible", false);
        int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
        if (z) {
            this.mUpdateMonitor.setForceIsDismissibleKeyguard(true);
        } else if (this.mLockPatternUtils.isSecure(selectedUserId)) {
            this.mLockPatternUtils.getDevicePolicyManager().reportKeyguardSecured(selectedUserId);
        }
        synchronized (this) {
            try {
                if (!this.mSystemReady) {
                    if (DEBUG) {
                        Log.d("KeyguardViewMediator", "ignoring handleShow because system is not ready.");
                    }
                    notifyLockNowCallback();
                    return;
                }
                if (DEBUG) {
                    Log.d("KeyguardViewMediator", "handleShow");
                }
                this.mKeyguardExitAnimationRunner = null;
                this.mWakeAndUnlocking = false;
                setUnlockAndWakeFromDream(1, false);
                setPendingLock(false);
                boolean z2 = this.mHiding || ((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway;
                if (z2) {
                    Log.d("KeyguardViewMediator", "Forcing setShowingLocked because one of these is true:mHiding=" + this.mHiding + ", keyguardGoingAway=" + ((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway + ", which means we're showing in the middle of hiding.");
                }
                setShowingLocked(true, "handleShowInner", z2);
                this.mHiding = false;
                this.mIsKeyguardExitAnimationCanceled = true;
                this.mHandler.removeMessages(12);
                this.mHandler.removeMessages(2);
                this.mKeyguardInteractor.showKeyguard();
                ((ShadeController) this.mShadeController.get()).instantCollapseShade();
                ((KeyguardStateControllerImpl) this.mKeyguardStateController).notifyKeyguardGoingAway(false);
                ((StatusBarKeyguardViewManager) this.mKeyguardViewControllerLazy.get()).show$5();
                resetKeyguardDonePendingLocked();
                this.mHideAnimationRun = false;
                adjustStatusBarLocked(false, false);
                userActivity();
                this.mUpdateMonitor.setKeyguardGoingAway(false);
                NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) ((StatusBarKeyguardViewManager) this.mKeyguardViewControllerLazy.get()).mNotificationShadeWindowController;
                NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
                notificationShadeWindowState.keyguardGoingAway = false;
                notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
                this.mShowKeyguardWakeLock.release();
                KeyguardDisplayManager keyguardDisplayManager = this.mKeyguardDisplayManager;
                if (!keyguardDisplayManager.mShowing) {
                    MediaRouter mediaRouter = keyguardDisplayManager.mMediaRouter;
                    if (mediaRouter != null) {
                        mediaRouter.addCallback(4, keyguardDisplayManager.mMediaRouterCallback, 8);
                    } else {
                        Log.w("KeyguardDisplayManager", "MediaRouter not yet initialized");
                    }
                    keyguardDisplayManager.updateDisplays(true);
                }
                keyguardDisplayManager.mShowing = true;
                scheduleNonStrongBiometricIdleTimeout();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void handleStartKeyguardExitAnimationInner(long j, long j2, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        String str;
        Log.d("KeyguardViewMediator", "handleStartKeyguardExitAnimation startTime=" + j + " fadeoutDuration=" + j2);
        int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
        if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mCanDismissLockScreen) {
            this.mLastHideRequest = this.mLastShowRequest;
        }
        if (this.mGoingAwayRequestedForUserId != selectedUserId) {
            str = "Not executing handleStartKeyguardExitAnimationInner() due to userId mismatch. Requested: " + this.mGoingAwayRequestedForUserId + ", current: " + selectedUserId;
        } else {
            str = this.mLastHideRequest != this.mLastShowRequest ? "Show requested after hide, cancel animation" : null;
        }
        final int i = 0;
        final int i2 = 1;
        if (str != null) {
            Log.e("KeyguardViewMediator", str);
            if (iRemoteAnimationFinishedCallback != null) {
                try {
                    iRemoteAnimationFinishedCallback.onAnimationFinished();
                } catch (RemoteException e) {
                    Slog.w("KeyguardViewMediator", "Failed to call onAnimationFinished", e);
                }
            }
            this.mHiding = false;
            if (!this.mLockPatternUtils.isSecure(selectedUserId)) {
                resetStateLocked(true);
                dismiss(null, null);
                return;
            } else {
                doKeyguardLocked(null, true);
                this.mKeyguardInteractor.showKeyguard();
                ((ShadeController) this.mShadeController.get()).instantCollapseShade();
                setShowingLocked(true, "handleStartKeyguardExitAnimation - error", true);
                return;
            }
        }
        synchronized (this) {
            this.mIsKeyguardExitAnimationCanceled = false;
            if (!this.mHiding && !this.mSurfaceBehindRemoteAnimationRequested && !((KeyguardStateControllerImpl) this.mKeyguardStateController).mFlingingToDismissKeyguardDuringSwipeGesture) {
                if (iRemoteAnimationFinishedCallback != null) {
                    try {
                        iRemoteAnimationFinishedCallback.onAnimationFinished();
                    } catch (RemoteException e2) {
                        Slog.w("KeyguardViewMediator", "Failed to call onAnimationFinished", e2);
                    }
                }
                setShowingLocked(this.mShowing, "handleStartKeyguardExitAnimation - canceled", true);
                return;
            }
            this.mHiding = false;
            ActivityTransitionAnimator.Runner runner = this.mKeyguardExitAnimationRunner;
            this.mKeyguardExitAnimationRunner = null;
            LatencyTracker.getInstance(this.mContext).onActionEnd(11);
            if (runner != null && iRemoteAnimationFinishedCallback != null) {
                AnonymousClass16 anonymousClass16 = new AnonymousClass16();
                anonymousClass16.this$0 = this;
                anonymousClass16.val$finishedCallback = iRemoteAnimationFinishedCallback;
                VarHandle.storeStoreFence();
                try {
                    this.mInteractionJankMonitor.begin(createInteractionJankMonitorConf(29, "RunRemoteAnimation"));
                    runner.onAnimationStart(7, remoteAnimationTargetArr, remoteAnimationTargetArr2, remoteAnimationTargetArr3, anonymousClass16);
                } catch (RemoteException e3) {
                    Slog.w("KeyguardViewMediator", "Failed to call onAnimationStart", e3);
                }
            } else if (this.mStatusBarStateController.mLeaveOpenOnKeyguardHide || remoteAnimationTargetArr == null || remoteAnimationTargetArr.length <= 0) {
                this.mInteractionJankMonitor.begin(createInteractionJankMonitorConf(29, "RemoteAnimationDisabled"));
                ((StatusBarKeyguardViewManager) this.mKeyguardViewControllerLazy.get()).hide(j, j2);
                Executor mainExecutor = this.mContext.getMainExecutor();
                KeyguardViewMediator$$ExternalSyntheticLambda26 keyguardViewMediator$$ExternalSyntheticLambda26 = new KeyguardViewMediator$$ExternalSyntheticLambda26();
                keyguardViewMediator$$ExternalSyntheticLambda26.f$0 = this;
                keyguardViewMediator$$ExternalSyntheticLambda26.f$1 = iRemoteAnimationFinishedCallback;
                keyguardViewMediator$$ExternalSyntheticLambda26.f$2 = remoteAnimationTargetArr;
                VarHandle.storeStoreFence();
                mainExecutor.execute(keyguardViewMediator$$ExternalSyntheticLambda26);
                onKeyguardExitFinished("remote animation disabled");
            } else {
                this.mSurfaceBehindRemoteAnimationFinishedCallback = iRemoteAnimationFinishedCallback;
                this.mSurfaceBehindRemoteAnimationRunning = true;
                this.mInteractionJankMonitor.begin(createInteractionJankMonitorConf(29, "DismissPanel"));
                final int i3 = 2;
                ((KeyguardUnlockAnimationController) this.mKeyguardUnlockAnimationControllerLazy.get()).notifyStartSurfaceBehindRemoteAnimation((RemoteAnimationTarget[]) Arrays.stream(remoteAnimationTargetArr).filter(new Predicate() { // from class: com.android.systemui.keyguard.KeyguardViewMediator$$ExternalSyntheticLambda20
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        RemoteAnimationTarget remoteAnimationTarget = (RemoteAnimationTarget) obj;
                        switch (i) {
                            case 0:
                                return remoteAnimationTarget.mode == 0;
                            case 1:
                                return remoteAnimationTarget.mode == 0;
                            default:
                                return remoteAnimationTarget.mode == 1;
                        }
                    }
                }).toArray(new IntFunction() { // from class: com.android.systemui.keyguard.KeyguardViewMediator$$ExternalSyntheticLambda21
                    @Override // java.util.function.IntFunction
                    public final Object apply(int i4) {
                        switch (i) {
                            case 0:
                                return new RemoteAnimationTarget[i4];
                            case 1:
                                return new RemoteAnimationTarget[i4];
                            default:
                                return new RemoteAnimationTarget[i4];
                        }
                    }
                }), (RemoteAnimationTarget[]) Arrays.stream(remoteAnimationTargetArr2).filter(new Predicate() { // from class: com.android.systemui.keyguard.KeyguardViewMediator$$ExternalSyntheticLambda20
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        RemoteAnimationTarget remoteAnimationTarget = (RemoteAnimationTarget) obj;
                        switch (i2) {
                            case 0:
                                return remoteAnimationTarget.mode == 0;
                            case 1:
                                return remoteAnimationTarget.mode == 0;
                            default:
                                return remoteAnimationTarget.mode == 1;
                        }
                    }
                }).toArray(new IntFunction() { // from class: com.android.systemui.keyguard.KeyguardViewMediator$$ExternalSyntheticLambda21
                    @Override // java.util.function.IntFunction
                    public final Object apply(int i4) {
                        switch (i2) {
                            case 0:
                                return new RemoteAnimationTarget[i4];
                            case 1:
                                return new RemoteAnimationTarget[i4];
                            default:
                                return new RemoteAnimationTarget[i4];
                        }
                    }
                }), (RemoteAnimationTarget[]) Arrays.stream(remoteAnimationTargetArr2).filter(new Predicate() { // from class: com.android.systemui.keyguard.KeyguardViewMediator$$ExternalSyntheticLambda20
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        RemoteAnimationTarget remoteAnimationTarget = (RemoteAnimationTarget) obj;
                        switch (i3) {
                            case 0:
                                return remoteAnimationTarget.mode == 0;
                            case 1:
                                return remoteAnimationTarget.mode == 0;
                            default:
                                return remoteAnimationTarget.mode == 1;
                        }
                    }
                }).toArray(new IntFunction() { // from class: com.android.systemui.keyguard.KeyguardViewMediator$$ExternalSyntheticLambda21
                    @Override // java.util.function.IntFunction
                    public final Object apply(int i4) {
                        switch (i3) {
                            case 0:
                                return new RemoteAnimationTarget[i4];
                            case 1:
                                return new RemoteAnimationTarget[i4];
                            default:
                                return new RemoteAnimationTarget[i4];
                        }
                    }
                }), j, this.mSurfaceBehindRemoteAnimationRequested);
            }
            return;
        }
    }

    public void handleUserSwitchComplete(int i) {
        Log.d("KeyguardViewMediator", String.format("onUserSwitchComplete %d", Integer.valueOf(i)));
        int i2 = 0;
        if (this.mLockPatternUtils.isSecure(i)) {
            KeyguardViewMediator$$ExternalSyntheticLambda0 keyguardViewMediator$$ExternalSyntheticLambda0 = new KeyguardViewMediator$$ExternalSyntheticLambda0(i2);
            keyguardViewMediator$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mHandler.postDelayed(keyguardViewMediator$$ExternalSyntheticLambda0, this.mDismissToken, 500L);
        }
        Log.d("KeyguardViewMediator", String.format("onUserSwitchComplete, adjustStatusBarLocked  %d", Integer.valueOf(i)));
        adjustStatusBarLocked(false, false);
    }

    public void handleUserSwitching(int i, Runnable runnable) {
        Log.d("KeyguardViewMediator", String.format("onUserSwitching %d", Integer.valueOf(i)));
        synchronized (this) {
            try {
                if (!this.mLockPatternUtils.isSecure(i)) {
                    dismiss(null, null);
                }
                runnable.run();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void hideLocked() {
        Trace.beginSection("KeyguardViewMediator#hideLocked");
        if (DEBUG) {
            Log.d("KeyguardViewMediator", "hideLocked");
        }
        AnonymousClass14 anonymousClass14 = this.mHandler;
        anonymousClass14.sendMessage(anonymousClass14.obtainMessage(2));
        Trace.endSection();
    }

    public final boolean isAnimatingBetweenKeyguardAndSurfaceBehindOrWillBe() {
        return this.mSurfaceBehindRemoteAnimationRunning || ((KeyguardStateControllerImpl) this.mKeyguardStateController).mFlingingToDismissKeyguard;
    }

    public final boolean isSecure() {
        return this.mLockPatternUtils.isSecure(this.mSelectedUserInteractor.getSelectedUserId()) || this.mUpdateMonitor.isSimPinSecure();
    }

    public final void maybeHandlePendingLock() {
        if (this.mPendingLock) {
            if (this.mScreenOffAnimationController.shouldDelayKeyguardShow()) {
                Log.d("KeyguardViewMediator", "#maybeHandlePendingLock: not handling because the screen off animation's shouldDelayKeyguardShow() returned true. This should be handled soon by #onStartedWakingUp, or by the end actions of the screen off animation.");
                return;
            }
            if (((KeyguardStateControllerImpl) this.mKeyguardStateController).mKeyguardGoingAway) {
                Log.d("KeyguardViewMediator", "#maybeHandlePendingLock: not handling because the keyguard is going away. This should be handled shortly by StatusBar#finishKeyguardFadingAway.");
                return;
            }
            if (DEBUG) {
                Log.d("KeyguardViewMediator", "#maybeHandlePendingLock: handling pending lock; locking keyguard.");
            }
            doKeyguardLocked(null, true);
            setPendingLock(false);
        }
    }

    public final void maybeSendUserPresentBroadcast() {
        boolean z = this.mSystemReady;
        SelectedUserInteractor selectedUserInteractor = this.mSelectedUserInteractor;
        if (z && this.mLockPatternUtils.isLockScreenDisabled(selectedUserInteractor.getSelectedUserId())) {
            sendUserPresentBroadcast();
        } else if (this.mSystemReady && shouldWaitForProvisioning()) {
            this.mLockPatternUtils.userPresent(selectedUserInteractor.getSelectedUserId());
        }
    }

    public final void notifyLockNowCallback() {
        ArrayList arrayList;
        synchronized (this.mLockNowCallbacks) {
            arrayList = new ArrayList(this.mLockNowCallbacks);
            this.mLockNowCallbacks.clear();
        }
        for (int i = 0; i < arrayList.size(); i++) {
            LockNowCallback lockNowCallback = (LockNowCallback) arrayList.get(i);
            if (lockNowCallback.mUserId != this.mSelectedUserInteractor.getSelectedUserId()) {
                Log.i("KeyguardViewMediator", "Not notifying lockNowCallback due to user mismatch");
            } else {
                Log.i("KeyguardViewMediator", "Notifying lockNowCallback");
                try {
                    lockNowCallback.mRemoteCallback.sendResult((Bundle) null);
                } catch (RemoteException e) {
                    Log.e("KeyguardViewMediator", "Could not issue LockNowCallback sendResult", e);
                }
            }
        }
    }

    public final void notifyTrustedChangedLocked(boolean z) {
        for (int size = this.mKeyguardStateCallbacks.size() - 1; size >= 0; size--) {
            try {
                ((IKeyguardStateCallback) this.mKeyguardStateCallbacks.get(size)).onTrustedChanged(z);
            } catch (RemoteException e) {
                Slog.w("KeyguardViewMediator", "Failed to call notifyTrustedChangedLocked", e);
                if (e instanceof DeadObjectException) {
                    this.mKeyguardStateCallbacks.remove(size);
                }
            }
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void onBootCompleted() {
        synchronized (this) {
            try {
                if (this.mContext.getResources().getBoolean(android.R.bool.config_ignoreUdfpsVote)) {
                    ((GuestUserInteractor) this.mUserSwitcherController.guestUserInteractor$delegate.getValue()).onDeviceBootCompleted();
                }
                this.mBootCompleted = true;
                adjustStatusBarLocked(false, true);
                if (this.mBootSendUserPresent) {
                    sendUserPresentBroadcast();
                }
                AnonymousClass14 anonymousClass14 = this.mHandler;
                KeyguardViewMediator$$ExternalSyntheticLambda0 keyguardViewMediator$$ExternalSyntheticLambda0 = new KeyguardViewMediator$$ExternalSyntheticLambda0(2);
                keyguardViewMediator$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                anonymousClass14.post(keyguardViewMediator$$ExternalSyntheticLambda0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
    public final void onDozeAmountChanged(float f, float f2) {
        if (this.mAnimatingScreenOff && this.mDozing && f == 1.0f) {
            this.mAnimatingScreenOff = false;
            setShowingLocked(this.mShowing, "onDozeAmountChanged", true);
        }
    }

    public final void onKeyguardExitFinished(String str) {
        if (DEBUG) {
            Log.d("KeyguardViewMediator", "onKeyguardExitFinished()");
        }
        if (TelephonyManager.EXTRA_STATE_IDLE.equals(this.mPhoneState) && this.mShowing && this.mDeviceInteractive) {
            playSound(this.mUnlockSoundId);
        }
        setShowingLocked(false, "onKeyguardExitFinished: ".concat(str), false);
        this.mWakeAndUnlocking = false;
        StringBuilder sb = new StringBuilder("notifyDismissSucceeded(");
        DismissCallbackRegistry dismissCallbackRegistry = this.mDismissCallbackRegistry;
        sb.append(dismissCallbackRegistry.mDismissCallbacks.size());
        sb.append(")");
        Log.d("DismissCallbackRegistry", sb.toString());
        for (int size = dismissCallbackRegistry.mDismissCallbacks.size() - 1; size >= 0; size--) {
            DismissCallbackWrapper dismissCallbackWrapper = (DismissCallbackWrapper) dismissCallbackRegistry.mDismissCallbacks.get(size);
            Executor executor = dismissCallbackRegistry.mUiBgExecutor;
            Objects.requireNonNull(dismissCallbackWrapper);
            DismissCallbackRegistry$$ExternalSyntheticLambda0 dismissCallbackRegistry$$ExternalSyntheticLambda0 = new DismissCallbackRegistry$$ExternalSyntheticLambda0(1);
            dismissCallbackRegistry$$ExternalSyntheticLambda0.f$0 = dismissCallbackWrapper;
            VarHandle.storeStoreFence();
            executor.execute(dismissCallbackRegistry$$ExternalSyntheticLambda0);
        }
        dismissCallbackRegistry.mDismissCallbacks.clear();
        resetKeyguardDonePendingLocked();
        this.mHideAnimationRun = false;
        adjustStatusBarLocked(false, false);
        sendUserPresentBroadcast();
        this.mKeyguardInteractor.dismissKeyguard();
    }

    public final void playSound(int i) {
        if (i == 0) {
            return;
        }
        if (this.mSystemSettings.getIntForUser(1, "lockscreen_sounds_enabled", this.mSelectedUserInteractor.getSelectedUserId()) == 1) {
            this.mLockSounds.stop(this.mLockSoundStreamId);
            if (this.mAudioManager == null) {
                AudioManager audioManager = (AudioManager) this.mContext.getSystemService("audio");
                this.mAudioManager = audioManager;
                if (audioManager == null) {
                    return;
                } else {
                    this.mUiSoundsStreamType = audioManager.getUiSoundsStreamType();
                }
            }
            Executor executor = this.mUiBgExecutor;
            KeyguardViewMediator$$ExternalSyntheticLambda9 keyguardViewMediator$$ExternalSyntheticLambda9 = new KeyguardViewMediator$$ExternalSyntheticLambda9(0);
            keyguardViewMediator$$ExternalSyntheticLambda9.f$0 = this;
            keyguardViewMediator$$ExternalSyntheticLambda9.f$1 = i;
            VarHandle.storeStoreFence();
            executor.execute(keyguardViewMediator$$ExternalSyntheticLambda9);
        }
    }

    public void postAfterTraversal(Runnable runnable) {
        DejankUtils.postAfterTraversal(runnable);
    }

    public final void resetKeyguardDonePendingLocked() {
        this.mKeyguardDonePendingForUser = -10000;
        this.mHandler.removeMessages(13);
    }

    public final void resetStateLocked(boolean z) {
        if (DEBUG) {
            Log.d("KeyguardViewMediator", "resetStateLocked");
        }
        AnonymousClass14 anonymousClass14 = this.mHandler;
        anonymousClass14.sendMessage(anonymousClass14.obtainMessage(3, z ? 1 : 0, 0));
    }

    public final void scheduleNonStrongBiometricIdleTimeout() {
        int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mUpdateMonitor;
        SystemUIDeviceEntryFaceAuthInteractor systemUIDeviceEntryFaceAuthInteractor = keyguardUpdateMonitor.mFaceAuthInteractor;
        if ((systemUIDeviceEntryFaceAuthInteractor == null || systemUIDeviceEntryFaceAuthInteractor.isFaceAuthStrong() || !keyguardUpdateMonitor.isUnlockWithFacePossible()) && !(keyguardUpdateMonitor.isFingerprintClass3() && keyguardUpdateMonitor.isUnlockWithFingerprintPossible(selectedUserId))) {
            return;
        }
        if (DEBUG) {
            ExifInterface$$ExternalSyntheticOutline0.m(selectedUserId, "scheduleNonStrongBiometricIdleTimeout: schedule an alarm for currentUser=", "KeyguardViewMediator");
        }
        this.mLockPatternUtils.scheduleNonStrongBiometricIdleTimeout(selectedUserId);
    }

    public final void sendUserPresentBroadcast() {
        synchronized (this) {
            try {
                if (this.mBootCompleted) {
                    int selectedUserId = this.mSelectedUserInteractor.getSelectedUserId();
                    UserHandle userHandle = new UserHandle(selectedUserId);
                    UserManager userManager = (UserManager) this.mContext.getSystemService("user");
                    Executor executor = this.mUiBgExecutor;
                    KeyguardViewMediator$$ExternalSyntheticLambda2 keyguardViewMediator$$ExternalSyntheticLambda2 = new KeyguardViewMediator$$ExternalSyntheticLambda2();
                    keyguardViewMediator$$ExternalSyntheticLambda2.f$0 = this;
                    keyguardViewMediator$$ExternalSyntheticLambda2.f$1 = userManager;
                    keyguardViewMediator$$ExternalSyntheticLambda2.f$2 = userHandle;
                    keyguardViewMediator$$ExternalSyntheticLambda2.f$3 = selectedUserId;
                    VarHandle.storeStoreFence();
                    executor.execute(keyguardViewMediator$$ExternalSyntheticLambda2);
                } else {
                    this.mBootSendUserPresent = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void setOccluded(boolean z, boolean z2) {
        Log.d("KeyguardViewMediator", "setOccluded(" + z + ")");
        Trace.beginSection("KeyguardViewMediator#setOccluded");
        if (DEBUG) {
            MobileStatusTracker$MobileTelephonyCallback$$ExternalSyntheticOutline0.m("setOccluded ", "KeyguardViewMediator", z);
        }
        AnonymousClass14 anonymousClass14 = this.mHandler;
        anonymousClass14.removeMessages(9);
        anonymousClass14.sendMessage(anonymousClass14.obtainMessage(9, z ? 1 : 0, z2 ? 1 : 0));
        Trace.endSection();
    }

    public final void setPendingLock(boolean z) {
        this.mPendingLock = z;
        TrackTracer.instantForGroup(z ? 1 : 0, "keyguard", "pendingLock");
    }

    public final void setShowingLocked(boolean z, String str, boolean z2) {
        int i = 1;
        boolean z3 = this.mDozing && !this.mWakeAndUnlocking;
        boolean z4 = this.mShowing;
        boolean z5 = z != z4 || z2;
        boolean z6 = (z == z4 && z3 == this.mAodShowing && !z2) ? false : true;
        this.mShowing = z;
        this.mAodShowing = z3;
        if (z6) {
            Executor executor = this.mUiBgExecutor;
            KeyguardViewMediator$$ExternalSyntheticLambda8 keyguardViewMediator$$ExternalSyntheticLambda8 = new KeyguardViewMediator$$ExternalSyntheticLambda8();
            keyguardViewMediator$$ExternalSyntheticLambda8.f$0 = this;
            keyguardViewMediator$$ExternalSyntheticLambda8.f$1 = z;
            keyguardViewMediator$$ExternalSyntheticLambda8.f$2 = z3;
            keyguardViewMediator$$ExternalSyntheticLambda8.f$3 = str;
            VarHandle.storeStoreFence();
            executor.execute(keyguardViewMediator$$ExternalSyntheticLambda8);
        }
        if (z5) {
            KeyguardViewMediator$$ExternalSyntheticLambda1 keyguardViewMediator$$ExternalSyntheticLambda1 = new KeyguardViewMediator$$ExternalSyntheticLambda1(i);
            keyguardViewMediator$$ExternalSyntheticLambda1.f$0 = this;
            keyguardViewMediator$$ExternalSyntheticLambda1.f$1 = z;
            VarHandle.storeStoreFence();
            DejankUtils.whitelistIpcs(keyguardViewMediator$$ExternalSyntheticLambda1);
            updateInputRestrictedLocked();
            Executor executor2 = this.mUiBgExecutor;
            TrustManager trustManager = this.mTrustManager;
            Objects.requireNonNull(trustManager);
            KeyguardViewMediator$$ExternalSyntheticLambda7 keyguardViewMediator$$ExternalSyntheticLambda7 = new KeyguardViewMediator$$ExternalSyntheticLambda7(0);
            keyguardViewMediator$$ExternalSyntheticLambda7.f$0 = trustManager;
            VarHandle.storeStoreFence();
            executor2.execute(keyguardViewMediator$$ExternalSyntheticLambda7);
        }
    }

    public final void setUnlockAndWakeFromDream(int i, boolean z) {
        String str;
        if (this.mOrderUnlockAndWake && z != this.mUnlockingAndWakingFromDream) {
            if (i == 0) {
                str = "hiding keyguard";
            } else if (i == 1) {
                str = "showing keyguard";
            } else if (i == 2) {
                str = "fulfilling existing request";
            } else {
                if (i != 3) {
                    throw new IllegalStateException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Unexpected value: "));
                }
                str = "waking to unlock";
            }
            boolean z2 = (z || i == 2) ? false : true;
            this.mUnlockingAndWakingFromDream = z;
            Log.d("KeyguardViewMediator", "Updating waking and unlocking request to " + z + ". description:[" + (z2 ? "Interrupting request to wake and unlock" : z ? "Initiating request to wake and unlock" : "Fulfilling request to wake and unlock") + "]. reason:[" + str + "]");
        }
    }

    public final void setupLocked() {
        boolean zIsEnabled;
        UserTracker userTracker = this.mUserTracker;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.ACTION_SHUTDOWN");
        this.mBroadcastDispatcher.registerReceiver(this.mBroadcastReceiver, intentFilter);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_KEYGUARD");
        intentFilter2.addAction("com.android.internal.policy.impl.PhoneWindowManager.DELAYED_LOCK");
        intentFilter2.setPriority(1000);
        this.mContext.registerReceiver(this.mDelayedLockBroadcastReceiver, intentFilter2, "com.android.systemui.permission.SELF", null, 2);
        this.mAlarmManager = (AlarmManager) this.mContext.getSystemService("alarm");
        int i = 0;
        int i2 = 1;
        try {
            zIsEnabled = this.mContext.getPackageManager().getServiceInfo(new ComponentName(this.mContext, (Class<?>) KeyguardService.class), 0).isEnabled();
        } catch (PackageManager.NameNotFoundException unused) {
            zIsEnabled = true;
        }
        if (zIsEnabled) {
            setShowingLocked((shouldWaitForProvisioning() || this.mLockPatternUtils.isLockScreenDisabled(this.mSelectedUserInteractor.getSelectedUserId())) ? false : true, "setupLocked - keyguard service enabled", true);
        } else {
            setShowingLocked(false, "setupLocked - keyguard service disabled", true);
        }
        AnonymousClass9 anonymousClass9 = new AnonymousClass9(this.mExitAnimationRunner);
        int i3 = KeyguardService.$r8$clinit;
        KeyguardService.AnonymousClass1 anonymousClass1 = new KeyguardService.AnonymousClass1(anonymousClass9, this);
        KeyguardService.AnonymousClass1 anonymousClass12 = new KeyguardService.AnonymousClass1(new AnonymousClass9(this.mAppearAnimationRunner), this);
        ActivityTransitionAnimator.Companion companion = ActivityTransitionAnimator.Companion;
        this.mKeyguardTransitions.register(anonymousClass1, anonymousClass12, new KeyguardService.AnonymousClass1(new AnonymousClass9(this.mOccludeAnimationRunner), this), new KeyguardService.AnonymousClass1(new AnonymousClass9(this.mOccludeByDreamAnimationRunner), this), new KeyguardService.AnonymousClass1(new AnonymousClass9(this.mUnoccludeAnimationRunner), this));
        ContentResolver contentResolver = this.mContext.getContentResolver();
        this.mDeviceInteractive = this.mPM.isInteractive();
        this.mLockSounds = new SoundPool.Builder().setMaxStreams(1).setAudioAttributes(new AudioAttributes.Builder().setUsage(13).setContentType(4).build()).build();
        String string = Settings.Global.getString(contentResolver, "lock_sound");
        if (string != null) {
            this.mLockSoundId = this.mLockSounds.load(string, 1);
        }
        if (string == null || this.mLockSoundId == 0) {
            MotionLayout$$ExternalSyntheticOutline0.m("failed to load lock sound from ", string, "KeyguardViewMediator");
        }
        String string2 = Settings.Global.getString(contentResolver, "unlock_sound");
        if (string2 != null) {
            this.mUnlockSoundId = this.mLockSounds.load(string2, 1);
        }
        if (string2 == null || this.mUnlockSoundId == 0) {
            MotionLayout$$ExternalSyntheticOutline0.m("failed to load unlock sound from ", string2, "KeyguardViewMediator");
        }
        String string3 = Settings.Global.getString(contentResolver, "trusted_sound");
        if (string3 != null) {
            this.mTrustedSoundId = this.mLockSounds.load(string3, 1);
        }
        if (string3 == null || this.mTrustedSoundId == 0) {
            MotionLayout$$ExternalSyntheticOutline0.m("failed to load trusted sound from ", string3, "KeyguardViewMediator");
        }
        this.mLockSoundVolume = (float) Math.pow(10.0d, this.mContext.getResources().getInteger(android.R.integer.config_maxShortcutTargetsPerApp) / 20.0f);
        this.mHideAnimation = AnimationUtils.loadAnimation(this.mContext, android.R.anim.lock_screen_behind_enter);
        new WorkLockActivityController(this.mContext, userTracker, TaskStackChangeListeners.INSTANCE, ActivityTaskManager.getService());
        UserTrackerImpl userTrackerImpl = (UserTrackerImpl) userTracker;
        userTrackerImpl.addCallback(this.mUserChangedCallback, this.mContext.getMainExecutor());
        if (userTrackerImpl.isUserSwitching) {
            handleBeforeUserSwitching(userTrackerImpl.getUserId(), new KeyguardViewMediator$$ExternalSyntheticLambda13());
            handleUserSwitching(userTrackerImpl.getUserId(), new KeyguardViewMediator$$ExternalSyntheticLambda13());
        }
        Flow flow = this.mWallpaperRepository.wallpaperSupportsAmbientMode;
        KeyguardViewMediator$$ExternalSyntheticLambda14 keyguardViewMediator$$ExternalSyntheticLambda14 = new KeyguardViewMediator$$ExternalSyntheticLambda14(i);
        keyguardViewMediator$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        JavaAdapter javaAdapter = this.mJavaAdapter;
        javaAdapter.alwaysCollectFlow(flow, keyguardViewMediator$$ExternalSyntheticLambda14);
        ReadonlyStateFlow readonlyStateFlow = this.mKeyguardInteractor.dozeTimeTick;
        KeyguardViewMediator$$ExternalSyntheticLambda14 keyguardViewMediator$$ExternalSyntheticLambda142 = new KeyguardViewMediator$$ExternalSyntheticLambda14(i2);
        keyguardViewMediator$$ExternalSyntheticLambda142.f$0 = this;
        VarHandle.storeStoreFence();
        javaAdapter.alwaysCollectFlow(readonlyStateFlow, keyguardViewMediator$$ExternalSyntheticLambda142);
    }

    public final boolean shouldWaitForProvisioning() {
        return (this.mUpdateMonitor.mDeviceProvisioned || isSecure()) ? false : true;
    }

    public final void showKeyguard(Bundle bundle) {
        Trace.beginSection("KeyguardViewMediator#showKeyguard acquiring mShowKeyguardWakeLock");
        if (DEBUG) {
            Log.d("KeyguardViewMediator", "showKeyguard");
        }
        this.mShowKeyguardWakeLock.acquire();
        this.mLastShowRequest++;
        AnonymousClass14 anonymousClass14 = this.mHandler;
        anonymousClass14.sendMessageAtFrontOfQueue(anonymousClass14.obtainMessage(1, bundle));
        Trace.endSection();
    }

    public final void showSurfaceBehindKeyguard() {
        int i = 1;
        this.mSurfaceBehindRemoteAnimationRequested = true;
        int i2 = ((KeyguardUnlockAnimationController) this.mKeyguardUnlockAnimationControllerLazy.get()).isSupportedLauncherUnderneath() ? 22 : 6;
        this.mLastHideRequest = this.mLastShowRequest;
        this.mIsKeyguardExitAnimationCanceled = false;
        ((KeyguardStateControllerImpl) this.mKeyguardStateController).notifyKeyguardGoingAway(true);
        this.mGoingAwayRequestedForUserId = this.mSelectedUserInteractor.getSelectedUserId();
        Executor executor = this.mUiBgExecutor;
        KeyguardViewMediator$$ExternalSyntheticLambda9 keyguardViewMediator$$ExternalSyntheticLambda9 = new KeyguardViewMediator$$ExternalSyntheticLambda9(i);
        keyguardViewMediator$$ExternalSyntheticLambda9.f$0 = this;
        keyguardViewMediator$$ExternalSyntheticLambda9.f$1 = i2;
        VarHandle.storeStoreFence();
        executor.execute(keyguardViewMediator$$ExternalSyntheticLambda9);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        synchronized (this) {
            setupLocked();
        }
    }

    public final void startKeyguardExitAnimation(long j, long j2, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
        Trace.beginSection("KeyguardViewMediator#startKeyguardExitAnimation");
        this.mInteractionJankMonitor.cancel(23);
        StartKeyguardExitAnimParams startKeyguardExitAnimParams = new StartKeyguardExitAnimParams();
        startKeyguardExitAnimParams.startTime = j;
        startKeyguardExitAnimParams.fadeoutDuration = j2;
        startKeyguardExitAnimParams.mApps = remoteAnimationTargetArr;
        startKeyguardExitAnimParams.mWallpapers = remoteAnimationTargetArr2;
        startKeyguardExitAnimParams.mNonApps = remoteAnimationTargetArr3;
        startKeyguardExitAnimParams.mFinishedCallback = iRemoteAnimationFinishedCallback;
        AnonymousClass14 anonymousClass14 = this.mHandler;
        anonymousClass14.sendMessage(anonymousClass14.obtainMessage(12, startKeyguardExitAnimParams));
        Trace.endSection();
    }

    public final void updateInputRestrictedLocked() {
        boolean z = this.mShowing || this.mNeedToReshowWhenReenabled;
        if (this.mInputRestricted != z) {
            this.mInputRestricted = z;
            for (int size = this.mKeyguardStateCallbacks.size() - 1; size >= 0; size--) {
                IKeyguardStateCallback iKeyguardStateCallback = (IKeyguardStateCallback) this.mKeyguardStateCallbacks.get(size);
                try {
                    iKeyguardStateCallback.onInputRestrictedStateChanged(z);
                } catch (RemoteException e) {
                    Slog.w("KeyguardViewMediator", "Failed to call onDeviceProvisioned", e);
                    if (e instanceof DeadObjectException) {
                        this.mKeyguardStateCallbacks.remove(iKeyguardStateCallback);
                    }
                }
            }
        }
    }

    public final void userActivity() {
        Executor executor = this.mUiBgExecutor;
        KeyguardViewMediator$$ExternalSyntheticLambda0 keyguardViewMediator$$ExternalSyntheticLambda0 = new KeyguardViewMediator$$ExternalSyntheticLambda0(1);
        keyguardViewMediator$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        executor.execute(keyguardViewMediator$$ExternalSyntheticLambda0);
    }

    /* JADX INFO: renamed from: com.android.systemui.keyguard.KeyguardViewMediator$8, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass8 extends IRemoteAnimationRunner.Stub {
        public final void onAnimationStart(int i, RemoteAnimationTarget[] remoteAnimationTargetArr, RemoteAnimationTarget[] remoteAnimationTargetArr2, RemoteAnimationTarget[] remoteAnimationTargetArr3, IRemoteAnimationFinishedCallback iRemoteAnimationFinishedCallback) {
            try {
                iRemoteAnimationFinishedCallback.onAnimationFinished();
            } catch (RemoteException e) {
                Log.e("KeyguardViewMediator", "Failed to finish transition", e);
            }
        }

        public final void onAnimationCancelled() {
        }
    }
}
