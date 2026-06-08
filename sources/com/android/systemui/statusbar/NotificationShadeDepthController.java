package com.android.systemui.statusbar;

import android.animation.Animator;
import android.app.ActivityManager;
import android.os.SystemClock;
import android.os.Trace;
import android.util.IndentingPrintWriter;
import android.util.Log;
import android.util.MathUtils;
import android.view.Choreographer;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.android.app.tracing.TrackGroupUtils;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.systemui.DisplayCutoutBaseView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.animation.ShadeInterpolation;
import com.android.systemui.display.data.repository.FocusedDisplayRepository;
import com.android.systemui.display.data.repository.FocusedDisplayRepositoryImpl;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.navigationbar.views.NavigationBar;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.NotificationShadeWindowControllerImpl;
import com.android.systemui.shade.NotificationShadeWindowState;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.ShadeExpansionChangeEvent;
import com.android.systemui.shade.ShadeExpansionListener;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.phone.BiometricUnlockController;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.wallpapers.domain.interactor.WallpaperInteractor;
import com.android.systemui.window.data.repository.WindowRootViewBlurRepositoryImpl;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import com.android.wm.shell.shared.handles.RegionSamplingHelper;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationShadeDepthController implements ShadeExpansionListener, Dumpable {
    public boolean appLaunchTransitionIsInProgress;
    public final NotificationShadeDepthController$updateBlurCallback$1 applyZoomOutForFrame;
    public final BiometricUnlockController biometricUnlockController;
    public final BlurUtils blurUtils;
    public boolean blursDisabledForAppLaunch;
    public boolean blursDisabledForUnlock;
    public final DepthAnimation brightnessMirrorSpring;
    public final Choreographer choreographer;
    public final DozeParameters dozeParameters;
    public final FocusedDisplayRepository focusedDisplayRepository;
    public boolean isBlurred;
    public boolean isOpen;
    public Animator keyguardAnimator;
    public final KeyguardInteractor keyguardInteractor;
    public final KeyguardStateController keyguardStateController;
    public int lastAppliedBlur;
    public final NotificationShadeWindowController notificationShadeWindowController;
    public float panelPullDownMinFraction;
    public float prevDozeAmount;
    public int prevShadeDirection;
    public float prevShadeVelocity;
    public boolean prevTracking;
    public float qsPanelExpansion;
    public NotificationShadeWindowView root;
    public boolean scrimsVisible;
    public final DepthAnimation shadeAnimation;
    public final Lazy shadeDisplaysRepository;
    public float shadeExpansion;
    public final ShadeModeInteractorImpl shadeModeInteractor;
    public final StatusBarStateController statusBarStateController;
    public float transitionToFullShadeProgress;
    public final NotificationShadeDepthController$updateBlurCallback$1 updateBlurCallback;
    public boolean updateScheduled;
    public float wakeAndUnlockBlurRadius;
    public final WallpaperInteractor wallpaperInteractor;
    public boolean wallpaperSupportsAmbientMode;
    public final WindowRootViewBlurInteractor windowRootViewBlurInteractor;
    public float zoomOutCalculatedFromShadeRadius;
    public boolean isClosed = true;
    public final List listeners = new ArrayList();
    public long prevTimestamp = -1;
    public boolean isHomeFocused = true;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.NotificationShadeDepthController$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Consumer {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ NotificationShadeDepthController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    Integer num = (Integer) obj;
                    NotificationShadeDepthController notificationShadeDepthController = this.this$0;
                    boolean z = num != null && num.intValue() == 2;
                    if (notificationShadeDepthController.scrimsVisible != z) {
                        notificationShadeDepthController.scrimsVisible = z;
                        notificationShadeDepthController.scheduleUpdate();
                        break;
                    }
                    break;
                default:
                    Integer num2 = (Integer) obj;
                    NotificationShadeDepthController notificationShadeDepthController2 = this.this$0;
                    if (!notificationShadeDepthController2.updateScheduled) {
                        notificationShadeDepthController2.scheduleUpdate();
                    } else {
                        Trace.traceCounter(4096L, TrackGroupUtils.trackGroup("shade", "shade_blur_radius"), num2.intValue());
                        NotificationShadeDepthController notificationShadeDepthController3 = this.this$0;
                        notificationShadeDepthController3.updateScheduled = false;
                        NotificationShadeDepthController.access$onBlurApplied(notificationShadeDepthController3, num2.intValue(), this.this$0.zoomOutCalculatedFromShadeRadius);
                    }
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.NotificationShadeDepthController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.NotificationShadeDepthController$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ NotificationShadeDepthController this$0;

            public /* synthetic */ AnonymousClass1(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                float fLerp;
                switch (this.$r8$classId) {
                    case 0:
                        ActivityManager.RunningTaskInfo runningTaskInfo = (ActivityManager.RunningTaskInfo) obj;
                        if (runningTaskInfo != null && runningTaskInfo.displayId == 0) {
                            this.this$0.isHomeFocused = runningTaskInfo.getActivityType() == 2;
                        }
                        break;
                    case 1:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        NotificationShadeDepthController notificationShadeDepthController = this.this$0;
                        notificationShadeDepthController.wallpaperSupportsAmbientMode = zBooleanValue;
                        BlurUtils blurUtils = notificationShadeDepthController.blurUtils;
                        float f = notificationShadeDepthController.prevDozeAmount;
                        float fLerp2 = 0.0f;
                        if (!zBooleanValue) {
                            fLerp = 0.0f;
                        } else if (f == 0.0f) {
                            blurUtils.getClass();
                            fLerp = 0.0f;
                        } else {
                            fLerp = MathUtils.lerp(blurUtils.minBlurRadius, blurUtils.maxBlurRadius / 2, f);
                        }
                        if (fLerp == notificationShadeDepthController.wakeAndUnlockBlurRadius) {
                            float f2 = notificationShadeDepthController.prevDozeAmount;
                            if (notificationShadeDepthController.wallpaperSupportsAmbientMode) {
                                if (f2 == 0.0f) {
                                    blurUtils.getClass();
                                } else {
                                    fLerp2 = MathUtils.lerp(blurUtils.minBlurRadius, blurUtils.maxBlurRadius / 2, f2);
                                }
                            }
                            notificationShadeDepthController.setWakeAndUnlockBlurRadius(fLerp2);
                        }
                        break;
                    default:
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        NotificationShadeDepthController notificationShadeDepthController2 = this.this$0;
                        if (zBooleanValue2) {
                            notificationShadeDepthController2.scheduleUpdate();
                        } else {
                            notificationShadeDepthController2.updateScheduled = false;
                            NotificationShadeDepthController.access$onBlurApplied(notificationShadeDepthController2, 0, 0.0f);
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationShadeDepthController.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NotificationShadeDepthController notificationShadeDepthController = NotificationShadeDepthController.this;
                ReadonlyStateFlow readonlyStateFlow = ((FocusedDisplayRepositoryImpl) notificationShadeDepthController.focusedDisplayRepository).globallyFocusedTask;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                anonymousClass1.this$0 = notificationShadeDepthController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (readonlyStateFlow.$$delegate_0.collect(anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.NotificationShadeDepthController$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return NotificationShadeDepthController.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NotificationShadeDepthController notificationShadeDepthController = NotificationShadeDepthController.this;
                Flow flow = notificationShadeDepthController.wallpaperInteractor.wallpaperSupportsAmbientMode;
                AnonymousClass2.AnonymousClass1 anonymousClass1 = new AnonymousClass2.AnonymousClass1(i2);
                anonymousClass1.this$0 = notificationShadeDepthController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(anonymousClass1, this) == coroutineSingletons) {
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
    public final class DepthAnimation {
        public int pendingRadius = -1;
        public float radius;
        public final SpringAnimation springAnimation;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.NotificationShadeDepthController$DepthAnimation$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements DynamicAnimation.OnAnimationEndListener {
            public /* synthetic */ DepthAnimation this$0;

            @Override // androidx.dynamicanimation.animation.DynamicAnimation.OnAnimationEndListener
            public final void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2) {
                this.this$0.pendingRadius = -1;
            }
        }

        public DepthAnimation() {
            NotificationShadeDepthController$DepthAnimation$springAnimation$1 notificationShadeDepthController$DepthAnimation$springAnimation$1 = new NotificationShadeDepthController$DepthAnimation$springAnimation$1();
            notificationShadeDepthController$DepthAnimation$springAnimation$1.this$0 = this;
            notificationShadeDepthController$DepthAnimation$springAnimation$1.this$1 = NotificationShadeDepthController.this;
            VarHandle.storeStoreFence();
            SpringAnimation springAnimation = new SpringAnimation(this, notificationShadeDepthController$DepthAnimation$springAnimation$1);
            this.springAnimation = springAnimation;
            SpringForce springForce = new SpringForce(0.0f);
            springAnimation.mSpring = springForce;
            springForce.setDampingRatio(1.0f);
            springAnimation.mSpring.setStiffness(10000.0f);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            springAnimation.addEndListener(anonymousClass1);
        }
    }

    public NotificationShadeDepthController(StatusBarStateController statusBarStateController, BlurUtils blurUtils, BiometricUnlockController biometricUnlockController, KeyguardStateController keyguardStateController, KeyguardInteractor keyguardInteractor, Choreographer choreographer, WallpaperInteractor wallpaperInteractor, NotificationShadeWindowController notificationShadeWindowController, DozeParameters dozeParameters, ShadeModeInteractorImpl shadeModeInteractorImpl, WindowRootViewBlurInteractor windowRootViewBlurInteractor, Lazy lazy, FocusedDisplayRepository focusedDisplayRepository, CoroutineScope coroutineScope, Optional optional, DumpManager dumpManager) {
        this.statusBarStateController = statusBarStateController;
        this.blurUtils = blurUtils;
        this.biometricUnlockController = biometricUnlockController;
        this.keyguardStateController = keyguardStateController;
        this.keyguardInteractor = keyguardInteractor;
        this.choreographer = choreographer;
        this.wallpaperInteractor = wallpaperInteractor;
        this.notificationShadeWindowController = notificationShadeWindowController;
        this.dozeParameters = dozeParameters;
        this.shadeModeInteractor = shadeModeInteractorImpl;
        this.windowRootViewBlurInteractor = windowRootViewBlurInteractor;
        this.shadeDisplaysRepository = lazy;
        this.focusedDisplayRepository = focusedDisplayRepository;
        int i = 1;
        blurUtils.getClass();
        DepthAnimation depthAnimation = new DepthAnimation();
        this.shadeAnimation = depthAnimation;
        DepthAnimation depthAnimation2 = new DepthAnimation();
        this.brightnessMirrorSpring = depthAnimation2;
        int i2 = 0;
        NotificationShadeDepthController$updateBlurCallback$1 notificationShadeDepthController$updateBlurCallback$1 = new NotificationShadeDepthController$updateBlurCallback$1(i2);
        notificationShadeDepthController$updateBlurCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateBlurCallback = notificationShadeDepthController$updateBlurCallback$1;
        NotificationShadeDepthController$updateBlurCallback$1 notificationShadeDepthController$updateBlurCallback$12 = new NotificationShadeDepthController$updateBlurCallback$1(i);
        notificationShadeDepthController$updateBlurCallback$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.applyZoomOutForFrame = notificationShadeDepthController$updateBlurCallback$12;
        NotificationShadeDepthController$keyguardStateCallback$1 notificationShadeDepthController$keyguardStateCallback$1 = new NotificationShadeDepthController$keyguardStateCallback$1();
        notificationShadeDepthController$keyguardStateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        NotificationShadeDepthController$statusBarStateCallback$1 notificationShadeDepthController$statusBarStateCallback$1 = new NotificationShadeDepthController$statusBarStateCallback$1();
        notificationShadeDepthController$statusBarStateCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        dumpManager.registerCriticalDumpable(NotificationShadeDepthController.class.getName(), this);
        ((KeyguardStateControllerImpl) keyguardStateController).addCallback(notificationShadeDepthController$keyguardStateCallback$1);
        statusBarStateController.addCallback(notificationShadeDepthController$statusBarStateCallback$1);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i2);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) notificationShadeWindowController;
        if (notificationShadeWindowControllerImpl.mScrimsVisibilityListener != anonymousClass1) {
            notificationShadeWindowControllerImpl.mScrimsVisibilityListener = anonymousClass1;
        }
        SpringAnimation springAnimation = depthAnimation.springAnimation;
        springAnimation.mSpring.setStiffness(200.0f);
        springAnimation.mSpring.setDampingRatio(1.0f);
        SpringAnimation springAnimation2 = depthAnimation2.springAnimation;
        springAnimation2.mSpring.setStiffness(200.0f);
        springAnimation2.mSpring.setDampingRatio(1.0f);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(null), 3);
        BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(null), 3);
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(i);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        windowRootViewBlurInteractor.repository.blurAppliedListener = anonymousClass12;
        BuildersKt.launch$default(coroutineScope, null, null, new NotificationShadeDepthController$initBlurListeners$2(this, null), 3);
    }

    public static final void access$onBlurApplied(NotificationShadeDepthController notificationShadeDepthController, int i, float f) {
        notificationShadeDepthController.lastAppliedBlur = i;
        notificationShadeDepthController.onZoomOutChanged(f);
        for (NavigationBar.AnonymousClass6 anonymousClass6 : notificationShadeDepthController.listeners) {
            anonymousClass6.getClass();
            boolean z = i != 0;
            if (z != anonymousClass6.mHasBlurs) {
                anonymousClass6.mHasBlurs = z;
                RegionSamplingHelper regionSamplingHelper = anonymousClass6.this$0.mRegionSamplingHelper;
                regionSamplingHelper.mWindowHasBlurs = z;
                regionSamplingHelper.updateSamplingListener();
            }
        }
        NotificationShadeWindowControllerImpl notificationShadeWindowControllerImpl = (NotificationShadeWindowControllerImpl) notificationShadeDepthController.notificationShadeWindowController;
        NotificationShadeWindowState notificationShadeWindowState = notificationShadeWindowControllerImpl.mCurrentState;
        if (notificationShadeWindowState.backgroundBlurRadius == i) {
            return;
        }
        notificationShadeWindowState.backgroundBlurRadius = i;
        notificationShadeWindowControllerImpl.apply(notificationShadeWindowState);
    }

    public final void animateBlur(float f, boolean z) {
        this.isBlurred = z;
        float f2 = (z && shouldApplyShadeBlur()) ? 1.0f : 0.0f;
        DepthAnimation depthAnimation = this.shadeAnimation;
        depthAnimation.springAnimation.mVelocity = f;
        int iBlurRadiusOfRatio = (int) this.blurUtils.blurRadiusOfRatio(f2);
        if (depthAnimation.pendingRadius == iBlurRadiusOfRatio) {
            return;
        }
        depthAnimation.pendingRadius = iBlurRadiusOfRatio;
        depthAnimation.springAnimation.animateToFinalPosition(iBlurRadiusOfRatio);
    }

    public final Pair computeBlurAndZoomOut() {
        float map;
        float f = this.shadeAnimation.radius;
        BlurUtils blurUtils = this.blurUtils;
        float f2 = blurUtils.minBlurRadius;
        float f3 = blurUtils.maxBlurRadius;
        float fMax = Math.max(Math.max(Math.max((MathUtils.constrain(f, f2, f3) * 0.19999999f) + (blurUtils.blurRadiusOfRatio(ShadeInterpolation.getNotificationScrimAlpha(shouldApplyShadeBlur() ? this.shadeExpansion : 0.0f)) * 0.8f), blurUtils.blurRadiusOfRatio(ShadeInterpolation.getNotificationScrimAlpha(this.qsPanelExpansion) * this.shadeExpansion)), blurUtils.blurRadiusOfRatio(this.transitionToFullShadeProgress)), this.wakeAndUnlockBlurRadius);
        if (this.blursDisabledForAppLaunch || this.appLaunchTransitionIsInProgress || this.blursDisabledForUnlock) {
            fMax = 0.0f;
        }
        float f4 = 1;
        DepthAnimation depthAnimation = this.brightnessMirrorSpring;
        BlurUtils blurUtils2 = NotificationShadeDepthController.this.blurUtils;
        float f5 = depthAnimation.radius;
        if (f5 == 0.0f) {
            blurUtils2.getClass();
            map = 0.0f;
        } else {
            map = MathUtils.map(blurUtils2.minBlurRadius, blurUtils2.maxBlurRadius, 0.0f, 1.0f, f5);
        }
        float f6 = (f4 - map) * fMax;
        int i = (int) f6;
        if ((!ShadeWindowGoesAround.FLAG.isTrue() || ((Number) ((ShadeDisplaysRepositoryImpl) this.shadeDisplaysRepository.get()).displayId.getValue()).intValue() == 0) && f6 != this.wakeAndUnlockBlurRadius && !this.shadeModeInteractor.isSplitShade() && !this.scrimsVisible) {
            fSaturate = MathUtils.saturate(f6 != 0.0f ? MathUtils.map(blurUtils.minBlurRadius, f3, 0.0f, 1.0f, f6) : 0.0f);
        }
        if (!blurUtils.supportsBlursOnWindows()) {
            i = 0;
        }
        return new Pair(Integer.valueOf(i), Float.valueOf(fSaturate));
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriter = new IndentingPrintWriter(printWriter, "  ");
        indentingPrintWriter.println("StatusBarWindowBlurController:");
        indentingPrintWriter.increaseIndent();
        indentingPrintWriter.println("shadeExpansion: " + this.shadeExpansion);
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("shouldApplyShadeBlur: ", shouldApplyShadeBlur(), indentingPrintWriter);
        indentingPrintWriter.println("shadeAnimation: " + this.shadeAnimation.radius);
        indentingPrintWriter.println("brightnessMirrorRadius: " + this.brightnessMirrorSpring.radius);
        indentingPrintWriter.println("wakeAndUnlockBlurRadius: " + this.wakeAndUnlockBlurRadius);
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("blursDisabledForAppLaunch: ", this.blursDisabledForAppLaunch, indentingPrintWriter);
        DisplayCutoutBaseView$$ExternalSyntheticOutline0.m("appLaunchTransitionIsInProgress: ", this.appLaunchTransitionIsInProgress, indentingPrintWriter);
        indentingPrintWriter.println("qsPanelExpansion: " + this.qsPanelExpansion);
        indentingPrintWriter.println("transitionToFullShadeProgress: " + this.transitionToFullShadeProgress);
        indentingPrintWriter.println("lastAppliedBlur: " + this.lastAppliedBlur);
    }

    @Override // com.android.systemui.shade.ShadeExpansionListener
    public final void onPanelExpansionChanged(ShadeExpansionChangeEvent shadeExpansionChangeEvent) {
        float f = shadeExpansionChangeEvent.fraction;
        boolean z = shadeExpansionChangeEvent.tracking;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        float f2 = this.panelPullDownMinFraction;
        float fConstrain = 1.0f;
        float fSaturate = MathUtils.saturate((f - f2) / (1.0f - f2));
        if (this.shadeExpansion == fSaturate && this.prevTracking == z) {
            this.prevTimestamp = jElapsedRealtimeNanos;
            return;
        }
        if (this.prevTimestamp < 0) {
            this.prevTimestamp = jElapsedRealtimeNanos;
        } else {
            fConstrain = MathUtils.constrain((float) ((jElapsedRealtimeNanos - r5) / 1.0E9d), 1.0E-5f, 1.0f);
        }
        float f3 = fSaturate - this.shadeExpansion;
        int iSignum = (int) Math.signum(f3);
        float fConstrain2 = MathUtils.constrain((f3 * 100.0f) / fConstrain, -3000.0f, 3000.0f);
        if (fSaturate == 0.0f && this.appLaunchTransitionIsInProgress && !this.blursDisabledForAppLaunch) {
            Log.d("DepthController", "appLaunchTransitionIsInProgress is now false from shade expansion event");
            this.appLaunchTransitionIsInProgress = false;
        }
        updateShadeAnimationBlur(z, fSaturate, fConstrain2, iSignum);
        this.prevShadeDirection = iSignum;
        this.prevShadeVelocity = fConstrain2;
        this.shadeExpansion = fSaturate;
        this.prevTracking = z;
        this.prevTimestamp = jElapsedRealtimeNanos;
        scheduleUpdate();
    }

    public final void onZoomOutChanged(float f) {
        Trace.traceCounter(4096L, TrackGroupUtils.trackGroup("shade", "zoom_out"), (int) (100 * f));
        ClockEventController$$ExternalSyntheticOutline0.m(f, this.keyguardInteractor.repository.zoomOut, (Object) null);
    }

    public final void scheduleUpdate() {
        Pair pairComputeBlurAndZoomOut = computeBlurAndZoomOut();
        int iIntValue = ((Number) pairComputeBlurAndZoomOut.component1()).intValue();
        float fFloatValue = ((Number) pairComputeBlurAndZoomOut.component2()).floatValue();
        this.zoomOutCalculatedFromShadeRadius = fFloatValue;
        WindowRootViewBlurInteractor windowRootViewBlurInteractor = this.windowRootViewBlurInteractor;
        if (windowRootViewBlurInteractor.isBlurredWallpaperSupported) {
            boolean z = true;
            if (!((Boolean) windowRootViewBlurInteractor.isBlurCurrentlySupported.getValue()).booleanValue()) {
                if (this.updateScheduled) {
                    return;
                }
                this.updateScheduled = true;
                this.choreographer.postFrameCallback(this.applyZoomOutForFrame);
                return;
            }
            float fZoomOutAsScale = zoomOutAsScale(fFloatValue);
            WindowRootViewBlurRepositoryImpl windowRootViewBlurRepositoryImpl = windowRootViewBlurInteractor.repository;
            if (((Boolean) windowRootViewBlurInteractor.isPrimaryBouncerVisible.$$delegate_0.getValue()).booleanValue() || ((Boolean) windowRootViewBlurInteractor.communalInteractor.isCommunalBlurring.$$delegate_0.getValue()).booleanValue()) {
                z = false;
            } else {
                ClockEventController$$ExternalSyntheticOutline0.m(iIntValue, windowRootViewBlurRepositoryImpl.blurRequestedByShade, (Object) null);
                ClockEventController$$ExternalSyntheticOutline0.m(fZoomOutAsScale, windowRootViewBlurRepositoryImpl.scaleRequestedByShade, (Object) null);
            }
            this.updateScheduled = z;
        }
    }

    public final void setBlursDisabledForAppLaunch(boolean z) {
        if (this.blursDisabledForAppLaunch == z) {
            return;
        }
        if (z) {
            this.appLaunchTransitionIsInProgress = true;
        } else if (this.shadeExpansion == 0.0f) {
            this.appLaunchTransitionIsInProgress = false;
        }
        this.blursDisabledForAppLaunch = z;
        scheduleUpdate();
        float f = this.shadeExpansion;
        DepthAnimation depthAnimation = this.shadeAnimation;
        if (!(f == 0.0f && depthAnimation.radius == 0.0f) && z) {
            SpringAnimation springAnimation = depthAnimation.springAnimation;
            if (depthAnimation.pendingRadius == 0) {
                return;
            }
            depthAnimation.pendingRadius = 0;
            springAnimation.cancel();
            float f2 = 0;
            springAnimation.mValue = f2;
            springAnimation.mStartValueIsSet = true;
            springAnimation.animateToFinalPosition(f2);
        }
    }

    public final void setBrightnessMirrorVisible(boolean z) {
        int iBlurRadiusOfRatio = z ? (int) this.blurUtils.blurRadiusOfRatio(1.0f) : 0;
        DepthAnimation depthAnimation = this.brightnessMirrorSpring;
        if (depthAnimation.pendingRadius == iBlurRadiusOfRatio) {
            return;
        }
        depthAnimation.pendingRadius = iBlurRadiusOfRatio;
        depthAnimation.springAnimation.animateToFinalPosition(iBlurRadiusOfRatio);
    }

    public final void setWakeAndUnlockBlurRadius(float f) {
        if (this.wakeAndUnlockBlurRadius == f) {
            return;
        }
        this.wakeAndUnlockBlurRadius = f;
        scheduleUpdate();
    }

    public final boolean shouldApplyShadeBlur() {
        int state = this.statusBarStateController.getState();
        return (state == 0 || state == 2) && !((KeyguardStateControllerImpl) this.keyguardStateController).mKeyguardFadingAway;
    }

    public final void updateShadeAnimationBlur(boolean z, float f, float f2, int i) {
        if (!shouldApplyShadeBlur()) {
            animateBlur(0.0f, false);
            this.isClosed = true;
            this.isOpen = false;
            return;
        }
        if (f <= 0.0f) {
            if (this.isClosed) {
                return;
            }
            this.isClosed = true;
            if (this.isBlurred) {
                animateBlur(f2, false);
                return;
            }
            return;
        }
        if (this.isClosed) {
            animateBlur(f2, true);
            this.isClosed = false;
        }
        if (z && !this.isBlurred) {
            animateBlur(0.0f, true);
        }
        if (!z && i < 0 && this.isBlurred) {
            animateBlur(f2, false);
        }
        if (f != 1.0f) {
            this.isOpen = false;
        } else {
            if (this.isOpen) {
                return;
            }
            this.isOpen = true;
            if (this.isBlurred) {
                return;
            }
            animateBlur(f2, true);
        }
    }

    public final float zoomOutAsScale(float f) {
        return 1.0f - (f * (this.isHomeFocused ? 0.05f : 0.025f));
    }

    public static /* synthetic */ void getBrightnessMirrorSpring$annotations() {
    }

    public static /* synthetic */ void getShadeExpansion$annotations() {
    }

    public static /* synthetic */ void getUpdateBlurCallback$annotations() {
    }

    public static /* synthetic */ void getWallpaperSupportsAmbientMode$annotations() {
    }
}
