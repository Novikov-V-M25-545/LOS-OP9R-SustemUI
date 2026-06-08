package com.android.systemui.biometrics;

import android.app.ActivityManager;
import android.app.ActivityTaskManager;
import android.app.KeyguardManager;
import android.app.TaskStackListener;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.SensorPrivacyManager;
import android.hardware.biometrics.BiometricStateListener;
import android.hardware.biometrics.IBiometricContextListener;
import android.hardware.biometrics.IBiometricSysuiReceiver;
import android.hardware.biometrics.PromptInfo;
import android.hardware.display.DisplayManager;
import android.hardware.face.FaceManager;
import android.hardware.face.FaceSensorPropertiesInternal;
import android.hardware.face.IFaceAuthenticatorsRegisteredCallback;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.FingerprintSensorPropertiesInternal;
import android.hardware.fingerprint.IFingerprintAuthenticatorsRegisteredCallback;
import android.hardware.fingerprint.IUdfpsRefreshRateRequestCallback;
import android.os.Handler;
import android.os.RemoteException;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.DisplayUtils;
import android.util.Log;
import android.util.RotationUtils;
import android.util.SparseBooleanArray;
import android.view.Display;
import android.view.DisplayInfo;
import android.view.WindowManager;
import android.widget.Toast;
import android.window.DesktopExperienceFlags;
import androidx.constraintlayout.motion.widget.MotionLayout$$ExternalSyntheticOutline0;
import com.android.internal.jank.InteractionJankMonitor;
import com.android.internal.os.SomeArgs;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.accessibility.MagnificationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.assist.ui.InvocationLightsView$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.AuthContainerView;
import com.android.systemui.biometrics.BiometricDisplayListener;
import com.android.systemui.biometrics.UdfpsController;
import com.android.systemui.biometrics.domain.interactor.LogContextInteractorImpl;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.view.UdfpsTouchOverlay;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.display.data.repository.FocusedDisplayRepository;
import com.android.systemui.display.data.repository.FocusedDisplayRepositoryImpl;
import com.android.systemui.doze.DozeReceiver;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.data.repository.BiometricType;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.VibratorHelper;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutionImpl;
import com.android.systemui.utils.windowmanager.WindowManagerProvider;
import com.android.systemui.utils.windowmanager.WindowManagerProviderImpl;
import com.android.systemui.utils.windowmanager.WindowManagerUtils;
import com.android.wm.shell.R;
import com.google.android.msdl.domain.MSDLPlayer;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.Executor;
import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthController implements CoreStartable, ConfigurationController.ConfigurationListener, CommandQueue.Callbacks, DozeReceiver {
    public final ActivityTaskManager mActivityTaskManager;
    public boolean mAllFingerprintAuthenticatorsRegistered;
    public final CoroutineScope mApplicationCoroutineScope;
    public final DelayableExecutor mBackgroundExecutor;
    final BroadcastReceiver mBroadcastReceiver;
    public final CommandQueue mCommandQueue;
    public final Context mContext;
    public final Provider mCredentialViewModelProvider;
    AuthContainerView mCurrentDialog;
    public SomeArgs mCurrentDialogArgs;
    public final Display mDisplay;
    public final DisplayManager mDisplayManager;
    public final ExecutionImpl mExecution;
    public final SparseBooleanArray mFaceEnrolledForUser;
    public final FaceManager mFaceManager;
    public final List mFaceProps;
    public final FingerprintManager mFingerprintManager;
    public Point mFingerprintSensorLocation;
    public final FocusedDisplayRepository mFocusedDisplayRepository;
    public List mFpProps;
    public final Handler mHandler;
    public final InteractionJankMonitor mInteractionJankMonitor;
    public final LockPatternUtils mLockPatternUtils;
    public final Lazy mLogContextInteractor;
    public final MSDLPlayer mMSDLPlayer;
    final BiometricDisplayListener mOrientationListener;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass151 mPromptFallbackViewModelFactory;
    public final Provider mPromptSelectorInteractor;
    public final Provider mPromptViewModelProvider;
    IBiometricSysuiReceiver mReceiver;
    public Toast mSecondaryDisplayToast;
    public final SensorPrivacyManager mSensorPrivacyManager;
    public final SparseBooleanArray mSfpsEnrolledForUser;
    public List mSidefpsProps;
    public Rect mUdfpsBounds;
    public UdfpsController mUdfpsController;
    public final Provider mUdfpsControllerFactory;
    public final SparseBooleanArray mUdfpsEnrolledForUser;
    public final Lazy mUdfpsLogger;
    public UdfpsOverlayParams mUdfpsOverlayParams;
    public List mUdfpsProps;
    public IUdfpsRefreshRateRequestCallback mUdfpsRefreshRateRequestCallback;
    public final UdfpsUtils mUdfpsUtils;
    public final UserManager mUserManager;
    public final VibratorHelper mVibratorHelper;
    public final WakefulnessLifecycle mWakefulnessLifecycle;
    public final WindowManager mWindowManager;
    public final WindowManagerProvider mWindowManagerProvider;
    public Job mBiometricContextListenerJob = null;
    public float mScaleFactor = 1.0f;
    public final Set mCallbacks = new HashSet();
    public final Map mFpEnrolledForUser = new HashMap();
    public final DisplayInfo mCachedDisplayInfo = new DisplayInfo();
    final TaskStackListener mTaskStackListener = new TaskStackListener() { // from class: com.android.systemui.biometrics.AuthController.1
        public final void onTaskStackChanged() {
            if (AuthController.this.isOwnerInBackground()) {
                AuthController authController = AuthController.this;
                Handler handler = authController.mHandler;
                AuthController$$ExternalSyntheticLambda3 authController$$ExternalSyntheticLambda3 = new AuthController$$ExternalSyntheticLambda3(1);
                authController$$ExternalSyntheticLambda3.f$0 = authController;
                VarHandle.storeStoreFence();
                handler.post(authController$$ExternalSyntheticLambda3);
            }
        }
    };

    /* JADX INFO: renamed from: com.android.systemui.biometrics.AuthController$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 extends BiometricStateListener {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ AuthController this$0;

        public /* synthetic */ AnonymousClass4(AuthController authController, int i) {
            this.$r8$classId = i;
            this.this$0 = authController;
        }

        public final void onEnrollmentsChanged(int i, int i2, boolean z) {
            switch (this.$r8$classId) {
                case 0:
                    Handler handler = this.this$0.mHandler;
                    AuthController$4$$ExternalSyntheticLambda0 authController$4$$ExternalSyntheticLambda0 = new AuthController$4$$ExternalSyntheticLambda0(0);
                    authController$4$$ExternalSyntheticLambda0.f$0 = this;
                    authController$4$$ExternalSyntheticLambda0.f$1 = i;
                    authController$4$$ExternalSyntheticLambda0.f$2 = i2;
                    authController$4$$ExternalSyntheticLambda0.f$3 = z;
                    VarHandle.storeStoreFence();
                    handler.post(authController$4$$ExternalSyntheticLambda0);
                    break;
                default:
                    Handler handler2 = this.this$0.mHandler;
                    AuthController$4$$ExternalSyntheticLambda0 authController$4$$ExternalSyntheticLambda02 = new AuthController$4$$ExternalSyntheticLambda0(1);
                    authController$4$$ExternalSyntheticLambda02.f$0 = this;
                    authController$4$$ExternalSyntheticLambda02.f$1 = i;
                    authController$4$$ExternalSyntheticLambda02.f$2 = i2;
                    authController$4$$ExternalSyntheticLambda02.f$3 = z;
                    VarHandle.storeStoreFence();
                    handler2.post(authController$4$$ExternalSyntheticLambda02);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.AuthController$6, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass6 extends IFingerprintAuthenticatorsRegisteredCallback.Stub {
        public AnonymousClass6() {
        }

        public final void onAllAuthenticatorsRegistered(List list) {
            Handler handler = AuthController.this.mHandler;
            AuthController$6$$ExternalSyntheticLambda0 authController$6$$ExternalSyntheticLambda0 = new AuthController$6$$ExternalSyntheticLambda0();
            authController$6$$ExternalSyntheticLambda0.f$0 = this;
            authController$6$$ExternalSyntheticLambda0.f$1 = list;
            VarHandle.storeStoreFence();
            handler.post(authController$6$$ExternalSyntheticLambda0);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.AuthController$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass7 extends IFaceAuthenticatorsRegisteredCallback.Stub {
        public AnonymousClass7() {
        }

        public final void onAllAuthenticatorsRegistered(List list) {
            Handler handler = AuthController.this.mHandler;
            AuthController$$ExternalSyntheticLambda3 authController$$ExternalSyntheticLambda3 = new AuthController$$ExternalSyntheticLambda3(2);
            authController$$ExternalSyntheticLambda3.f$0 = this;
            VarHandle.storeStoreFence();
            handler.post(authController$$ExternalSyntheticLambda3);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Callback {
        default void onBiometricPromptDismissed() {
        }

        default void onBiometricPromptShown() {
        }

        default void onEnrollmentsChanged(int i) {
        }

        default void onBiometricPromptDismissed(int i) {
            onBiometricPromptDismissed();
        }

        default void onBiometricPromptShown(PromptInfo promptInfo) {
            onBiometricPromptShown();
        }

        default void onEnrollmentsChanged(BiometricType biometricType, int i, boolean z) {
        }

        default void onAllAuthenticatorsRegistered(int i) {
        }

        default void onFingerprintLocationChanged() {
        }

        default void onUdfpsLocationChanged(UdfpsOverlayParams udfpsOverlayParams) {
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mhandleEnrollmentsChanged, reason: not valid java name */
    public static void m936$$Nest$mhandleEnrollmentsChanged(AuthController authController, int i, int i2, int i3, boolean z) {
        authController.mExecution.assertIsMainThread();
        Log.d("AuthController", "handleEnrollmentsChanged, userId: " + i2 + ", sensorId: " + i3 + ", hasEnrollments: " + z);
        BiometricType biometricType = BiometricType.UNKNOWN;
        List list = authController.mFpProps;
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal = (FingerprintSensorPropertiesInternal) it.next();
                if (fingerprintSensorPropertiesInternal.sensorId == i3) {
                    authController.mFpEnrolledForUser.put(Integer.valueOf(i2), Boolean.valueOf(z));
                    if (fingerprintSensorPropertiesInternal.isAnyUdfpsType()) {
                        biometricType = BiometricType.UNDER_DISPLAY_FINGERPRINT;
                        authController.mUdfpsEnrolledForUser.put(i2, z);
                    } else if (fingerprintSensorPropertiesInternal.isAnySidefpsType()) {
                        biometricType = BiometricType.SIDE_FINGERPRINT;
                        authController.mSfpsEnrolledForUser.put(i2, z);
                    } else {
                        biometricType = fingerprintSensorPropertiesInternal.sensorType == 1 ? BiometricType.REAR_FINGERPRINT : BiometricType.OTHER_FINGERPRINT;
                    }
                }
            }
        }
        List list2 = authController.mFaceProps;
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (((FaceSensorPropertiesInternal) it2.next()).sensorId == i3) {
                    authController.mFaceEnrolledForUser.put(i2, z);
                    biometricType = BiometricType.FACE;
                    break;
                }
            }
        } else {
            Log.d("AuthController", "handleEnrollmentsChanged, mFaceProps is null");
        }
        for (Callback callback : (HashSet) authController.mCallbacks) {
            callback.onEnrollmentsChanged(i);
            callback.onEnrollmentsChanged(biometricType, i2, z);
        }
    }

    public AuthController(Context context, CoroutineScope coroutineScope, ExecutionImpl executionImpl, CommandQueue commandQueue, ActivityTaskManager activityTaskManager, WindowManager windowManager, FingerprintManager fingerprintManager, FaceManager faceManager, Optional optional, dagger.internal.Provider provider, DisplayManager displayManager, WakefulnessLifecycle wakefulnessLifecycle, UserManager userManager, LockPatternUtils lockPatternUtils, Lazy lazy, Lazy lazy2, dagger.internal.Provider provider2, dagger.internal.Provider provider3, dagger.internal.Provider provider4, InteractionJankMonitor interactionJankMonitor, Handler handler, DelayableExecutor delayableExecutor, UdfpsUtils udfpsUtils, VibratorHelper vibratorHelper, KeyguardManager keyguardManager, MSDLPlayer mSDLPlayer, WindowManagerProvider windowManagerProvider, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass151 anonymousClass151, FocusedDisplayRepository focusedDisplayRepository) {
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.biometrics.AuthController.2
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                    String stringExtra = intent.getStringExtra("reason");
                    if (stringExtra == null) {
                        stringExtra = "unknown";
                    }
                    AuthController.this.closeDialog(3, stringExtra);
                }
            }
        };
        this.mBroadcastReceiver = broadcastReceiver;
        this.mContext = context;
        this.mExecution = executionImpl;
        this.mUserManager = userManager;
        this.mLockPatternUtils = lockPatternUtils;
        this.mHandler = handler;
        this.mBackgroundExecutor = delayableExecutor;
        this.mCommandQueue = commandQueue;
        this.mActivityTaskManager = activityTaskManager;
        this.mFingerprintManager = fingerprintManager;
        this.mFaceManager = faceManager;
        if (optional.orElse(null) != null) {
            throw new ClassCastException();
        }
        this.mUdfpsControllerFactory = provider;
        this.mUdfpsLogger = lazy;
        this.mDisplayManager = displayManager;
        this.mWindowManager = windowManager;
        this.mInteractionJankMonitor = interactionJankMonitor;
        this.mUdfpsEnrolledForUser = new SparseBooleanArray();
        this.mSfpsEnrolledForUser = new SparseBooleanArray();
        this.mFaceEnrolledForUser = new SparseBooleanArray();
        this.mUdfpsUtils = udfpsUtils;
        this.mApplicationCoroutineScope = coroutineScope;
        this.mVibratorHelper = vibratorHelper;
        this.mMSDLPlayer = mSDLPlayer;
        this.mPromptFallbackViewModelFactory = anonymousClass151;
        this.mLogContextInteractor = lazy2;
        this.mPromptSelectorInteractor = provider2;
        this.mPromptViewModelProvider = provider4;
        this.mCredentialViewModelProvider = provider3;
        Executor mainExecutor = context.getMainExecutor();
        AuthController$$ExternalSyntheticLambda0 authController$$ExternalSyntheticLambda0 = new AuthController$$ExternalSyntheticLambda0();
        authController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        keyguardManager.addKeyguardLockedStateListener(mainExecutor, authController$$ExternalSyntheticLambda0);
        AuthController$$ExternalSyntheticLambda1 authController$$ExternalSyntheticLambda1 = new AuthController$$ExternalSyntheticLambda1();
        authController$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.mOrientationListener = new BiometricDisplayListener(context, displayManager, handler, BiometricDisplayListener.SensorType.Generic.INSTANCE, authController$$ExternalSyntheticLambda1);
        this.mWakefulnessLifecycle = wakefulnessLifecycle;
        this.mFaceProps = faceManager != null ? faceManager.getSensorPropertiesInternal() : null;
        this.mDisplay = context.getDisplay();
        updateSensorLocations();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
        context.registerReceiver(broadcastReceiver, intentFilter, 2);
        this.mSensorPrivacyManager = (SensorPrivacyManager) context.getSystemService(SensorPrivacyManager.class);
        this.mWindowManagerProvider = windowManagerProvider;
        this.mFocusedDisplayRepository = focusedDisplayRepository;
    }

    public final void addCallback(Callback callback) {
        this.mCallbacks.add(callback);
    }

    public final void cancelSecondaryDisplayToast() {
        this.mExecution.assertIsMainThread();
        Toast toast = this.mSecondaryDisplayToast;
        if (toast != null) {
            toast.cancel();
            this.mSecondaryDisplayToast = null;
        }
    }

    public final void closeDialog(int i, String str) {
        if (isShowing()) {
            Log.i("AuthController", "Close BP, reason :".concat(str));
            this.mCurrentDialog.animateAway(0, false);
            this.mCurrentDialog = null;
            Iterator it = ((HashSet) this.mCallbacks).iterator();
            while (it.hasNext()) {
                ((Callback) it.next()).onBiometricPromptDismissed(i);
            }
            try {
                IBiometricSysuiReceiver iBiometricSysuiReceiver = this.mReceiver;
                if (iBiometricSysuiReceiver != null) {
                    iBiometricSysuiReceiver.onDialogDismissed(i, (byte[]) null);
                    this.mReceiver = null;
                }
            } catch (RemoteException e) {
                Log.e("AuthController", "Remote exception", e);
            }
            cancelSecondaryDisplayToast();
        }
    }

    @Override // com.android.systemui.doze.DozeReceiver
    public final void dozeTimeTick() {
        UdfpsController udfpsController = this.mUdfpsController;
        if (udfpsController != null) {
            udfpsController.getClass();
        }
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        AuthContainerView authContainerView = this.mCurrentDialog;
        printWriter.println("  mCachedDisplayInfo=" + this.mCachedDisplayInfo);
        StringBuilder sbM = MagnificationImpl$$ExternalSyntheticOutline0.m(new StringBuilder("  mScaleFactor="), this.mScaleFactor, printWriter, "  fingerprintSensorLocationInNaturalOrientation=");
        sbM.append(getFingerprintSensorLocationInNaturalOrientation());
        printWriter.println(sbM.toString());
        printWriter.println("  fingerprintSensorLocation=" + this.mFingerprintSensorLocation);
        printWriter.println("  udfpsBounds=" + this.mUdfpsBounds);
        printWriter.println("  allFingerprintAuthenticatorsRegistered=" + this.mAllFingerprintAuthenticatorsRegistered);
        printWriter.println("  currentDialog=" + authContainerView);
        if (authContainerView != null) {
            printWriter.println("    isAttachedToWindow=" + authContainerView.isAttachedToWindow());
            StringBuilder sbM2 = KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("    containerState="), authContainerView.mContainerState, printWriter, "    pendingCallbackReason=");
            sbM2.append(authContainerView.mPendingCallbackReason);
            printWriter.println(sbM2.toString());
            KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("    config exist="), authContainerView.mConfig != null, printWriter);
            if (authContainerView.mConfig != null) {
                KeyguardUpdateMonitor$$ExternalSyntheticOutline0.m(new StringBuilder("    config.sensorIds exist="), authContainerView.mConfig.mSensorIds != null, printWriter);
            }
        }
    }

    public final IBiometricSysuiReceiver getCurrentReceiver(long j) {
        AuthContainerView authContainerView = this.mCurrentDialog;
        if (authContainerView == null) {
            Log.w("AuthController", "shouldNotifyReceiver: dialog already gone");
            return null;
        }
        if (j != authContainerView.mConfig.mRequestId) {
            Log.w("AuthController", "shouldNotifyReceiver: requestId doesn't match");
            return null;
        }
        if (this.mReceiver == null) {
            Log.w("AuthController", "getCurrentReceiver: Receiver is null");
        }
        return this.mReceiver;
    }

    public final Point getFingerprintSensorLocationInNaturalOrientation() {
        if (getUdfpsLocation() != null) {
            return getUdfpsLocation();
        }
        int naturalWidth = this.mCachedDisplayInfo.getNaturalWidth() / 2;
        try {
            naturalWidth = this.mContext.getResources().getDimensionPixelSize(R.dimen.physical_fingerprint_sensor_center_screen_location_x);
        } catch (Resources.NotFoundException unused) {
        }
        return new Point((int) (naturalWidth * this.mScaleFactor), (int) (this.mContext.getResources().getDimensionPixelSize(R.dimen.physical_fingerprint_sensor_center_screen_location_y) * this.mScaleFactor));
    }

    public final Point getUdfpsLocation() {
        if (this.mUdfpsController == null || this.mUdfpsBounds == null) {
            return null;
        }
        return new Point(this.mUdfpsBounds.centerX(), this.mUdfpsBounds.centerY());
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void handleShowGlobalActionsMenu() {
        closeDialog(3, "PowerMenu shown");
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void hideAuthenticationDialog(long j) {
        cancelSecondaryDisplayToast();
        AuthContainerView authContainerView = this.mCurrentDialog;
        if (authContainerView == null) {
            return;
        }
        if (j != authContainerView.mConfig.mRequestId) {
            Log.w("AuthController", "ignore - ids do not match: " + j + " current: " + this.mCurrentDialog.mConfig.mRequestId);
            return;
        }
        authContainerView.animateAway(0, false);
        Iterator it = ((HashSet) this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((Callback) it.next()).onBiometricPromptDismissed(6);
        }
        this.mCurrentDialog = null;
    }

    public final boolean isOpticalUdfpsEnrolled(int i) {
        List list;
        return isUdfpsEnrolled(i) && (list = this.mUdfpsProps) != null && ((FingerprintSensorPropertiesInternal) list.get(0)).sensorType == 3;
    }

    public final boolean isOwnerInBackground() {
        AuthContainerView authContainerView = this.mCurrentDialog;
        boolean z = false;
        if (authContainerView != null) {
            AuthContainerView.Config config = authContainerView.mConfig;
            String str = config.mOpPackageName;
            String classNameIfItIsConfirmDeviceCredentialActivity = config.mPromptInfo.getClassNameIfItIsConfirmDeviceCredentialActivity();
            ActivityTaskManager activityTaskManager = this.mActivityTaskManager;
            Context context = this.mContext;
            List tasks = activityTaskManager.getTasks(Integer.MAX_VALUE);
            if (tasks == null || tasks.isEmpty()) {
                Log.w("SysUIBiometricUtils", "No running tasks reported");
            } else {
                ComponentName componentName = ((ActivityManager.RunningTaskInfo) tasks.get(0)).topActivity;
                boolean z2 = context.checkCallingOrSelfPermission("android.permission.USE_BIOMETRIC_INTERNAL") == 0 && "android".equals(str);
                componentName.getClass();
                boolean zAreEqual = Intrinsics.areEqual(componentName.getPackageName(), str);
                boolean z3 = classNameIfItIsConfirmDeviceCredentialActivity != null;
                String className = componentName.getClassName();
                if (z2 || zAreEqual ? !(!z3 || Intrinsics.areEqual(classNameIfItIsConfirmDeviceCredentialActivity, className)) : !(z3 && Intrinsics.areEqual(classNameIfItIsConfirmDeviceCredentialActivity, className))) {
                    Iterator it = tasks.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = true;
                            break;
                        }
                        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) it.next();
                        ComponentName componentName2 = runningTaskInfo.topActivity;
                        componentName2.getClass();
                        String packageName = componentName2.getPackageName();
                        ComponentName componentName3 = runningTaskInfo.topActivity;
                        componentName3.getClass();
                        componentName3.getClassName();
                        boolean z4 = runningTaskInfo.isVisible;
                        boolean zAreEqual2 = Intrinsics.areEqual(packageName, str);
                        if (z4 && zAreEqual2 && !z3) {
                            break;
                        }
                    }
                }
            }
            if (z) {
                MotionLayout$$ExternalSyntheticOutline0.m("Evicting client due to top activity is not : ", str, "AuthController");
            }
        }
        return z;
    }

    public final boolean isShowing() {
        return this.mCurrentDialog != null;
    }

    public final boolean isUdfpsEnrolled(int i) {
        if (this.mUdfpsController == null) {
            return false;
        }
        return this.mUdfpsEnrolledForUser.get(i);
    }

    public final boolean isUdfpsSupported() {
        List list = this.mUdfpsProps;
        return (list == null || list.isEmpty()) ? false : true;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onBiometricAuthenticated(int i) {
        AuthContainerView authContainerView = this.mCurrentDialog;
        if (authContainerView == null) {
            Log.w("AuthController", "onBiometricAuthenticated callback but dialog gone");
            return;
        }
        Spaghetti spaghetti = authContainerView.mBiometricView;
        if (spaghetti != null) {
            spaghetti.onAuthenticationSucceeded(i);
        } else {
            Log.e("AuthContainerView", "onAuthenticationSucceeded(): mBiometricView is null");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void onBiometricError(int r10, int r11, int r12) {
        /*
            Method dump skipped, instruction units count: 261
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.AuthController.onBiometricError(int, int, int):void");
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void onBiometricHelp(int i, String str) {
        AuthContainerView authContainerView = this.mCurrentDialog;
        if (authContainerView == null) {
            Log.w("AuthController", "onBiometricHelp callback but dialog gone");
            return;
        }
        Spaghetti spaghetti = authContainerView.mBiometricView;
        if (spaghetti != null) {
            spaghetti.onHelp(i, str);
        } else {
            Log.e("AuthContainerView", "onHelp(): mBiometricView is null");
        }
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public final void onConfigChanged(Configuration configuration) {
        updateSensorLocations();
        AuthContainerView authContainerView = this.mCurrentDialog;
        if (authContainerView != null) {
            PromptViewModel promptViewModel = authContainerView.mPromptViewModel;
            authContainerView.dismissWithoutCallback();
            this.mCurrentDialog = null;
            showDialog(this.mCurrentDialogArgs, true, promptViewModel);
        }
    }

    public final void removeCallback(Callback callback) {
        this.mCallbacks.remove(callback);
    }

    public Point rotateToCurrentOrientation(Point point, DisplayInfo displayInfo) {
        RotationUtils.rotatePoint(point, displayInfo.rotation, displayInfo.getNaturalWidth(), displayInfo.getNaturalHeight());
        return point;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setBiometricContextListener(IBiometricContextListener iBiometricContextListener) {
        Job job = this.mBiometricContextListenerJob;
        if (job != null) {
            job.cancel(null);
        }
        this.mBiometricContextListenerJob = ((LogContextInteractorImpl) this.mLogContextInteractor.get()).addBiometricContextListener(iBiometricContextListener);
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void setUdfpsRefreshRateCallback(IUdfpsRefreshRateRequestCallback iUdfpsRefreshRateRequestCallback) {
        this.mUdfpsRefreshRateRequestCallback = iUdfpsRefreshRateRequestCallback;
    }

    @Override // com.android.systemui.statusbar.CommandQueue.Callbacks
    public final void showAuthenticationDialog(PromptInfo promptInfo, IBiometricSysuiReceiver iBiometricSysuiReceiver, int[] iArr, boolean z, boolean z2, int i, long j, String str, long j2) {
        boolean z3;
        promptInfo.getAuthenticators();
        SomeArgs someArgsObtain = SomeArgs.obtain();
        someArgsObtain.arg1 = promptInfo;
        someArgsObtain.arg2 = iBiometricSysuiReceiver;
        someArgsObtain.arg3 = iArr;
        someArgsObtain.arg4 = Boolean.valueOf(z);
        someArgsObtain.arg5 = Boolean.valueOf(z2);
        someArgsObtain.argi1 = i;
        someArgsObtain.arg6 = str;
        someArgsObtain.argl1 = j;
        someArgsObtain.argl2 = j2;
        if (this.mCurrentDialog != null) {
            Log.w("AuthController", "mCurrentDialog: " + this.mCurrentDialog);
            z3 = true;
        } else {
            z3 = false;
        }
        showDialog(someArgsObtain, z3, (PromptViewModel) this.mPromptViewModelProvider.get());
    }

    public final void showDialog(SomeArgs someArgs, boolean z, PromptViewModel promptViewModel) {
        WindowManager windowManager;
        int iIntValue;
        Display display;
        ExecutionImpl executionImpl = this.mExecution;
        executionImpl.assertIsMainThread();
        this.mCurrentDialogArgs = someArgs;
        PromptInfo promptInfo = (PromptInfo) someArgs.arg1;
        int[] iArr = (int[]) someArgs.arg3;
        ((Boolean) someArgs.arg4).getClass();
        boolean zBooleanValue = ((Boolean) someArgs.arg5).booleanValue();
        int i = someArgs.argi1;
        String str = (String) someArgs.arg6;
        long j = someArgs.argl1;
        long j2 = someArgs.argl2;
        cancelSecondaryDisplayToast();
        UserManager userManager = this.mUserManager;
        LockPatternUtils lockPatternUtils = this.mLockPatternUtils;
        AuthContainerView.Config config = new AuthContainerView.Config();
        config.mContext = this.mContext;
        config.mCallback = this;
        config.mPromptInfo = promptInfo;
        config.mRequireConfirmation = zBooleanValue;
        config.mUserId = i;
        config.mOpPackageName = str;
        config.mSkipIntro = z;
        config.mOperationId = j;
        config.mRequestId = j2;
        config.mSensorIds = iArr;
        AuthContainerView authContainerView = new AuthContainerView(config, this.mApplicationCoroutineScope, this.mFpProps, this.mFaceProps, this.mWakefulnessLifecycle, userManager, lockPatternUtils, this.mInteractionJankMonitor, this.mPromptSelectorInteractor, promptViewModel, this.mCredentialViewModelProvider, this.mVibratorHelper, this.mMSDLPlayer, this.mPromptFallbackViewModelFactory);
        AuthContainerView authContainerView2 = this.mCurrentDialog;
        if (authContainerView2 != null) {
            authContainerView2.dismissWithoutCallback();
        }
        this.mReceiver = (IBiometricSysuiReceiver) someArgs.arg2;
        Iterator it = ((HashSet) this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((Callback) it.next()).onBiometricPromptShown(promptInfo);
        }
        this.mCurrentDialog = authContainerView;
        if (!promptInfo.isAllowBackgroundAuthentication() && isOwnerInBackground()) {
            executionImpl.assertIsMainThread();
            closeDialog(3, "owner not in foreground");
            return;
        }
        if (this.mUserManager.isVisibleBackgroundUsersSupported()) {
            UserManager userManager2 = (UserManager) this.mContext.createContextAsUser(UserHandle.of(i), 0).getSystemService(UserManager.class);
            if (userManager2 == null) {
                InvocationLightsView$$ExternalSyntheticOutline0.m(i, "unable to get UserManager for user=", "AuthController");
            } else if (userManager2.isUserVisible()) {
                int mainDisplayIdAssignedToUser = userManager2.getMainDisplayIdAssignedToUser();
                if (mainDisplayIdAssignedToUser == -1) {
                    InvocationLightsView$$ExternalSyntheticOutline0.m(i, "unable to get display assigned to user=", "AuthController");
                } else {
                    Display display2 = this.mDisplayManager.getDisplay(mainDisplayIdAssignedToUser);
                    if (display2 == null) {
                        InvocationLightsView$$ExternalSyntheticOutline0.m(i, "unable to get Display for user=", "AuthController");
                    } else {
                        Context contextCreateDisplayContext = this.mContext.createDisplayContext(display2);
                        ((WindowManagerProviderImpl) this.mWindowManagerProvider).getClass();
                        windowManager = WindowManagerUtils.getWindowManager(contextCreateDisplayContext);
                    }
                }
            } else {
                windowManager = this.mWindowManager;
            }
            windowManager = null;
        } else {
            windowManager = this.mWindowManager;
        }
        if (windowManager == null) {
            closeDialog(9, "unable to get WM instance for user");
            return;
        }
        AuthContainerView authContainerView3 = this.mCurrentDialog;
        windowManager.addView(authContainerView3, AuthContainerView.getLayoutParams(authContainerView3.mWindowToken, authContainerView3.mConfig.mPromptInfo.getTitle(), ((PromptKind) authContainerView3.mPromptViewModel.promptKind.$$delegate_0.getValue()).isCredential()));
        if (!DesktopExperienceFlags.SHOW_BIOMETRIC_PROMPT_SECONDARY_DISPLAY_MESSAGE.isTrue() || (iIntValue = ((Integer) ((FocusedDisplayRepositoryImpl) this.mFocusedDisplayRepository).focusedDisplayId.$$delegate_0.getValue()).intValue()) == 0 || (display = this.mDisplayManager.getDisplay(iIntValue)) == null) {
            return;
        }
        Toast toastMakeText = Toast.makeText(this.mContext.createDisplayContext(display), android.R.string.biometric_error_generic, 1);
        this.mSecondaryDisplayToast = toastMakeText;
        toastMakeText.show();
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.mCommandQueue.addCallback((CommandQueue.Callbacks) this);
        FingerprintManager fingerprintManager = this.mFingerprintManager;
        if (fingerprintManager != null) {
            fingerprintManager.addAuthenticatorsRegisteredCallback(new AnonymousClass6());
        }
        FaceManager faceManager = this.mFaceManager;
        if (faceManager != null) {
            faceManager.addAuthenticatorsRegisteredCallback(new AnonymousClass7());
        }
        this.mActivityTaskManager.registerTaskStackListener(this.mTaskStackListener);
        BiometricDisplayListener biometricDisplayListener = this.mOrientationListener;
        Display display = biometricDisplayListener.context.getDisplay();
        if (display != null) {
            display.getDisplayInfo(biometricDisplayListener.cachedDisplayInfo);
        }
        biometricDisplayListener.displayManager.registerDisplayListener(biometricDisplayListener, biometricDisplayListener.handler, 4L);
        updateSensorLocations();
    }

    public final void updateSensorLocations() {
        this.mDisplay.getDisplayInfo(this.mCachedDisplayInfo);
        DisplayInfo displayInfo = this.mCachedDisplayInfo;
        this.mUdfpsUtils.getClass();
        Display.Mode maximumResolutionDisplayMode = DisplayUtils.getMaximumResolutionDisplayMode(displayInfo.supportedModes);
        float physicalPixelDisplaySizeRatio = DisplayUtils.getPhysicalPixelDisplaySizeRatio(maximumResolutionDisplayMode.getPhysicalWidth(), maximumResolutionDisplayMode.getPhysicalHeight(), displayInfo.getNaturalWidth(), displayInfo.getNaturalHeight());
        if (physicalPixelDisplaySizeRatio == Float.POSITIVE_INFINITY) {
            physicalPixelDisplaySizeRatio = 1.0f;
        }
        this.mScaleFactor = physicalPixelDisplaySizeRatio;
        updateUdfpsLocation();
        if (this.mFpProps == null) {
            this.mFingerprintSensorLocation = null;
        } else {
            this.mFingerprintSensorLocation = rotateToCurrentOrientation(getFingerprintSensorLocationInNaturalOrientation(), this.mCachedDisplayInfo);
        }
        Iterator it = ((HashSet) this.mCallbacks).iterator();
        while (it.hasNext()) {
            ((Callback) it.next()).onFingerprintLocationChanged();
        }
    }

    public final void updateUdfpsLocation() {
        if (this.mUdfpsController != null) {
            FingerprintSensorPropertiesInternal fingerprintSensorPropertiesInternal = (FingerprintSensorPropertiesInternal) this.mUdfpsProps.get(0);
            Rect rect = this.mUdfpsBounds;
            UdfpsOverlayParams udfpsOverlayParams = this.mUdfpsOverlayParams;
            Rect rect2 = fingerprintSensorPropertiesInternal.getLocation().getRect();
            this.mUdfpsBounds = rect2;
            rect2.scale(this.mScaleFactor);
            Rect rect3 = new Rect(0, this.mCachedDisplayInfo.getNaturalHeight() / 2, this.mCachedDisplayInfo.getNaturalWidth(), this.mCachedDisplayInfo.getNaturalHeight());
            Rect rect4 = this.mUdfpsBounds;
            UdfpsOverlayParams udfpsOverlayParams2 = new UdfpsOverlayParams(rect4, rect3, this.mCachedDisplayInfo.getNaturalWidth(), this.mCachedDisplayInfo.getNaturalHeight(), this.mScaleFactor, this.mCachedDisplayInfo.rotation, fingerprintSensorPropertiesInternal.sensorType);
            this.mUdfpsOverlayParams = udfpsOverlayParams2;
            UdfpsController udfpsController = this.mUdfpsController;
            if (udfpsController.mSensorProps.sensorId != fingerprintSensorPropertiesInternal.sensorId) {
                udfpsController.mSensorProps = fingerprintSensorPropertiesInternal;
                Log.w("UdfpsController", "updateUdfpsParams | sensorId has changed");
            }
            if (!udfpsController.mOverlayParams.equals(udfpsOverlayParams2)) {
                udfpsController.mOverlayParams = udfpsOverlayParams2;
                UdfpsControllerOverlay udfpsControllerOverlay = udfpsController.mOverlay;
                if (udfpsControllerOverlay != null && udfpsControllerOverlay.requestReason == 4) {
                    udfpsControllerOverlay.overlayParams = udfpsOverlayParams2;
                    udfpsControllerOverlay.sensorBounds = rect4;
                    UdfpsTouchOverlay udfpsTouchOverlay = udfpsControllerOverlay.overlayTouchView;
                    if (udfpsTouchOverlay != null) {
                        udfpsTouchOverlay.sensorRect = rect4;
                    }
                    if (udfpsTouchOverlay != null && udfpsControllerOverlay.addViewRunnable == null) {
                        WindowManager windowManager = udfpsControllerOverlay.windowManager;
                        WindowManager.LayoutParams layoutParams = udfpsControllerOverlay.coreLayoutParams;
                        udfpsControllerOverlay.updateDimensions(layoutParams);
                        windowManager.updateViewLayout(udfpsTouchOverlay, layoutParams);
                    }
                } else if (udfpsControllerOverlay != null) {
                    udfpsController.hideUdfpsOverlay();
                    udfpsController.showUdfpsOverlay(udfpsControllerOverlay);
                }
            }
            if (Objects.equals(rect, this.mUdfpsBounds) && Objects.equals(udfpsOverlayParams, this.mUdfpsOverlayParams)) {
                return;
            }
            Iterator it = ((HashSet) this.mCallbacks).iterator();
            while (it.hasNext()) {
                ((Callback) it.next()).onUdfpsLocationChanged(this.mUdfpsOverlayParams);
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.AuthController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements UdfpsController.Callback {
        public /* synthetic */ AuthController this$0;

        @Override // com.android.systemui.biometrics.UdfpsController.Callback
        public final void onFingerDown() {
            AuthContainerView authContainerView = this.this$0.mCurrentDialog;
            if (authContainerView != null) {
                if (authContainerView.mBiometricView == null) {
                    Log.e("AuthContainerView", "onPointerDown(): mBiometricView is null");
                } else if (authContainerView.mFailedModalities.contains(8)) {
                    Log.d("AuthContainerView", "retrying failed modalities (pointer down)");
                    authContainerView.mFailedModalities.remove(8);
                    authContainerView.mBiometricCallback.onButtonTryAgain();
                }
            }
        }

        @Override // com.android.systemui.biometrics.UdfpsController.Callback
        public final void onFingerUp() {
        }
    }
}
