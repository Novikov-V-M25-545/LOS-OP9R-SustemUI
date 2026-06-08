package com.android.systemui.bouncer.domain.interactor;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.FlowTracing;
import com.android.app.tracing.FlowTracing$traceAsCounter$2;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.authentication.domain.interactor.AuthenticationInteractor;
import com.android.systemui.bouncer.data.repository.BouncerRepository;
import com.android.systemui.classifier.domain.interactor.FalsingInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.deviceentry.domain.interactor.ActiveUnlockInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryFaceAuthInteractor;
import com.android.systemui.log.SessionTracker;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.scene.domain.interactor.SceneBackInteractor;
import com.android.systemui.scene.domain.interactor.SceneBackInteractor$special$$inlined$map$1;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlySharedFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SafeFlow;
import kotlinx.coroutines.flow.SharedFlowImpl;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BouncerInteractor {
    public final SharedFlowImpl _onImeHiddenByUser;
    public final SharedFlowImpl _onIncorrectBouncerInput;
    public final ActiveUnlockInteractor activeUnlockInteractor;
    public final CoroutineScope applicationScope;
    public final AuthenticationInteractor authenticationInteractor;
    public final FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 bouncerExpansion;
    public final DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor;
    public final FalsingInteractor falsingInteractor;
    public final ReadonlyStateFlow hintedPinLength;
    public final ReadonlyStateFlow isAutoConfirmEnabled;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 isOneHandedModeSupported;
    public final ReadonlyStateFlow isPatternVisible;
    public final ReadonlyStateFlow isPinEnhancedPrivacyEnabled;
    public final BouncerInteractor$special$$inlined$map$1 isUserSwitcherVisible;
    public final StateFlowImpl lastRecordedLockscreenTouchPosition;
    public final SharedFlowImpl onImeHiddenByUser;
    public final SharedFlowImpl onIncorrectBouncerInput;
    public final BouncerInteractor$special$$inlined$map$2 onLockoutStarted;
    public final ReadonlyStateFlow patternSize;
    public final PowerInteractor powerInteractor;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 preferredBouncerInputSide;
    public final BouncerRepository repository;
    public final ReadonlyStateFlow scale;
    public final SessionTracker sessionTracker;
    public final UiEventLogger uiEventLogger;

    /* JADX INFO: renamed from: com.android.systemui.bouncer.domain.interactor.BouncerInteractor$authenticate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return BouncerInteractor.this.authenticate(null, false, this);
        }
    }

    public BouncerInteractor(CoroutineScope coroutineScope, BouncerRepository bouncerRepository, AuthenticationInteractor authenticationInteractor, DeviceEntryFaceAuthInteractor deviceEntryFaceAuthInteractor, FalsingInteractor falsingInteractor, PowerInteractor powerInteractor, UiEventLogger uiEventLogger, SessionTracker sessionTracker, SceneBackInteractor sceneBackInteractor, ActiveUnlockInteractor activeUnlockInteractor, ConfigurationInteractor configurationInteractor) {
        this.applicationScope = coroutineScope;
        this.repository = bouncerRepository;
        this.authenticationInteractor = authenticationInteractor;
        this.deviceEntryFaceAuthInteractor = deviceEntryFaceAuthInteractor;
        this.falsingInteractor = falsingInteractor;
        this.powerInteractor = powerInteractor;
        this.uiEventLogger = uiEventLogger;
        this.sessionTracker = sessionTracker;
        this.activeUnlockInteractor = activeUnlockInteractor;
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._onIncorrectBouncerInput = sharedFlowImplMutableSharedFlow$default;
        this.onIncorrectBouncerInput = sharedFlowImplMutableSharedFlow$default;
        this.isAutoConfirmEnabled = authenticationInteractor.isAutoConfirmEnabled;
        this.hintedPinLength = authenticationInteractor.hintedPinLength;
        this.patternSize = authenticationInteractor.patternSize;
        this.isPatternVisible = authenticationInteractor.isPatternVisible;
        this.isPinEnhancedPrivacyEnabled = authenticationInteractor.isPinEnhancedPrivacyEnabled;
        SafeFlow safeFlow = authenticationInteractor.authenticationMethod;
        BouncerInteractor$special$$inlined$map$1 bouncerInteractor$special$$inlined$map$1 = new BouncerInteractor$special$$inlined$map$1(0);
        bouncerInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = safeFlow;
        bouncerInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.isUserSwitcherVisible = bouncerInteractor$special$$inlined$map$1;
        ConfigurationInteractorImpl configurationInteractorImpl = (ConfigurationInteractorImpl) configurationInteractor;
        this.isOneHandedModeSupported = FlowKt.combine(bouncerInteractor$special$$inlined$map$1, safeFlow, configurationInteractorImpl.onAnyConfigurationChange, new BouncerInteractor$isOneHandedModeSupported$1(this, null));
        bouncerRepository.applicationContext.getResources().getBoolean(R.bool.config_improveLargeScreenInteractionOnLockscreen);
        this.preferredBouncerInputSide = FlowKt.flowCombine(configurationInteractorImpl.onAnyConfigurationChange, bouncerRepository.preferredBouncerInputSide, new BouncerInteractor$preferredBouncerInputSide$1(this, null));
        SharedFlowImpl sharedFlowImplMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._onImeHiddenByUser = sharedFlowImplMutableSharedFlow$default2;
        this.onImeHiddenByUser = sharedFlowImplMutableSharedFlow$default2;
        ReadonlySharedFlow readonlySharedFlow = authenticationInteractor.onAuthenticationResult;
        BouncerInteractor$special$$inlined$map$1 bouncerInteractor$special$$inlined$map$12 = new BouncerInteractor$special$$inlined$map$1(1);
        bouncerInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = readonlySharedFlow;
        bouncerInteractor$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        BouncerInteractor$special$$inlined$map$2 bouncerInteractor$special$$inlined$map$2 = new BouncerInteractor$special$$inlined$map$2();
        bouncerInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = bouncerInteractor$special$$inlined$map$12;
        VarHandle.storeStoreFence();
        this.onLockoutStarted = bouncerInteractor$special$$inlined$map$2;
        this.lastRecordedLockscreenTouchPosition = bouncerRepository.lastRecordedLockscreenTouchPosition;
        this.scale = new ReadonlyStateFlow(bouncerRepository.scale);
        SceneBackInteractor$special$$inlined$map$1 sceneBackInteractor$special$$inlined$map$1 = sceneBackInteractor.backScene;
        FlowTracing flowTracing = FlowTracing.INSTANCE;
        FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1 flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1 = new FlowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1();
        flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1.$elements$inlined = new Float[0];
        VarHandle.storeStoreFence();
        this.bouncerExpansion = FlowKt.onEach(FlowKt.distinctUntilChanged(flowKt__BuildersKt$flowOf$$inlined$unsafeFlow$1), new FlowTracing$traceAsCounter$2("bouncer_expansion", new BouncerInteractor$$ExternalSyntheticLambda0(), null));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object authenticate(java.util.List r11, boolean r12, kotlin.coroutines.jvm.internal.ContinuationImpl r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 271
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.bouncer.domain.interactor.BouncerInteractor.authenticate(java.util.List, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
