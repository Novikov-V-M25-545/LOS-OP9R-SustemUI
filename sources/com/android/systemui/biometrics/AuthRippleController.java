package com.android.systemui.biometrics;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.biometrics.BiometricSourceType;
import android.util.DisplayMetrics;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.animation.Interpolators;
import com.android.internal.graphics.ColorUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.logging.KeyguardLogger;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticLambda2;
import com.android.systemui.CoreStartable;
import com.android.systemui.biometrics.data.repository.FacePropertyRepositoryImpl;
import com.android.systemui.deviceentry.domain.interactor.AuthRippleInteractor;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.shared.model.BiometricUnlockSource;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.statusbar.CircleReveal;
import com.android.systemui.statusbar.LightRevealScrim;
import com.android.systemui.statusbar.NotificationShadeWindowController;
import com.android.systemui.statusbar.commandline.Command;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import com.android.systemui.statusbar.phone.BiometricUnlockController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.util.ViewController;
import com.android.wm.shell.R;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AuthRippleController extends ViewController implements CoreStartable, KeyguardStateController.Callback, WakefulnessLifecycle.Observer {
    public final AuthController authController;
    public final AuthRippleController$authControllerCallback$1 authControllerCallback;
    public final AuthRippleInteractor authRippleInteractor;
    public final BiometricUnlockController biometricUnlockController;
    public CircleReveal circleReveal;
    public final CommandRegistry commandRegistry;
    public final AuthRippleController$configurationChangedListener$1 configurationChangedListener;
    public final ConfigurationController configurationController;
    public final DisplayMetrics displayMetrics;
    public final FacePropertyRepositoryImpl facePropertyRepository;
    public Point faceSensorLocation;
    public Point fingerprintSensorLocation;
    public final KeyguardStateController keyguardStateController;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final AuthRippleController$keyguardUpdateMonitorCallback$1 keyguardUpdateMonitorCallback;
    public final KeyguardLogger logger;
    public final NotificationShadeWindowController notificationShadeWindowController;
    public final StatusBarStateController statusBarStateController;
    public final Context sysuiContext;
    public UdfpsController udfpsController;
    public final AuthRippleController$udfpsControllerCallback$1 udfpsControllerCallback;
    public final Provider udfpsControllerProvider;
    public float udfpsRadius;
    public final WakefulnessLifecycle wakefulnessLifecycle;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.AuthRippleController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.biometrics.AuthRippleController$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00451 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ AuthRippleController this$0;

            /* JADX INFO: renamed from: com.android.systemui.biometrics.AuthRippleController$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C00461 implements FlowCollector {
                public /* synthetic */ AuthRippleController this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    BiometricUnlockSource biometricUnlockSource = (BiometricUnlockSource) obj;
                    AuthRippleController authRippleController = this.this$0;
                    if (biometricUnlockSource == BiometricUnlockSource.FINGERPRINT_SENSOR) {
                        AuthRippleController.access$showUnlockRippleInternal(authRippleController, BiometricSourceType.FINGERPRINT);
                    } else {
                        AuthRippleController.access$showUnlockRippleInternal(authRippleController, BiometricSourceType.FACE);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00451(AuthRippleController authRippleController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = authRippleController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C00451(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00451) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    AuthRippleController authRippleController = this.this$0;
                    ChannelLimitedFlowMerge channelLimitedFlowMerge = authRippleController.authRippleInteractor.showUnlockRipple;
                    C00461 c00461 = new C00461();
                    c00461.this$0 = authRippleController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (channelLimitedFlowMerge.collect(c00461, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = AuthRippleController.this.new AnonymousClass1((Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C00451 c00451 = new C00451(AuthRippleController.this, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c00451, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AuthRippleCommand implements Command {
        public /* synthetic */ AuthRippleController this$0;

        public static void invalidCommand(PrintWriter printWriter) {
            AuthRippleController$AuthRippleCommand$$ExternalSyntheticOutline0.m(printWriter, "invalid command", "Usage: adb shell cmd statusbar auth-ripple <command>", "Available commands:", "  dwell");
            printWriter.println("  fingerprint");
            printWriter.println("  face");
            printWriter.println("  custom <x-location: int> <y-location: int>");
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.android.systemui.statusbar.commandline.Command
        public final void execute(PrintWriter printWriter, List list) {
            AuthRippleController authRippleController = this.this$0;
            if (list.isEmpty()) {
                invalidCommand(printWriter);
                return;
            }
            String str = (String) list.get(0);
            switch (str.hashCode()) {
                case -1375934236:
                    if (str.equals("fingerprint")) {
                        printWriter.println("fingerprint ripple sensorLocation=" + authRippleController.fingerprintSensorLocation);
                        AuthRippleController.access$showUnlockRippleInternal(authRippleController, BiometricSourceType.FINGERPRINT);
                        return;
                    }
                    break;
                case -1349088399:
                    if (str.equals("custom")) {
                        if (list.size() != 3 || StringsKt__StringNumberConversionsJVMKt.toFloatOrNull((String) list.get(1)) == null || StringsKt__StringNumberConversionsJVMKt.toFloatOrNull((String) list.get(2)) == null) {
                            invalidCommand(printWriter);
                            return;
                        }
                        printWriter.println("custom ripple sensorLocation=" + list.get(1) + ", " + list.get(2));
                        ((AuthRippleView) authRippleController.mView).setSensorLocation(new Point(Integer.parseInt((String) list.get(1)), Integer.parseInt((String) list.get(2))));
                        authRippleController.showUnlockedRipple();
                        return;
                    }
                    break;
                case 3135069:
                    if (str.equals("face")) {
                        printWriter.println("face ripple sensorLocation=" + authRippleController.faceSensorLocation);
                        AuthRippleController.access$showUnlockRippleInternal(authRippleController, BiometricSourceType.FACE);
                        return;
                    }
                    break;
                case 95997746:
                    if (str.equals("dwell")) {
                        AuthRippleController.access$showDwellRipple(authRippleController);
                        printWriter.println("lock screen dwell ripple: \n\tsensorLocation=" + authRippleController.fingerprintSensorLocation + "\n\tudfpsRadius=" + authRippleController.udfpsRadius);
                        return;
                    }
                    break;
            }
            invalidCommand(printWriter);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.AuthRippleController$showUnlockedRipple$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ AuthRippleController this$0;

        @Override // java.lang.Runnable
        public final void run() {
            AuthRippleController authRippleController = this.this$0;
            ((NotificationShadeWindowControllerImpl) authRippleController.notificationShadeWindowController).setForcePluginOpen(authRippleController, false);
        }
    }

    public AuthRippleController(Context context, AuthController authController, ConfigurationController configurationController, KeyguardUpdateMonitor keyguardUpdateMonitor, KeyguardStateController keyguardStateController, WakefulnessLifecycle wakefulnessLifecycle, CommandRegistry commandRegistry, NotificationShadeWindowController notificationShadeWindowController, dagger.internal.Provider provider, StatusBarStateController statusBarStateController, DisplayMetrics displayMetrics, KeyguardLogger keyguardLogger, BiometricUnlockController biometricUnlockController, LightRevealScrim lightRevealScrim, AuthRippleInteractor authRippleInteractor, FacePropertyRepositoryImpl facePropertyRepositoryImpl, AuthRippleView authRippleView) {
        super(authRippleView);
        this.sysuiContext = context;
        this.authController = authController;
        this.configurationController = configurationController;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.keyguardStateController = keyguardStateController;
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        this.commandRegistry = commandRegistry;
        this.notificationShadeWindowController = notificationShadeWindowController;
        this.udfpsControllerProvider = provider;
        this.statusBarStateController = statusBarStateController;
        this.displayMetrics = displayMetrics;
        this.logger = keyguardLogger;
        this.biometricUnlockController = biometricUnlockController;
        this.authRippleInteractor = authRippleInteractor;
        this.facePropertyRepository = facePropertyRepositoryImpl;
        this.udfpsRadius = -1.0f;
        if (authRippleView != null) {
            RepeatWhenAttachedKt.repeatWhenAttached$default(authRippleView, null, new AnonymousClass1(null), 3);
        }
        AuthRippleController$keyguardUpdateMonitorCallback$1 authRippleController$keyguardUpdateMonitorCallback$1 = new AuthRippleController$keyguardUpdateMonitorCallback$1();
        authRippleController$keyguardUpdateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardUpdateMonitorCallback = authRippleController$keyguardUpdateMonitorCallback$1;
        AuthRippleController$configurationChangedListener$1 authRippleController$configurationChangedListener$1 = new AuthRippleController$configurationChangedListener$1();
        authRippleController$configurationChangedListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.configurationChangedListener = authRippleController$configurationChangedListener$1;
        AuthRippleController$udfpsControllerCallback$1 authRippleController$udfpsControllerCallback$1 = new AuthRippleController$udfpsControllerCallback$1();
        authRippleController$udfpsControllerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.udfpsControllerCallback = authRippleController$udfpsControllerCallback$1;
        AuthRippleController$authControllerCallback$1 authRippleController$authControllerCallback$1 = new AuthRippleController$authControllerCallback$1();
        authRippleController$authControllerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.authControllerCallback = authRippleController$authControllerCallback$1;
    }

    public static final void access$showDwellRipple(AuthRippleController authRippleController) {
        authRippleController.fingerprintSensorLocation = authRippleController.authController.mFingerprintSensorLocation;
        authRippleController.faceSensorLocation = (Point) authRippleController.facePropertyRepository.sensorLocation.$$delegate_0.getValue();
        Point point = authRippleController.fingerprintSensorLocation;
        if (point != null) {
            ((AuthRippleView) authRippleController.mView).setFingerprintSensorLocation(point, authRippleController.udfpsRadius);
            AuthRippleView authRippleView = (AuthRippleView) authRippleController.mView;
            boolean zIsDozing = authRippleController.statusBarStateController.isDozing();
            Animator animator = authRippleView.unlockedRippleAnimator;
            if (animator == null || !animator.isRunning()) {
                Animator animator2 = authRippleView.dwellPulseOutAnimator;
                if (animator2 == null || !animator2.isRunning()) {
                    if (zIsDozing) {
                        authRippleView.dwellShader.setColor(-1);
                    } else {
                        authRippleView.dwellShader.setColor(authRippleView.lockScreenColorVal);
                    }
                    DwellRippleShader dwellRippleShader = authRippleView.dwellShader;
                    dwellRippleShader.setColor(ColorUtils.setAlphaComponent(dwellRippleShader.color, 255));
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.8f);
                    valueAnimatorOfFloat.setInterpolator(Interpolators.LINEAR);
                    valueAnimatorOfFloat.setDuration(authRippleView.dwellPulseDuration);
                    AuthRippleView$fadeDwellRipple$1$1 authRippleView$fadeDwellRipple$1$1 = new AuthRippleView$fadeDwellRipple$1$1(3);
                    authRippleView$fadeDwellRipple$1$1.this$0 = authRippleView;
                    VarHandle.storeStoreFence();
                    valueAnimatorOfFloat.addUpdateListener(authRippleView$fadeDwellRipple$1$1);
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.8f, 1.0f);
                    valueAnimatorOfFloat2.setInterpolator(Interpolators.LINEAR_OUT_SLOW_IN);
                    valueAnimatorOfFloat2.setDuration(authRippleView.dwellExpandDuration);
                    AuthRippleView$fadeDwellRipple$1$1 authRippleView$fadeDwellRipple$1$12 = new AuthRippleView$fadeDwellRipple$1$1(4);
                    authRippleView$fadeDwellRipple$1$12.this$0 = authRippleView;
                    VarHandle.storeStoreFence();
                    valueAnimatorOfFloat2.addUpdateListener(authRippleView$fadeDwellRipple$1$12);
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
                    animatorSet.addListener(new AuthRippleView$fadeDwellRipple$1$2(authRippleView, 2));
                    animatorSet.start();
                    authRippleView.dwellPulseOutAnimator = animatorSet;
                }
            }
        }
    }

    public static final void access$showUnlockRippleInternal(AuthRippleController authRippleController, BiometricSourceType biometricSourceType) {
        KeyguardLogger keyguardLogger = authRippleController.logger;
        boolean z = ((KeyguardStateControllerImpl) authRippleController.keyguardStateController).mShowing;
        boolean z2 = !z;
        boolean zIsUnlockingWithBiometricAllowed = authRippleController.keyguardUpdateMonitor.isUnlockingWithBiometricAllowed(biometricSourceType);
        boolean z3 = !zIsUnlockingWithBiometricAllowed;
        if (!z || !zIsUnlockingWithBiometricAllowed) {
            LogBuffer logBuffer = keyguardLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("AuthRippleController", LogLevel.DEBUG, new KeyguardLogger$$ExternalSyntheticLambda2(5), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.bool1 = z2;
            logMessageImpl.bool2 = z3;
            logBuffer.commit(logMessageObtain);
            return;
        }
        authRippleController.fingerprintSensorLocation = authRippleController.authController.mFingerprintSensorLocation;
        Point point = (Point) authRippleController.facePropertyRepository.sensorLocation.$$delegate_0.getValue();
        authRippleController.faceSensorLocation = point;
        if (biometricSourceType != BiometricSourceType.FINGERPRINT) {
            if (biometricSourceType != BiometricSourceType.FACE || point == null) {
                return;
            }
            ((AuthRippleView) authRippleController.mView).setSensorLocation(point);
            int i = point.x;
            int i2 = point.y;
            int iMax = Math.max(i, authRippleController.displayMetrics.widthPixels - i);
            int i3 = point.y;
            authRippleController.circleReveal = new CircleReveal(i, i2, Math.max(iMax, Math.max(i3, authRippleController.displayMetrics.heightPixels - i3)));
            keyguardLogger.showingUnlockRippleAt(point.x, "Face unlock ripple", point.y);
            authRippleController.showUnlockedRipple();
            return;
        }
        Point point2 = authRippleController.fingerprintSensorLocation;
        if (point2 != null) {
            ((AuthRippleView) authRippleController.mView).setFingerprintSensorLocation(point2, authRippleController.udfpsRadius);
            int i4 = point2.x;
            int i5 = point2.y;
            int iMax2 = Math.max(i4, authRippleController.displayMetrics.widthPixels - i4);
            int i6 = point2.y;
            authRippleController.circleReveal = new CircleReveal(i4, i5, Math.max(iMax2, Math.max(i6, authRippleController.displayMetrics.heightPixels - i6)));
            keyguardLogger.showingUnlockRippleAt(point2.x, "FP sensor radius: " + authRippleController.udfpsRadius, point2.y);
            authRippleController.showUnlockedRipple();
        }
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewAttached() {
        this.authController.addCallback(this.authControllerCallback);
        updateRippleColor();
        updateUdfpsDependentParams();
        UdfpsController udfpsController = this.udfpsController;
        if (udfpsController != null) {
            udfpsController.mCallbacks.add(this.udfpsControllerCallback);
        }
        this.configurationController.addCallback(this.configurationChangedListener);
        this.keyguardUpdateMonitor.registerCallback(this.keyguardUpdateMonitorCallback);
        ((KeyguardStateControllerImpl) this.keyguardStateController).addCallback(this);
        this.wakefulnessLifecycle.mObservers.add(this);
        AuthRippleController$$ExternalSyntheticLambda0 authRippleController$$ExternalSyntheticLambda0 = new AuthRippleController$$ExternalSyntheticLambda0();
        authRippleController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.commandRegistry.registerCommand("auth-ripple", authRippleController$$ExternalSyntheticLambda0);
    }

    @Override // com.android.systemui.util.ViewController
    public void onViewDetached() {
        UdfpsController udfpsController = this.udfpsController;
        if (udfpsController != null) {
            udfpsController.mCallbacks.remove(this.udfpsControllerCallback);
        }
        this.authController.removeCallback(this.authControllerCallback);
        this.keyguardUpdateMonitor.removeCallback(this.keyguardUpdateMonitorCallback);
        this.configurationController.removeCallback(this.configurationChangedListener);
        ((KeyguardStateControllerImpl) this.keyguardStateController).removeCallback(this);
        this.wakefulnessLifecycle.mObservers.remove(this);
        CommandRegistry commandRegistry = this.commandRegistry;
        synchronized (commandRegistry) {
            commandRegistry.commandMap.remove("auth-ripple");
        }
        ((NotificationShadeWindowControllerImpl) this.notificationShadeWindowController).setForcePluginOpen(this, false);
    }

    public final void showUnlockedRipple() {
        ((NotificationShadeWindowControllerImpl) this.notificationShadeWindowController).setForcePluginOpen(this, true);
        final AuthRippleView authRippleView = (AuthRippleView) this.mView;
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        Animator animator = authRippleView.unlockedRippleAnimator;
        if (animator != null) {
            animator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(800L);
        AuthRippleView$fadeDwellRipple$1$1 authRippleView$fadeDwellRipple$1$1 = new AuthRippleView$fadeDwellRipple$1$1(5);
        authRippleView$fadeDwellRipple$1$1.this$0 = authRippleView;
        VarHandle.storeStoreFence();
        valueAnimatorOfFloat.addUpdateListener(authRippleView$fadeDwellRipple$1$1);
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.biometrics.AuthRippleView$startUnlockedRipple$1$1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator2) {
                anonymousClass2.run();
                AuthRippleView authRippleView2 = authRippleView;
                authRippleView2.drawRipple = false;
                authRippleView2.setVisibility(8);
                authRippleView.unlockedRippleAnimator = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator2) {
                AuthRippleView authRippleView2 = authRippleView;
                authRippleView2.drawRipple = true;
                authRippleView2.setVisibility(0);
            }
        });
        authRippleView.unlockedRippleAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    public final void updateRippleColor() {
        AuthRippleView authRippleView = (AuthRippleView) this.mView;
        int colorAttrDefaultColor = com.android.settingslib.Utils.getColorAttrDefaultColor(R.attr.wallpaperTextColorAccent, 0, this.sysuiContext);
        authRippleView.lockScreenColorVal = colorAttrDefaultColor;
        authRippleView.rippleShader.setColorUniform("in_color", ColorUtils.setAlphaComponent(colorAttrDefaultColor, 62));
    }

    public final void updateUdfpsDependentParams() {
        UdfpsController udfpsController;
        Rect rect;
        AuthController authController = this.authController;
        List list = authController.mUdfpsProps;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.udfpsController = (UdfpsController) this.udfpsControllerProvider.get();
        this.udfpsRadius = (authController.mUdfpsController == null || (rect = authController.mUdfpsBounds) == null) ? -1.0f : rect.height() / 2.0f;
        if (!((AuthRippleView) this.mView).isAttachedToWindow() || (udfpsController = this.udfpsController) == null) {
            return;
        }
        udfpsController.mCallbacks.add(this.udfpsControllerCallback);
    }

    public static /* synthetic */ void getStartLightRevealScrimOnKeyguardFadingAway$frameworks__base__packages__SystemUI__android_common__SystemUI_core$annotations() {
    }

    @Override // com.android.systemui.statusbar.policy.KeyguardStateController.Callback
    public final void onKeyguardFadingAwayChanged() {
    }

    @Override // com.android.systemui.keyguard.WakefulnessLifecycle.Observer
    public final void onStartedGoingToSleep() {
    }
}
