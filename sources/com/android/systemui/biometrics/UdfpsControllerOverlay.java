package com.android.systemui.biometrics;

import android.graphics.Rect;
import android.hardware.fingerprint.IUdfpsOverlayControllerCallback;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.util.RotationUtils;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.biometrics.UdfpsController;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.biometrics.ui.view.UdfpsTouchOverlay;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class UdfpsControllerOverlay {
    public AccessibilityManager accessibilityManager;
    public AnonymousClass1 addViewRunnable;
    public IUdfpsOverlayControllerCallback controllerCallback;
    public WindowManager.LayoutParams coreLayoutParams;
    public UdfpsControllerOverlay$special$$inlined$map$1 currentStateUpdatedToOffAodOrDozing;
    public Lazy defaultUdfpsTouchOverlayViewModel;
    public Lazy deviceEntryUdfpsTouchOverlayViewModel;
    public LayoutInflater inflater;
    public KeyguardStateController keyguardStateController;
    public KeyguardUpdateMonitor keyguardUpdateMonitor;
    public Job listenForCurrentKeyguardState;
    public UdfpsController$UdfpsOverlayController$$ExternalSyntheticLambda6 onTouch;
    public UdfpsController.AnonymousClass3 overlayAttachStateListener;
    public UdfpsOverlayParams overlayParams;
    public UdfpsControllerOverlay$show$2$1 overlayTouchListener;
    public UdfpsTouchOverlay overlayTouchView;
    public PowerInteractor powerInteractor;
    public Lazy promptUdfpsTouchOverlayViewModel;
    public long requestId;
    public int requestReason;
    public CoroutineScope scope;
    public Rect sensorBounds;
    public UdfpsDisplayMode udfpsDisplayModeProvider;
    public UdfpsHelper udfpsHelper;
    public UdfpsOverlayInteractor udfpsOverlayInteractor;
    public WindowManager windowManager;

    /* JADX INFO: renamed from: com.android.systemui.biometrics.UdfpsControllerOverlay$addViewNowOrLater$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ UdfpsTouchOverlay $view;
        public /* synthetic */ UdfpsControllerOverlay this$0;

        @Override // java.lang.Runnable
        public final void run() {
            Trace.setCounter("UdfpsAddView", 1L);
            if (Build.IS_DEBUGGABLE) {
                Log.d("UdfpsControllerOverlay", "adding view=" + this.$view);
            }
            UdfpsControllerOverlay udfpsControllerOverlay = this.this$0;
            WindowManager windowManager = udfpsControllerOverlay.windowManager;
            UdfpsTouchOverlay udfpsTouchOverlay = this.$view;
            WindowManager.LayoutParams layoutParams = udfpsControllerOverlay.coreLayoutParams;
            udfpsControllerOverlay.updateDimensions(layoutParams);
            windowManager.addView(udfpsTouchOverlay, layoutParams);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.UdfpsControllerOverlay$addViewNowOrLater$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.biometrics.UdfpsControllerOverlay$addViewNowOrLater$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ UdfpsControllerOverlay this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                UdfpsControllerOverlay udfpsControllerOverlay = this.this$0;
                AnonymousClass1 anonymousClass1 = udfpsControllerOverlay.addViewRunnable;
                if (anonymousClass1 != null) {
                    Job job = udfpsControllerOverlay.listenForCurrentKeyguardState;
                    if (job != null) {
                        job.cancel(null);
                    }
                    anonymousClass1.run();
                }
                udfpsControllerOverlay.addViewRunnable = null;
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return UdfpsControllerOverlay.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UdfpsControllerOverlay udfpsControllerOverlay = UdfpsControllerOverlay.this;
                UdfpsControllerOverlay$special$$inlined$map$1 udfpsControllerOverlay$special$$inlined$map$1 = udfpsControllerOverlay.currentStateUpdatedToOffAodOrDozing;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = udfpsControllerOverlay;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (udfpsControllerOverlay$special$$inlined$map$1.collect(anonymousClass1, this) == coroutineSingletons) {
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

    public final void addViewNowOrLater(UdfpsTouchOverlay udfpsTouchOverlay) {
        UdfpsHelper udfpsHelper = this.udfpsHelper;
        if (udfpsHelper != null) {
            udfpsHelper.brightnessToAlpha();
            udfpsHelper.windowManager.addView(udfpsHelper.view, udfpsHelper.dimLayoutParams);
            udfpsHelper.displayManager.registerDisplayListener(udfpsHelper.displayListener, null, 32L);
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$view = udfpsTouchOverlay;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.addViewRunnable = anonymousClass1;
        if (!((WakefulnessModel) this.powerInteractor.detailedWakefulness.getValue()).isAwake()) {
            Job job = this.listenForCurrentKeyguardState;
            if (job != null) {
                job.cancel(null);
            }
            this.listenForCurrentKeyguardState = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass2(null), 7);
            return;
        }
        AnonymousClass1 anonymousClass12 = this.addViewRunnable;
        if (anonymousClass12 != null) {
            Job job2 = this.listenForCurrentKeyguardState;
            if (job2 != null) {
                job2.cancel(null);
            }
            anonymousClass12.run();
        }
        this.addViewRunnable = null;
    }

    public final void updateDimensions(WindowManager.LayoutParams layoutParams) {
        Rect rect;
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.keyguardUpdateMonitor;
        KeyguardStateController keyguardStateController = this.keyguardStateController;
        int i = this.requestReason;
        boolean z = i == 1 || i == 2;
        if (this.accessibilityManager.isTouchExplorationEnabled() && z) {
            rect = new Rect(this.overlayParams.sensorBounds);
        } else {
            UdfpsOverlayParams udfpsOverlayParams = this.overlayParams;
            rect = new Rect(0, 0, udfpsOverlayParams.naturalDisplayWidth, udfpsOverlayParams.naturalDisplayHeight);
        }
        int i2 = this.overlayParams.rotation;
        if (i2 == 1 || i2 == 3) {
            KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) keyguardStateController;
            if (keyguardStateControllerImpl.mShowing && (keyguardUpdateMonitor.mGoingToSleep || !keyguardStateControllerImpl.mOccluded)) {
                Surface.rotationToString(i2);
                boolean z2 = keyguardStateControllerImpl.mOccluded;
            } else {
                Surface.rotationToString(i2);
                UdfpsOverlayParams udfpsOverlayParams2 = this.overlayParams;
                RotationUtils.rotateBounds(rect, udfpsOverlayParams2.naturalDisplayWidth, udfpsOverlayParams2.naturalDisplayHeight, i2);
                Rect rect2 = this.sensorBounds;
                UdfpsOverlayParams udfpsOverlayParams3 = this.overlayParams;
                RotationUtils.rotateBounds(rect2, udfpsOverlayParams3.naturalDisplayWidth, udfpsOverlayParams3.naturalDisplayHeight, i2);
            }
        }
        layoutParams.x = rect.left;
        layoutParams.y = rect.top;
        layoutParams.height = rect.height();
        layoutParams.width = rect.width();
    }
}
