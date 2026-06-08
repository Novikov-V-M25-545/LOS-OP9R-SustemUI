package com.android.systemui.bouncer.domain.interactor;

import android.content.Context;
import android.os.Handler;
import android.os.Trace;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.ClockEventController$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardSecurityContainerController;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.DejankUtils;
import com.android.systemui.bouncer.data.repository.KeyguardBouncerRepositoryImpl;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor;
import com.android.systemui.bouncer.ui.BouncerViewImpl;
import com.android.systemui.bouncer.ui.binder.KeyguardBouncerViewBinder$bind$delegate$1;
import com.android.systemui.classifier.FalsingCollector;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.keyguard.DismissCallbackRegistry;
import com.android.systemui.keyguard.data.repository.TrustRepositoryImpl;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.shared.system.SysUiStatsLog;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl$$ExternalSyntheticLambda0;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.Assert;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PrimaryBouncerInteractor {
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 bouncerExpansion;
    public boolean currentUserActiveUnlockRunning;
    public final DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor;
    public final DismissCallbackRegistry dismissCallbackRegistry;
    public final FalsingCollector falsingCollector;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 isBackButtonEnabled;
    public final PrimaryBouncerInteractor$special$$inlined$map$1 isInteractable;
    public final ReadonlyStateFlow isShowing;
    public final ReadonlyStateFlow isShowingSoon;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 keyguardAuthenticatedBiometrics;
    public final PrimaryBouncerInteractor$special$$inlined$map$1 keyguardAuthenticatedBiometricsHandled;
    public final SharedFlow keyguardAuthenticatedPrimaryAuth;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 keyguardPosition;
    public final KeyguardSecurityModel keyguardSecurityModel;
    public final KeyguardStateController keyguardStateController;
    public final KeyguardUpdateMonitor keyguardUpdateMonitor;
    public final ReadonlyStateFlow lastShownSecurityMode;
    public final Handler mainHandler;
    public final ReadonlyStateFlow panelExpansionAmount;
    public final long passiveAuthBouncerDelay;
    public final PrimaryBouncerCallbackInteractor primaryBouncerCallbackInteractor;
    public final BouncerViewImpl primaryBouncerView;
    public final KeyguardBouncerRepositoryImpl repository;
    public final PrimaryBouncerInteractor$special$$inlined$filter$1 resourceUpdateRequests;
    public final SelectedUserInteractor selectedUserInteractor;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 showMessage;
    public final PrimaryBouncerInteractor$showRunnable$1 showRunnable;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 startingDisappearAnimation;
    public final PrimaryBouncerInteractor$special$$inlined$map$1 startingToHide;
    public final TrustRepositoryImpl trustRepository;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 userRequestedBouncerWhenAlreadyAuthenticated;

    /* JADX INFO: renamed from: com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C00781 implements FlowCollector {
            public /* synthetic */ PrimaryBouncerInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                this.this$0.currentUserActiveUnlockRunning = ((Boolean) obj).booleanValue();
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return PrimaryBouncerInteractor.this.new AnonymousClass1(continuation);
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
                PrimaryBouncerInteractor primaryBouncerInteractor = PrimaryBouncerInteractor.this;
                FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = primaryBouncerInteractor.trustRepository.isCurrentUserActiveUnlockEnabled;
                C00781 c00781 = new C00781();
                c00781.this$0 = primaryBouncerInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1.collect(c00781, this) == coroutineSingletons) {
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

    public PrimaryBouncerInteractor(KeyguardBouncerRepositoryImpl keyguardBouncerRepositoryImpl, BouncerViewImpl bouncerViewImpl, Handler handler, KeyguardStateController keyguardStateController, KeyguardSecurityModel keyguardSecurityModel, PrimaryBouncerCallbackInteractor primaryBouncerCallbackInteractor, FalsingCollector falsingCollector, DismissCallbackRegistry dismissCallbackRegistry, Context context, KeyguardUpdateMonitor keyguardUpdateMonitor, TrustRepositoryImpl trustRepositoryImpl, CoroutineScope coroutineScope, SelectedUserInteractor selectedUserInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor) {
        this.repository = keyguardBouncerRepositoryImpl;
        this.primaryBouncerView = bouncerViewImpl;
        this.mainHandler = handler;
        this.keyguardStateController = keyguardStateController;
        this.keyguardSecurityModel = keyguardSecurityModel;
        this.primaryBouncerCallbackInteractor = primaryBouncerCallbackInteractor;
        this.falsingCollector = falsingCollector;
        this.dismissCallbackRegistry = dismissCallbackRegistry;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.trustRepository = trustRepositoryImpl;
        this.selectedUserInteractor = selectedUserInteractor;
        this.deviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.passiveAuthBouncerDelay = context.getResources().getInteger(R.integer.primary_bouncer_passive_auth_delay);
        int i = 0;
        PrimaryBouncerInteractor$showRunnable$1 primaryBouncerInteractor$showRunnable$1 = new PrimaryBouncerInteractor$showRunnable$1(i);
        primaryBouncerInteractor$showRunnable$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.showRunnable = primaryBouncerInteractor$showRunnable$1;
        this.keyguardAuthenticatedPrimaryAuth = keyguardBouncerRepositoryImpl.keyguardAuthenticatedPrimaryAuth;
        ReadonlyStateFlow readonlyStateFlow = keyguardBouncerRepositoryImpl.keyguardAuthenticatedBiometrics;
        this.keyguardAuthenticatedBiometrics = FlowKt.filterNotNull(readonlyStateFlow);
        PrimaryBouncerInteractor$special$$inlined$filter$1 primaryBouncerInteractor$special$$inlined$filter$1 = new PrimaryBouncerInteractor$special$$inlined$filter$1(i);
        primaryBouncerInteractor$special$$inlined$filter$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        PrimaryBouncerInteractor$special$$inlined$map$1 primaryBouncerInteractor$special$$inlined$map$1 = new PrimaryBouncerInteractor$special$$inlined$map$1(i);
        primaryBouncerInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = primaryBouncerInteractor$special$$inlined$filter$1;
        VarHandle.storeStoreFence();
        this.keyguardAuthenticatedBiometricsHandled = primaryBouncerInteractor$special$$inlined$map$1;
        this.userRequestedBouncerWhenAlreadyAuthenticated = FlowKt.filterNotNull(keyguardBouncerRepositoryImpl.userRequestedBouncerWhenAlreadyAuthenticated);
        ReadonlyStateFlow readonlyStateFlow2 = keyguardBouncerRepositoryImpl.primaryBouncerShow;
        this.isShowing = readonlyStateFlow2;
        this.isShowingSoon = keyguardBouncerRepositoryImpl.primaryBouncerShowingSoon;
        ReadonlyStateFlow readonlyStateFlow3 = keyguardBouncerRepositoryImpl.primaryBouncerStartingToHide;
        int i2 = 1;
        PrimaryBouncerInteractor$special$$inlined$filter$1 primaryBouncerInteractor$special$$inlined$filter$12 = new PrimaryBouncerInteractor$special$$inlined$filter$1(i2);
        primaryBouncerInteractor$special$$inlined$filter$12.$this_unsafeTransform$inlined = readonlyStateFlow3;
        VarHandle.storeStoreFence();
        PrimaryBouncerInteractor$special$$inlined$map$1 primaryBouncerInteractor$special$$inlined$map$12 = new PrimaryBouncerInteractor$special$$inlined$map$1(i2);
        primaryBouncerInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = primaryBouncerInteractor$special$$inlined$filter$12;
        VarHandle.storeStoreFence();
        this.startingToHide = primaryBouncerInteractor$special$$inlined$map$12;
        this.isBackButtonEnabled = FlowKt.filterNotNull(keyguardBouncerRepositoryImpl.isBackButtonEnabled);
        this.showMessage = FlowKt.filterNotNull(keyguardBouncerRepositoryImpl.showMessage);
        this.startingDisappearAnimation = FlowKt.filterNotNull(keyguardBouncerRepositoryImpl.primaryBouncerStartingDisappearAnimation);
        ReadonlyStateFlow readonlyStateFlow4 = keyguardBouncerRepositoryImpl.resourceUpdateRequests;
        int i3 = 2;
        PrimaryBouncerInteractor$special$$inlined$filter$1 primaryBouncerInteractor$special$$inlined$filter$13 = new PrimaryBouncerInteractor$special$$inlined$filter$1(i3);
        primaryBouncerInteractor$special$$inlined$filter$13.$this_unsafeTransform$inlined = readonlyStateFlow4;
        VarHandle.storeStoreFence();
        this.resourceUpdateRequests = primaryBouncerInteractor$special$$inlined$filter$13;
        this.keyguardPosition = FlowKt.filterNotNull(keyguardBouncerRepositoryImpl.keyguardPosition);
        ReadonlyStateFlow readonlyStateFlow5 = keyguardBouncerRepositoryImpl.panelExpansionAmount;
        this.panelExpansionAmount = readonlyStateFlow5;
        this.lastShownSecurityMode = keyguardBouncerRepositoryImpl.lastShownSecurityMode;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(readonlyStateFlow5, readonlyStateFlow2, new PrimaryBouncerInteractor$bouncerExpansion$1(3, null));
        this.bouncerExpansion = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        PrimaryBouncerInteractor$special$$inlined$map$1 primaryBouncerInteractor$special$$inlined$map$13 = new PrimaryBouncerInteractor$special$$inlined$map$1(i3);
        primaryBouncerInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        VarHandle.storeStoreFence();
        this.isInteractable = primaryBouncerInteractor$special$$inlined$map$13;
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }

    public final void hide() {
        Trace.beginSection("KeyguardBouncer#hide");
        if (isFullyShowing()) {
            SysUiStatsLog.write(63, 1);
            this.dismissCallbackRegistry.notifyDismissCancelled();
        }
        KeyguardBouncerRepositoryImpl keyguardBouncerRepositoryImpl = this.repository;
        keyguardBouncerRepositoryImpl.primaryBouncerStartingDisappearAnimation.tryEmit(null);
        this.falsingCollector.onBouncerHidden();
        KeyguardStateControllerImpl keyguardStateControllerImpl = (KeyguardStateControllerImpl) this.keyguardStateController;
        if (keyguardStateControllerImpl.mPrimaryBouncerShowing) {
            keyguardStateControllerImpl.mPrimaryBouncerShowing = false;
            keyguardStateControllerImpl.invokeForEachCallback(new KeyguardStateControllerImpl$$ExternalSyntheticLambda0(1));
        }
        boolean z = DejankUtils.STRICT_MODE_ENABLED;
        Assert.isMainThread();
        ArrayList arrayList = DejankUtils.sPendingRunnables;
        PrimaryBouncerInteractor$showRunnable$1 primaryBouncerInteractor$showRunnable$1 = this.showRunnable;
        arrayList.remove(primaryBouncerInteractor$showRunnable$1);
        DejankUtils.sHandler.removeCallbacks(primaryBouncerInteractor$showRunnable$1);
        this.mainHandler.removeCallbacks(primaryBouncerInteractor$showRunnable$1);
        StateFlowImpl stateFlowImpl = keyguardBouncerRepositoryImpl._primaryBouncerShowingSoon;
        Boolean bool = Boolean.FALSE;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, bool);
        StateFlowImpl stateFlowImpl2 = keyguardBouncerRepositoryImpl._primaryBouncerShow;
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, bool);
        ClockEventController$$ExternalSyntheticOutline0.m(1.0f, keyguardBouncerRepositoryImpl._panelExpansionAmount, (Object) null);
        ArrayList arrayList2 = this.primaryBouncerCallbackInteractor.expansionCallbacks;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            ((PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback) obj).onVisibilityChanged(false);
        }
        Trace.endSection();
    }

    public final boolean isBouncerShowing() {
        return ((Boolean) this.isShowing.$$delegate_0.getValue()).booleanValue();
    }

    public final boolean isFullyShowing() {
        KeyguardBouncerRepositoryImpl keyguardBouncerRepositoryImpl = this.repository;
        return (((Boolean) keyguardBouncerRepositoryImpl.primaryBouncerShowingSoon.$$delegate_0.getValue()).booleanValue() || isBouncerShowing()) && ((Number) keyguardBouncerRepositoryImpl.panelExpansionAmount.$$delegate_0.getValue()).floatValue() == 0.0f && !keyguardBouncerRepositoryImpl.isPrimaryBouncerStartingDisappearAnimation();
    }

    public final void setDismissAction(ActivityStarter.OnDismissAction onDismissAction, Runnable runnable) {
        this.repository.getClass();
        KeyguardBouncerViewBinder$bind$delegate$1 delegate = this.primaryBouncerView.getDelegate();
        if (delegate != null) {
            KeyguardSecurityContainerController keyguardSecurityContainerController = delegate.$securityContainerController;
            Runnable runnable2 = keyguardSecurityContainerController.mCancelAction;
            if (runnable2 != null) {
                runnable2.run();
            }
            keyguardSecurityContainerController.mDismissAction = onDismissAction;
            keyguardSecurityContainerController.mCancelAction = runnable;
        }
    }

    public final void setPanelExpansion(float f) {
        KeyguardBouncerRepositoryImpl keyguardBouncerRepositoryImpl = this.repository;
        float fFloatValue = ((Number) keyguardBouncerRepositoryImpl.panelExpansionAmount.$$delegate_0.getValue()).floatValue();
        int i = 0;
        int i2 = 1;
        boolean z = fFloatValue == f;
        if (!keyguardBouncerRepositoryImpl.isPrimaryBouncerStartingDisappearAnimation()) {
            ClockEventController$$ExternalSyntheticOutline0.m(f, keyguardBouncerRepositoryImpl._panelExpansionAmount, (Object) null);
        }
        PrimaryBouncerCallbackInteractor primaryBouncerCallbackInteractor = this.primaryBouncerCallbackInteractor;
        if (f == 0.0f && fFloatValue != 0.0f) {
            this.falsingCollector.onBouncerShown();
            ArrayList arrayList = primaryBouncerCallbackInteractor.expansionCallbacks;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback) obj).onFullyShown();
            }
        } else if (f == 1.0f && fFloatValue != 1.0f) {
            hide();
            PrimaryBouncerInteractor$showRunnable$1 primaryBouncerInteractor$showRunnable$1 = new PrimaryBouncerInteractor$showRunnable$1(i2);
            primaryBouncerInteractor$showRunnable$1.this$0 = this;
            VarHandle.storeStoreFence();
            DejankUtils.postAfterTraversal(primaryBouncerInteractor$showRunnable$1);
            ArrayList arrayList2 = primaryBouncerCallbackInteractor.expansionCallbacks;
            int size2 = arrayList2.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                ((PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback) obj2).onFullyHidden();
            }
        } else if (f != 0.0f && fFloatValue == 0.0f) {
            ArrayList arrayList3 = primaryBouncerCallbackInteractor.expansionCallbacks;
            int size3 = arrayList3.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList3.get(i5);
                i5++;
                ((PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback) obj3).onStartingToHide();
            }
            StateFlowImpl stateFlowImpl = keyguardBouncerRepositoryImpl._primaryBouncerStartingToHide;
            Boolean bool = Boolean.TRUE;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, bool);
        }
        if (z) {
            return;
        }
        ArrayList arrayList4 = primaryBouncerCallbackInteractor.expansionCallbacks;
        int size4 = arrayList4.size();
        while (i < size4) {
            Object obj4 = arrayList4.get(i);
            i++;
            ((PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback) obj4).onExpansionChanged(f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean show(java.lang.String r17, boolean r18) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor.show(java.lang.String, boolean):boolean");
    }

    public final boolean willRunDismissFromKeyguard() {
        KeyguardBouncerViewBinder$bind$delegate$1 delegate = this.primaryBouncerView.getDelegate();
        return delegate != null && delegate.$securityContainerController.mWillRunDismissFromKeyguard;
    }
}
