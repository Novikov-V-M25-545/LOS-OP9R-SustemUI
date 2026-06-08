package com.android.systemui.biometrics.ui.binder;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.KeyguardActiveUnlockModel$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.biometrics.domain.interactor.BiometricStatusInteractorImpl;
import com.android.systemui.biometrics.domain.interactor.SideFpsSensorInteractor;
import com.android.systemui.biometrics.domain.interactor.SideFpsSensorInteractor$special$$inlined$map$2;
import com.android.systemui.biometrics.shared.model.AuthenticationReason;
import com.android.systemui.biometrics.ui.viewmodel.SideFpsOverlayViewModel;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractorImpl;
import com.android.systemui.keyguard.domain.interactor.DeviceEntrySideFpsOverlayInteractor;
import com.android.systemui.keyguard.ui.viewmodel.SideFpsProgressBarViewModel;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SideFpsOverlayViewBinder implements CoreStartable {
    public final Context applicationContext;
    public final CoroutineScope applicationScope;
    public final Lazy biometricStatusInteractor;
    public final Lazy deviceEntrySideFpsOverlayInteractor;
    public final Lazy displayStateInteractor;
    public final Lazy layoutInflater;
    public View overlayView;
    public final SideFpsOverlayViewBinder$pauseDelegate$1 pauseDelegate;
    public final Lazy powerInteractor;
    public final SideFpsOverlayViewBinder$pauseDelegate$1 resumeDelegate;
    public final Lazy sfpsSensorInteractor;
    public final Lazy sideFpsProgressBarViewModel;
    public final Lazy windowManager;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C00701 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ Object this$0;

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$start$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class C00711 extends SuspendLambda implements Function6 {
                /* synthetic */ Object L$0;
                /* synthetic */ boolean Z$0;
                /* synthetic */ boolean Z$1;
                /* synthetic */ boolean Z$2;
                /* synthetic */ boolean Z$3;
                int label;
                final /* synthetic */ SideFpsOverlayViewBinder this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C00711(SideFpsOverlayViewBinder sideFpsOverlayViewBinder, Continuation continuation) {
                    super(6, continuation);
                    this.this$0 = sideFpsOverlayViewBinder;
                }

                @Override // kotlin.jvm.functions.Function6
                public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                    boolean zBooleanValue3 = ((Boolean) obj4).booleanValue();
                    boolean zBooleanValue4 = ((Boolean) obj5).booleanValue();
                    C00711 c00711 = new C00711(this.this$0, (Continuation) obj6);
                    c00711.L$0 = (AuthenticationReason) obj;
                    c00711.Z$0 = zBooleanValue;
                    c00711.Z$1 = zBooleanValue2;
                    c00711.Z$2 = zBooleanValue3;
                    c00711.Z$3 = zBooleanValue4;
                    Unit unit = Unit.INSTANCE;
                    c00711.invokeSuspend(unit);
                    return unit;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    AuthenticationReason authenticationReason = (AuthenticationReason) this.L$0;
                    boolean z = this.Z$0;
                    boolean z2 = this.Z$1;
                    boolean z3 = this.Z$2;
                    boolean z4 = this.Z$3;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    StringBuilder sb = new StringBuilder("systemServerAuthReason = ");
                    sb.append(authenticationReason);
                    sb.append(", showIndicatorForDeviceEntry = ");
                    sb.append(z);
                    KeyguardActiveUnlockModel$$ExternalSyntheticOutline0.m(", progressBarIsVisible = ", ", isInRearDisplayMode = ", sb, z2, z3);
                    sb.append(" isAsleep = ");
                    sb.append(z4);
                    Log.d("SideFpsOverlayViewBinder", sb.toString());
                    if (z3 || z2) {
                        SideFpsOverlayViewBinder.access$hide(this.this$0);
                    } else if (Intrinsics.areEqual(authenticationReason, AuthenticationReason.NotRunning.INSTANCE)) {
                        if (!z) {
                            SideFpsOverlayViewBinder.access$hide(this.this$0);
                        } else if (z4) {
                            Log.e("SideFpsOverlayViewBinder", "requesting SideFpsIndicator for DeviceEntry while asleep.");
                            SideFpsOverlayViewBinder.access$hide(this.this$0);
                        } else {
                            SideFpsOverlayViewBinder.access$show(this.this$0);
                        }
                    } else if (z4) {
                        Log.e("SideFpsOverlayViewBinder", "requesting SideFpsIndicator for " + authenticationReason + " while asleep.");
                        SideFpsOverlayViewBinder.access$hide(this.this$0);
                    } else {
                        SideFpsOverlayViewBinder.access$show(this.this$0);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$start$1$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class AnonymousClass2 implements FlowCollector {
                public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                    return Unit.INSTANCE;
                }
            }

            public /* synthetic */ C00701(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object objCollect;
                int i = this.$r8$classId;
                Unit unit = Unit.INSTANCE;
                switch (i) {
                    case 0:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        SideFpsOverlayViewBinder sideFpsOverlayViewBinder = (SideFpsOverlayViewBinder) this.this$0;
                        return (zBooleanValue && (objCollect = FlowKt.combine(((BiometricStatusInteractorImpl) sideFpsOverlayViewBinder.biometricStatusInteractor.get()).sfpsAuthenticationReason, ((DeviceEntrySideFpsOverlayInteractor) sideFpsOverlayViewBinder.deviceEntrySideFpsOverlayInteractor.get()).showIndicatorForDeviceEntry, ((SideFpsProgressBarViewModel) sideFpsOverlayViewBinder.sideFpsProgressBarViewModel.get()).isVisible, ((DisplayStateInteractorImpl) ((DisplayStateInteractor) sideFpsOverlayViewBinder.displayStateInteractor.get())).isInRearDisplayMode, ((PowerInteractor) sideFpsOverlayViewBinder.powerInteractor.get()).isAsleep, new C00711(sideFpsOverlayViewBinder, null)).collect(AnonymousClass2.INSTANCE, continuation)) == CoroutineSingletons.COROUTINE_SUSPENDED) ? objCollect : unit;
                    default:
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.this$0;
                        SideFpsOverlayViewBinderKt$addOverlayDynamicColor$1 sideFpsOverlayViewBinderKt$addOverlayDynamicColor$1 = new SideFpsOverlayViewBinderKt$addOverlayDynamicColor$1();
                        sideFpsOverlayViewBinderKt$addOverlayDynamicColor$1.$colorCallbacks = (List) obj;
                        sideFpsOverlayViewBinderKt$addOverlayDynamicColor$1.$this_addOverlayDynamicColor = lottieAnimationView;
                        VarHandle.storeStoreFence();
                        lottieAnimationView.addLottieOnCompositionLoadedListener(sideFpsOverlayViewBinderKt$addOverlayDynamicColor$1);
                        return unit;
                }
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SideFpsOverlayViewBinder.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SideFpsSensorInteractor$special$$inlined$map$2 sideFpsSensorInteractor$special$$inlined$map$2 = ((SideFpsSensorInteractor) SideFpsOverlayViewBinder.this.sfpsSensorInteractor.get()).isAvailable;
                SideFpsOverlayViewBinder sideFpsOverlayViewBinder = SideFpsOverlayViewBinder.this;
                C00701 c00701 = new C00701(0);
                c00701.this$0 = sideFpsOverlayViewBinder;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (sideFpsSensorInteractor$special$$inlined$map$2.collect(c00701, this) == coroutineSingletons) {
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

    /* JADX WARN: Type inference failed for: r1v1, types: [com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$pauseDelegate$1] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$pauseDelegate$1] */
    public SideFpsOverlayViewBinder(CoroutineScope coroutineScope, Context context, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, Lazy lazy5, Lazy lazy6, Lazy lazy7, Lazy lazy8) {
        this.applicationScope = coroutineScope;
        this.applicationContext = context;
        this.biometricStatusInteractor = lazy;
        this.displayStateInteractor = lazy2;
        this.deviceEntrySideFpsOverlayInteractor = lazy3;
        this.layoutInflater = lazy4;
        this.sideFpsProgressBarViewModel = lazy5;
        this.sfpsSensorInteractor = lazy6;
        this.windowManager = lazy7;
        this.powerInteractor = lazy8;
        final int i = 0;
        this.pauseDelegate = new AccessibilityDelegateCompat() { // from class: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$pauseDelegate$1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                switch (i) {
                    case 0:
                        if (accessibilityEvent.getEventType() != 32) {
                            break;
                        }
                        break;
                    default:
                        if (accessibilityEvent.getEventType() != 32) {
                            break;
                        }
                        break;
                }
                return this.mOriginalDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                switch (i) {
                    case 0:
                        this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.mInfo);
                        accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, view.getContext().getString(R.string.pause_animation)));
                        break;
                    default:
                        this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.mInfo);
                        accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, view.getContext().getString(R.string.resume_animation)));
                        break;
                }
            }
        };
        final int i2 = 1;
        this.resumeDelegate = new AccessibilityDelegateCompat() { // from class: com.android.systemui.biometrics.ui.binder.SideFpsOverlayViewBinder$pauseDelegate$1
            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
                switch (i2) {
                    case 0:
                        if (accessibilityEvent.getEventType() != 32) {
                            break;
                        }
                        break;
                    default:
                        if (accessibilityEvent.getEventType() != 32) {
                            break;
                        }
                        break;
                }
                return this.mOriginalDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                switch (i2) {
                    case 0:
                        this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.mInfo);
                        accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, view.getContext().getString(R.string.pause_animation)));
                        break;
                    default:
                        this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.mInfo);
                        accessibilityNodeInfoCompat.addAction(new AccessibilityNodeInfoCompat.AccessibilityActionCompat(16, view.getContext().getString(R.string.resume_animation)));
                        break;
                }
            }
        };
    }

    public static final void access$hide(SideFpsOverlayViewBinder sideFpsOverlayViewBinder) {
        View view = sideFpsOverlayViewBinder.overlayView;
        if (view != null) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) view.requireViewById(R.id.sidefps_animation);
            lottieAnimationView.removeAllLottieOnCompositionLoadedListener();
            lottieAnimationView.pauseAnimation();
            Log.d("SideFpsOverlayViewBinder", "hide(): removing overlayView " + sideFpsOverlayViewBinder.overlayView + ", setting to null");
            ((WindowManager) sideFpsOverlayViewBinder.windowManager.get()).removeView(sideFpsOverlayViewBinder.overlayView);
            sideFpsOverlayViewBinder.overlayView = null;
        }
    }

    public static final void access$show(SideFpsOverlayViewBinder sideFpsOverlayViewBinder) {
        Lazy lazy = sideFpsOverlayViewBinder.windowManager;
        View view = sideFpsOverlayViewBinder.overlayView;
        if (view != null && view.isAttachedToWindow()) {
            Log.d("SideFpsOverlayViewBinder", "show(): overlayView " + sideFpsOverlayViewBinder.overlayView + " isAttachedToWindow already, ignoring show request");
            return;
        }
        sideFpsOverlayViewBinder.overlayView = ((LayoutInflater) sideFpsOverlayViewBinder.layoutInflater.get()).inflate(R.layout.sidefps_view, (ViewGroup) null, false);
        SideFpsOverlayViewModel sideFpsOverlayViewModel = new SideFpsOverlayViewModel(sideFpsOverlayViewBinder.applicationContext, (DeviceEntrySideFpsOverlayInteractor) sideFpsOverlayViewBinder.deviceEntrySideFpsOverlayInteractor.get(), (DisplayStateInteractor) sideFpsOverlayViewBinder.displayStateInteractor.get(), (SideFpsSensorInteractor) sideFpsOverlayViewBinder.sfpsSensorInteractor.get());
        View view2 = sideFpsOverlayViewBinder.overlayView;
        view2.getClass();
        RepeatWhenAttachedKt.repeatWhenAttached$default(view2, null, new SideFpsOverlayViewBinder$Companion$bind$1(view2, sideFpsOverlayViewModel, (WindowManager) lazy.get(), null), 3);
        View view3 = sideFpsOverlayViewBinder.overlayView;
        view3.getClass();
        view3.setVisibility(4);
        View view4 = sideFpsOverlayViewBinder.overlayView;
        view4.getClass();
        SideFpsOverlayViewBinder$show$1 sideFpsOverlayViewBinder$show$1 = new SideFpsOverlayViewBinder$show$1();
        sideFpsOverlayViewBinder$show$1.this$0 = sideFpsOverlayViewBinder;
        VarHandle.storeStoreFence();
        view4.setOnClickListener(sideFpsOverlayViewBinder$show$1);
        View view5 = sideFpsOverlayViewBinder.overlayView;
        view5.getClass();
        ViewCompat.setAccessibilityDelegate(view5, sideFpsOverlayViewBinder.pauseDelegate);
        Log.d("SideFpsOverlayViewBinder", "show(): adding overlayView " + sideFpsOverlayViewBinder.overlayView);
        ((WindowManager) lazy.get()).addView(sideFpsOverlayViewBinder.overlayView, SideFpsOverlayViewModel.getDefaultOverlayViewParams());
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
