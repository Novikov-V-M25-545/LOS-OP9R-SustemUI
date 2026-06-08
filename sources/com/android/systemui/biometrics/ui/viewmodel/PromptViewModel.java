package com.android.systemui.biometrics.ui.viewmodel;

import android.app.ActivityTaskManager;
import android.content.Context;
import android.hardware.biometrics.PromptInfo;
import android.util.Log;
import android.view.accessibility.AccessibilityManager;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.viewmodel.internal.CloseableCoroutineScope;
import com.android.keyguard.AuthInteractionProperties;
import com.android.launcher3.icons.IconProvider;
import com.android.systemui.accessibility.domain.interactor.AccessibilityInteractor;
import com.android.systemui.biometrics.UdfpsUtils;
import com.android.systemui.biometrics.data.repository.PromptRepositoryImpl;
import com.android.systemui.biometrics.domain.interactor.BiometricPromptView;
import com.android.systemui.biometrics.domain.interactor.BiometricStatusInteractorImpl;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl;
import com.android.systemui.biometrics.domain.interactor.PromptSelectorInteractorImpl$special$$inlined$map$3;
import com.android.systemui.biometrics.domain.interactor.UdfpsOverlayInteractor;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.BiometricModality;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.biometrics.ui.PromptSize;
import com.android.systemui.biometrics.ui.PromptSizeKt;
import com.android.systemui.biometrics.ui.binder.Spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0;
import com.android.systemui.biometrics.ui.viewmodel.BiometricAuthIconViewModel;
import com.android.systemui.biometrics.ui.viewmodel.PromptMessage;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryUdfpsInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractor;
import com.android.systemui.display.domain.interactor.DisplayStateInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.wm.shell.R;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.InteractionProperties;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptViewModel {
    public final StateFlowImpl _canTryAgainNow;
    public final StateFlowImpl _fingerprintStartMode;
    public final StateFlowImpl _forceLargeSize;
    public final StateFlowImpl _forceMediumSize;
    public final StateFlowImpl _hapticsToPlay;
    public final StateFlowImpl _isAuthenticated;
    public final StateFlowImpl _isAuthenticating;
    public final StateFlowImpl _isIconViewLoaded;
    public final StateFlowImpl _isOverlayTouched;
    public final StateFlowImpl _message;
    public final ActivityTaskManager activityTaskManager;
    public final AuthInteractionProperties authInteractionProperties;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 canTryAgainNow;
    public final Flow contentView;
    public final Context context;
    public final PromptSelectorInteractorImpl$special$$inlined$map$3 credentialKind;
    public final StateFlowImpl currentView;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 description;
    public final Flow faceMode;
    public final PromptViewModel$special$$inlined$map$8 fallbackShowing;
    public final ReadonlyStateFlow fingerprintStartMode;
    public final PromptViewModel$special$$inlined$map$8 forceLargeSize;
    public final Flow guidelineBounds;
    public final ReadonlyStateFlow hapticsToPlay;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 hasFingerOnSensor;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 hasOnlyOneLineTitle;
    public final Flow hideSensorIcon;
    public final PromptHistoryImpl history;
    public final IconProvider iconProvider;
    public final Lazy iconViewModel$delegate;
    public final ReadonlyStateFlow isAuthenticated;
    public final ReadonlyStateFlow isAuthenticating;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 isCancelButtonVisible;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 isConfirmButtonVisible;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isConfirmationRequired;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 isCredentialButtonVisible;
    public final PromptViewModel$special$$inlined$combine$1 isFallbackButtonVisible;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isIconConfirmButton;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 isIndicatorMessageVisible;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 isNegativeButtonVisible;
    public final PromptViewModel$special$$inlined$map$2 isPendingConfirmation;
    public final PromptViewModel$special$$inlined$map$2 isRetrySupported;
    public final ReadonlyStateFlow isShadeInteracted;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 isTryAgainButtonVisible;
    public final Flow layoutState;
    public final Flow logoInfo;
    public final int mediumHorizontalGuidelinePadding;
    public final int mediumTopGuidelinePadding;
    public final ReadonlyStateFlow message;
    public final long messageDelay;
    public Job messageJob;
    public final ReadonlyStateFlow modalities;
    public final Flow negativeButtonState;
    public final PromptViewModel$special$$inlined$map$3 negativeButtonText;
    public final Flow position;
    public final Flow positiveButtonState;
    public final PromptFallbackViewModel promptFallbackViewModel;
    public final ReadonlyStateFlow promptKind;
    public final PromptSelectorInteractorImpl promptSelectorInteractor;
    public final Flow showingError;
    public final Flow size;
    public final int smallHorizontalGuidelinePadding;
    public final Flow subtitle;
    public final Flow title;
    public final BiometricPromptUdfpsAccessibilityOverlayViewModel udfpsAccessibilityOverlayViewModel;
    public final int udfpsHorizontalGuidelinePadding;
    public final int udfpsHorizontalShorterGuidelinePadding;
    public final PromptViewModel$special$$inlined$map$3 usingFallbackAsNegative;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface HapticsToPlay {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class MSDL implements HapticsToPlay {
            public final InteractionProperties properties;
            public final MSDLToken token;

            public MSDL(MSDLToken mSDLToken, InteractionProperties interactionProperties) {
                this.token = mSDLToken;
                this.properties = interactionProperties;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof MSDL)) {
                    return false;
                }
                MSDL msdl = (MSDL) obj;
                return this.token == msdl.token && Intrinsics.areEqual(this.properties, msdl.properties);
            }

            public final int hashCode() {
                int iHashCode = this.token.hashCode() * 31;
                InteractionProperties interactionProperties = this.properties;
                return iHashCode + (interactionProperties == null ? 0 : interactionProperties.hashCode());
            }

            public final String toString() {
                return "MSDL(token=" + this.token + ", properties=" + this.properties + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class None implements HapticsToPlay {
            public static final None INSTANCE = new None();

            public final boolean equals(Object obj) {
                return this == obj || (obj instanceof None);
            }

            public final int hashCode() {
                return -1012995335;
            }

            public final String toString() {
                return "None";
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$needsExplicitConfirmation$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return PromptViewModel.this.needsExplicitConfirmation(null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$showAuthenticated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05911 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C05911(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return PromptViewModel.this.showAuthenticated(null, 0L, null, this);
        }
    }

    public PromptViewModel(DisplayStateInteractor displayStateInteractor, PromptSelectorInteractorImpl promptSelectorInteractorImpl, Context context, DeviceEntryUdfpsInteractor deviceEntryUdfpsInteractor, UdfpsOverlayInteractor udfpsOverlayInteractor, BiometricStatusInteractorImpl biometricStatusInteractorImpl, UdfpsUtils udfpsUtils, IconProvider iconProvider, ActivityTaskManager activityTaskManager, AccessibilityInteractor accessibilityInteractor, AccessibilityManager accessibilityManager, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass151 anonymousClass151, ShadeInteractor shadeInteractor, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass152 anonymousClass152, BiometricAuthIconViewModel.Factory factory) {
        this.promptSelectorInteractor = promptSelectorInteractorImpl;
        this.context = context;
        this.iconProvider = iconProvider;
        this.activityTaskManager = activityTaskManager;
        this.promptFallbackViewModel = anonymousClass151.create();
        this.messageDelay = accessibilityManager.getRecommendedTimeoutMillis(2000, 6);
        ReadonlyStateFlow readonlyStateFlow = promptSelectorInteractorImpl.modalities;
        this.modalities = readonlyStateFlow;
        this.isShadeInteracted = ((ShadeInteractorImpl) shadeInteractor).isUserInteracting;
        BiometricPromptUdfpsAccessibilityOverlayViewModel biometricPromptUdfpsAccessibilityOverlayViewModel = new BiometricPromptUdfpsAccessibilityOverlayViewModel(context, udfpsOverlayInteractor, deviceEntryUdfpsInteractor, udfpsUtils, accessibilityInteractor);
        biometricPromptUdfpsAccessibilityOverlayViewModel.promptViewModel = this;
        BiometricPromptUdfpsAccessibilityOverlayViewModel$special$$inlined$map$1 biometricPromptUdfpsAccessibilityOverlayViewModel$special$$inlined$map$1 = new BiometricPromptUdfpsAccessibilityOverlayViewModel$special$$inlined$map$1();
        biometricPromptUdfpsAccessibilityOverlayViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        CloseableCoroutineScope viewModelScope = ViewModelKt.getViewModelScope(biometricPromptUdfpsAccessibilityOverlayViewModel);
        Boolean bool = Boolean.FALSE;
        biometricPromptUdfpsAccessibilityOverlayViewModel.isListeningForUdfps = FlowKt.stateIn(biometricPromptUdfpsAccessibilityOverlayViewModel$special$$inlined$map$1, viewModelScope, SharingStarted.Companion.Eagerly, bool);
        VarHandle.storeStoreFence();
        this.udfpsAccessibilityOverlayViewModel = biometricPromptUdfpsAccessibilityOverlayViewModel;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._isOverlayTouched = stateFlowImplMutableStateFlow;
        PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$3 = promptSelectorInteractorImpl.credentialKind;
        this.credentialKind = promptSelectorInteractorImpl$special$$inlined$map$3;
        ReadonlyStateFlow readonlyStateFlow2 = promptSelectorInteractorImpl.promptKind;
        this.promptKind = readonlyStateFlow2;
        int i = 0;
        PromptViewModel$special$$inlined$map$2 promptViewModel$special$$inlined$map$2 = new PromptViewModel$special$$inlined$map$2(i);
        promptViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$2);
        this.hideSensorIcon = flowDistinctUntilChanged;
        PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$32 = promptSelectorInteractorImpl.prompt;
        PromptViewModel$special$$inlined$map$3 promptViewModel$special$$inlined$map$3 = new PromptViewModel$special$$inlined$map$3(i);
        promptViewModel$special$$inlined$map$3.$this_unsafeTransform$inlined = promptSelectorInteractorImpl$special$$inlined$map$32;
        VarHandle.storeStoreFence();
        this.usingFallbackAsNegative = promptViewModel$special$$inlined$map$3;
        PromptViewModel$special$$inlined$map$3 promptViewModel$special$$inlined$map$32 = new PromptViewModel$special$$inlined$map$3(6);
        promptViewModel$special$$inlined$map$32.$this_unsafeTransform$inlined = promptSelectorInteractorImpl$special$$inlined$map$32;
        VarHandle.storeStoreFence();
        this.negativeButtonText = promptViewModel$special$$inlined$map$32;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(PromptMessage.Empty.INSTANCE);
        this._message = stateFlowImplMutableStateFlow2;
        ReadonlyStateFlow readonlyStateFlow3 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        this.message = readonlyStateFlow3;
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._isAuthenticating = stateFlowImplMutableStateFlow3;
        this.isAuthenticating = new ReadonlyStateFlow(stateFlowImplMutableStateFlow3);
        PromptViewModel$special$$inlined$map$2 promptViewModel$special$$inlined$map$22 = new PromptViewModel$special$$inlined$map$2(1);
        promptViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = readonlyStateFlow3;
        VarHandle.storeStoreFence();
        this.showingError = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$22);
        StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow(new PromptAuthState(false, (BiometricModality) null, false, 14));
        this._isAuthenticated = stateFlowImplMutableStateFlow4;
        ReadonlyStateFlow readonlyStateFlow4 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow4);
        this.isAuthenticated = readonlyStateFlow4;
        PromptViewModel$special$$inlined$map$2 promptViewModel$special$$inlined$map$23 = new PromptViewModel$special$$inlined$map$2(2);
        promptViewModel$special$$inlined$map$23.$this_unsafeTransform$inlined = readonlyStateFlow4;
        VarHandle.storeStoreFence();
        this.isPendingConfirmation = promptViewModel$special$$inlined$map$23;
        PromptViewModel$special$$inlined$map$2 promptViewModel$special$$inlined$map$24 = new PromptViewModel$special$$inlined$map$2(3);
        promptViewModel$special$$inlined$map$24.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.isRetrySupported = promptViewModel$special$$inlined$map$24;
        StateFlowImpl stateFlowImplMutableStateFlow5 = StateFlowKt.MutableStateFlow(FingerprintStartMode.Pending);
        this._fingerprintStartMode = stateFlowImplMutableStateFlow5;
        ReadonlyStateFlow readonlyStateFlow5 = new ReadonlyStateFlow(stateFlowImplMutableStateFlow5);
        this.fingerprintStartMode = readonlyStateFlow5;
        this.hasFingerOnSensor = FlowKt.flowCombine(FlowKt.distinctUntilChanged(FlowKt.flowCombine(biometricStatusInteractorImpl.fingerprintAcquiredStatus, readonlyStateFlow, new PromptViewModel$hasFingerBeenAcquired$1(3, null))), stateFlowImplMutableStateFlow, new PromptViewModel$hasFingerOnSensor$1(3, null));
        StateFlowImpl stateFlowImpl = promptSelectorInteractorImpl.currentView;
        this.currentView = stateFlowImpl;
        PromptViewModel$special$$inlined$map$8 promptViewModel$special$$inlined$map$8 = new PromptViewModel$special$$inlined$map$8(0);
        promptViewModel$special$$inlined$map$8.$this_unsafeTransform$inlined = stateFlowImpl;
        VarHandle.storeStoreFence();
        this.fallbackShowing = promptViewModel$special$$inlined$map$8;
        this._forceLargeSize = StateFlowKt.MutableStateFlow(bool);
        PromptViewModel$special$$inlined$map$8 promptViewModel$special$$inlined$map$82 = new PromptViewModel$special$$inlined$map$8(1);
        promptViewModel$special$$inlined$map$82.$this_unsafeTransform$inlined = stateFlowImpl;
        VarHandle.storeStoreFence();
        this.forceLargeSize = promptViewModel$special$$inlined$map$82;
        StateFlowImpl stateFlowImplMutableStateFlow6 = StateFlowKt.MutableStateFlow(bool);
        this._forceMediumSize = stateFlowImplMutableStateFlow6;
        this.authInteractionProperties = new AuthInteractionProperties();
        StateFlowImpl stateFlowImplMutableStateFlow7 = StateFlowKt.MutableStateFlow(HapticsToPlay.None.INSTANCE);
        this._hapticsToPlay = stateFlowImplMutableStateFlow7;
        this.hapticsToPlay = new ReadonlyStateFlow(stateFlowImplMutableStateFlow7);
        DisplayStateInteractorImpl displayStateInteractorImpl = (DisplayStateInteractorImpl) displayStateInteractor;
        Flow[] flowArr = {promptViewModel$special$$inlined$map$82, readonlyStateFlow2, displayStateInteractorImpl.isLargeScreen, displayStateInteractorImpl.currentRotation, promptViewModel$special$$inlined$map$8, readonlyStateFlow};
        PromptViewModel$special$$inlined$combine$1 promptViewModel$special$$inlined$combine$1 = new PromptViewModel$special$$inlined$combine$1(0);
        promptViewModel$special$$inlined$combine$1.$flows$inlined = flowArr;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$combine$1);
        this.position = flowDistinctUntilChanged2;
        Flow flowDistinctUntilChanged3 = FlowKt.distinctUntilChanged(FlowKt.combine(promptViewModel$special$$inlined$map$82, stateFlowImplMutableStateFlow6, readonlyStateFlow, promptSelectorInteractorImpl.isConfirmationRequired, readonlyStateFlow5, new PromptViewModel$size$1(null)));
        this.size = flowDistinctUntilChanged3;
        this.smallHorizontalGuidelinePadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_land_small_horizontal_guideline_padding);
        this.udfpsHorizontalGuidelinePadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_two_pane_udfps_horizontal_guideline_padding);
        this.udfpsHorizontalShorterGuidelinePadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_two_pane_udfps_shorter_horizontal_guideline_padding);
        this.mediumTopGuidelinePadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_one_pane_medium_top_guideline_padding);
        this.mediumHorizontalGuidelinePadding = context.getResources().getDimensionPixelSize(R.dimen.biometric_prompt_two_pane_medium_horizontal_guideline_padding);
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(stateFlowImplMutableStateFlow, flowDistinctUntilChanged3, new PromptViewModel$isConfirmationRequired$1(3, null));
        this.isConfirmationRequired = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        this.faceMode = FlowKt.distinctUntilChanged(FlowKt.combine(readonlyStateFlow, flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, readonlyStateFlow5, new PromptViewModel$faceMode$1(4, null)));
        StateFlowImpl stateFlowImplMutableStateFlow8 = StateFlowKt.MutableStateFlow(bool);
        this._isIconViewLoaded = stateFlowImplMutableStateFlow8;
        FlowKt.distinctUntilChanged(FlowKt.flowCombine(flowDistinctUntilChanged, new ReadonlyStateFlow(stateFlowImplMutableStateFlow8), new PromptViewModel$isIconViewLoaded$1(3, null)));
        PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$33 = promptSelectorInteractorImpl.prompt;
        PromptViewModel$special$$inlined$map$10 promptViewModel$special$$inlined$map$10 = new PromptViewModel$special$$inlined$map$10(0);
        promptViewModel$special$$inlined$map$10.$this_unsafeTransform$inlined = promptSelectorInteractorImpl$special$$inlined$map$33;
        promptViewModel$special$$inlined$map$10.this$0 = this;
        VarHandle.storeStoreFence();
        this.logoInfo = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$10);
        PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$34 = promptSelectorInteractorImpl.prompt;
        PromptViewModel$special$$inlined$map$3 promptViewModel$special$$inlined$map$33 = new PromptViewModel$special$$inlined$map$3(1);
        promptViewModel$special$$inlined$map$33.$this_unsafeTransform$inlined = promptSelectorInteractorImpl$special$$inlined$map$34;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged4 = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$33);
        this.title = flowDistinctUntilChanged4;
        PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$35 = promptSelectorInteractorImpl.prompt;
        PromptViewModel$special$$inlined$map$3 promptViewModel$special$$inlined$map$34 = new PromptViewModel$special$$inlined$map$3(2);
        promptViewModel$special$$inlined$map$34.$this_unsafeTransform$inlined = promptSelectorInteractorImpl$special$$inlined$map$35;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged5 = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$34);
        this.subtitle = flowDistinctUntilChanged5;
        PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$36 = promptSelectorInteractorImpl.prompt;
        PromptViewModel$special$$inlined$map$3 promptViewModel$special$$inlined$map$35 = new PromptViewModel$special$$inlined$map$3(3);
        promptViewModel$special$$inlined$map$35.$this_unsafeTransform$inlined = promptSelectorInteractorImpl$special$$inlined$map$36;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged6 = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$35);
        this.contentView = flowDistinctUntilChanged6;
        PromptViewModel$$ExternalSyntheticLambda0 promptViewModel$$ExternalSyntheticLambda0 = new PromptViewModel$$ExternalSyntheticLambda0();
        promptViewModel$$ExternalSyntheticLambda0.f$0 = anonymousClass152;
        promptViewModel$$ExternalSyntheticLambda0.f$1 = this;
        promptViewModel$$ExternalSyntheticLambda0.f$2 = factory;
        VarHandle.storeStoreFence();
        this.iconViewModel$delegate = LazyKt__LazyJVMKt.lazy(promptViewModel$$ExternalSyntheticLambda0);
        PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$37 = promptSelectorInteractorImpl.prompt;
        PromptViewModel$special$$inlined$map$3 promptViewModel$special$$inlined$map$36 = new PromptViewModel$special$$inlined$map$3(4);
        promptViewModel$special$$inlined$map$36.$this_unsafeTransform$inlined = promptSelectorInteractorImpl$special$$inlined$map$37;
        VarHandle.storeStoreFence();
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2 = FlowKt.flowCombine(flowDistinctUntilChanged6, FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$36), new PromptViewModel$description$1(3, null));
        this.description = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2;
        Flow flow = promptSelectorInteractorImpl.isIdentityCheckActive;
        StateFlowImpl stateFlowImplMutableStateFlow9 = StateFlowKt.MutableStateFlow(bool);
        this._canTryAgainNow = stateFlowImplMutableStateFlow9;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(stateFlowImplMutableStateFlow9, flowDistinctUntilChanged3, flowDistinctUntilChanged2, readonlyStateFlow4, promptViewModel$special$$inlined$map$24, new PromptViewModel$canTryAgainNow$1(null));
        this.canTryAgainNow = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        Flow flowDistinctUntilChanged7 = FlowKt.distinctUntilChanged(FlowKt.combine(flowDistinctUntilChanged3, promptViewModel$special$$inlined$map$23, flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, readonlyStateFlow, new PromptViewModel$positiveButtonState$1(5, null)));
        this.positiveButtonState = flowDistinctUntilChanged7;
        Flow[] flowArr2 = {flowDistinctUntilChanged3, readonlyStateFlow4, promptSelectorInteractorImpl.isCredentialAllowed, flow, promptSelectorInteractorImpl.prompt, promptSelectorInteractorImpl$special$$inlined$map$3, flowDistinctUntilChanged7};
        PromptViewModel$special$$inlined$map$10 promptViewModel$special$$inlined$map$102 = new PromptViewModel$special$$inlined$map$10(1);
        promptViewModel$special$$inlined$map$102.$this_unsafeTransform$inlined = flowArr2;
        promptViewModel$special$$inlined$map$102.this$0 = this;
        VarHandle.storeStoreFence();
        this.negativeButtonState = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$102);
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine2 = FlowKt.combine(flowDistinctUntilChanged4, flowDistinctUntilChanged5, flowDistinctUntilChanged6, flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2, new PromptViewModel$hasOnlyOneLineTitle$1(this, null));
        this.hasOnlyOneLineTitle = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine2;
        Flow[] flowArr3 = {getIconViewModel().iconPosition, readonlyStateFlow2, flowDistinctUntilChanged3, flowDistinctUntilChanged2, readonlyStateFlow, flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine2};
        PromptViewModel$special$$inlined$map$10 promptViewModel$special$$inlined$map$103 = new PromptViewModel$special$$inlined$map$10(2);
        promptViewModel$special$$inlined$map$103.$this_unsafeTransform$inlined = flowArr3;
        promptViewModel$special$$inlined$map$103.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged8 = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$map$103);
        this.guidelineBounds = flowDistinctUntilChanged8;
        Flow[] flowArr4 = {stateFlowImpl, flowDistinctUntilChanged2, flowDistinctUntilChanged3, flowDistinctUntilChanged, flowDistinctUntilChanged8, getIconViewModel().iconPosition, getIconViewModel().iconSize};
        PromptViewModel$special$$inlined$combine$1 promptViewModel$special$$inlined$combine$12 = new PromptViewModel$special$$inlined$combine$1(1);
        promptViewModel$special$$inlined$combine$12.$flows$inlined = flowArr4;
        VarHandle.storeStoreFence();
        this.layoutState = FlowKt.distinctUntilChanged(promptViewModel$special$$inlined$combine$12);
        this.isIndicatorMessageVisible = FlowKt.combine(flowDistinctUntilChanged3, flowDistinctUntilChanged2, readonlyStateFlow3, new PromptViewModel$isIndicatorMessageVisible$1(4, null));
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine3 = FlowKt.combine(flowDistinctUntilChanged3, flowDistinctUntilChanged2, promptViewModel$special$$inlined$map$23, new PromptViewModel$isConfirmButtonVisible$1(4, null));
        this.isConfirmButtonVisible = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine3;
        this.isIconConfirmButton = FlowKt.flowCombine(readonlyStateFlow, flowDistinctUntilChanged3, new PromptViewModel$isIconConfirmButton$1(3, null));
        Flow flow2 = promptSelectorInteractorImpl.isCredentialAllowed;
        PromptSelectorInteractorImpl$special$$inlined$map$3 promptSelectorInteractorImpl$special$$inlined$map$38 = promptSelectorInteractorImpl.prompt;
        PromptViewModel$special$$inlined$map$3 promptViewModel$special$$inlined$map$37 = new PromptViewModel$special$$inlined$map$3(5);
        promptViewModel$special$$inlined$map$37.$this_unsafeTransform$inlined = promptSelectorInteractorImpl$special$$inlined$map$38;
        VarHandle.storeStoreFence();
        Flow[] flowArr5 = {flowDistinctUntilChanged3, flowDistinctUntilChanged2, readonlyStateFlow4, flow2, flow, promptViewModel$special$$inlined$map$37};
        PromptViewModel$special$$inlined$combine$1 promptViewModel$special$$inlined$combine$13 = new PromptViewModel$special$$inlined$combine$1(2);
        promptViewModel$special$$inlined$combine$13.$flows$inlined = flowArr5;
        VarHandle.storeStoreFence();
        this.isFallbackButtonVisible = promptViewModel$special$$inlined$combine$13;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine4 = FlowKt.combine(flowDistinctUntilChanged3, flowDistinctUntilChanged2, readonlyStateFlow4, promptViewModel$special$$inlined$combine$13, flow2, new PromptViewModel$isNegativeButtonVisible$1(null));
        this.isNegativeButtonVisible = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine4;
        this.isCancelButtonVisible = FlowKt.combine(flowDistinctUntilChanged3, flowDistinctUntilChanged2, readonlyStateFlow4, flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine4, flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine3, new PromptViewModel$isCancelButtonVisible$1(null));
        this.isTryAgainButtonVisible = FlowKt.flowCombine(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine, readonlyStateFlow, new PromptViewModel$isTryAgainButtonVisible$1(3, null));
        this.isCredentialButtonVisible = FlowKt.combine(flowDistinctUntilChanged3, flowDistinctUntilChanged2, readonlyStateFlow4, promptSelectorInteractorImpl.isCredentialAllowed, promptViewModel$special$$inlined$combine$13, new PromptViewModel$isCredentialButtonVisible$1(null));
        PromptHistoryImpl promptHistoryImpl = new PromptHistoryImpl();
        promptHistoryImpl.failures = new LinkedHashSet();
        this.history = promptHistoryImpl;
    }

    public static final int access$getHorizontalPadding(PromptViewModel promptViewModel, PromptSize promptSize, BiometricModalities biometricModalities, boolean z) {
        int i;
        promptViewModel.getClass();
        if (PromptSizeKt.isSmall(promptSize)) {
            i = promptViewModel.smallHorizontalGuidelinePadding;
        } else if (!biometricModalities.getHasUdfps()) {
            i = promptViewModel.mediumHorizontalGuidelinePadding;
        } else {
            if (!z) {
                return promptViewModel.udfpsHorizontalGuidelinePadding;
            }
            i = promptViewModel.udfpsHorizontalShorterGuidelinePadding;
        }
        return -i;
    }

    public static void showAuthenticating$default(PromptViewModel promptViewModel, String str, int i) {
        if ((i & 1) != 0) {
            str = "";
        }
        boolean z = (i & 2) == 0;
        StateFlowImpl stateFlowImpl = promptViewModel._isAuthenticated;
        if (((PromptAuthState) stateFlowImpl.getValue()).isAuthenticated) {
            Log.w("PromptViewModel", "Cannot show authenticating after authenticated");
            return;
        }
        StateFlowImpl stateFlowImpl2 = promptViewModel._isAuthenticating;
        Boolean bool = Boolean.TRUE;
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, bool);
        stateFlowImpl.updateState(null, new PromptAuthState(false, (BiometricModality) null, false, 14));
        StateFlowImpl stateFlowImpl3 = promptViewModel._message;
        Object help = StringsKt.isBlank(str) ? PromptMessage.Empty.INSTANCE : new PromptMessage.Help(str);
        stateFlowImpl3.getClass();
        stateFlowImpl3.updateState(null, help);
        if (z) {
            StateFlowImpl stateFlowImpl4 = promptViewModel._canTryAgainNow;
            Boolean bool2 = Boolean.FALSE;
            stateFlowImpl4.getClass();
            stateFlowImpl4.updateState(null, bool2);
        }
        Job job = promptViewModel.messageJob;
        if (job != null) {
            job.cancel(null);
        }
        promptViewModel.messageJob = null;
    }

    public static Object showTemporaryError$default(PromptViewModel promptViewModel, String str, String str2, boolean z, Spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0 spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0, BiometricModality biometricModality, SuspendLambda suspendLambda, int i) {
        Function2 promptViewModel$$ExternalSyntheticLambda1 = spaghetti$onAuthenticationFailed$1$$ExternalSyntheticLambda0;
        if ((i & 8) != 0) {
            promptViewModel$$ExternalSyntheticLambda1 = new PromptViewModel$$ExternalSyntheticLambda1();
        }
        Function2 function2 = promptViewModel$$ExternalSyntheticLambda1;
        boolean z2 = (i & 16) != 0;
        if ((i & 32) != 0) {
            biometricModality = BiometricModality.None;
        }
        promptViewModel.getClass();
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(suspendLambda, new PromptViewModel$showTemporaryError$3(promptViewModel, z2, biometricModality, function2, str, z, str2, null));
        return objCoroutineScope == CoroutineSingletons.COROUTINE_SUSPENDED ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void confirmAuthenticated() {
        StateFlowImpl stateFlowImpl = this._isAuthenticated;
        PromptAuthState promptAuthState = (PromptAuthState) stateFlowImpl.getValue();
        boolean z = promptAuthState.isAuthenticated;
        if (!z) {
            Log.w("PromptViewModel", "Cannot confirm authenticated when not authenticated");
            return;
        }
        PromptAuthState promptAuthState2 = new PromptAuthState(z, promptAuthState.authenticatedModality, false, promptAuthState.delay);
        promptAuthState2.wasConfirmed = true;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, promptAuthState2);
        StateFlowImpl stateFlowImpl2 = this._message;
        stateFlowImpl2.getClass();
        stateFlowImpl2.updateState(null, PromptMessage.Empty.INSTANCE);
        HapticsToPlay.MSDL msdl = new HapticsToPlay.MSDL(MSDLToken.UNLOCK, this.authInteractionProperties);
        StateFlowImpl stateFlowImpl3 = this._hapticsToPlay;
        stateFlowImpl3.getClass();
        stateFlowImpl3.updateState(null, msdl);
        Job job = this.messageJob;
        if (job != null) {
            job.cancel(null);
        }
        this.messageJob = null;
    }

    public final void ensureFingerprintHasStarted(boolean z) {
        StateFlowImpl stateFlowImpl = this._fingerprintStartMode;
        if (stateFlowImpl.getValue() == FingerprintStartMode.Pending) {
            FingerprintStartMode fingerprintStartMode = z ? FingerprintStartMode.Delayed : FingerprintStartMode.Normal;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, fingerprintStartMode);
        }
    }

    public final PromptIconViewModel getIconViewModel() {
        return (PromptIconViewModel) this.iconViewModel$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object needsExplicitConfirmation(com.android.systemui.biometrics.shared.model.BiometricModality r5, kotlin.coroutines.jvm.internal.ContinuationImpl r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.android.systemui.biometrics.ui.viewmodel.PromptViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$needsExplicitConfirmation$1 r0 = (com.android.systemui.biometrics.ui.viewmodel.PromptViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$needsExplicitConfirmation$1 r0 = new com.android.systemui.biometrics.ui.viewmodel.PromptViewModel$needsExplicitConfirmation$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r4 = r0.L$0
            r5 = r4
            com.android.systemui.biometrics.shared.model.BiometricModality r5 = (com.android.systemui.biometrics.shared.model.BiometricModality) r5
            kotlin.ResultKt.throwOnFailure(r6)
            goto L44
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.L$0 = r5
            r0.label = r3
            kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 r4 = r4.isConfirmationRequired
            java.lang.Object r6 = kotlinx.coroutines.flow.FlowKt.first(r0, r4)
            if (r6 != r1) goto L44
            return r1
        L44:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            r6.getClass()
            com.android.systemui.biometrics.shared.model.BiometricModality r4 = com.android.systemui.biometrics.shared.model.BiometricModality.Face
            if (r5 != r4) goto L4e
            return r6
        L4e:
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel.needsExplicitConfirmation(com.android.systemui.biometrics.shared.model.BiometricModality, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void onSwitchToCredential() {
        PromptSelectorInteractorImpl promptSelectorInteractorImpl = this.promptSelectorInteractor;
        StateFlowImpl stateFlowImpl = promptSelectorInteractorImpl._currentView;
        BiometricPromptView biometricPromptView = BiometricPromptView.CREDENTIAL;
        stateFlowImpl.getClass();
        stateFlowImpl.updateState(null, biometricPromptView);
        PromptRepositoryImpl promptRepositoryImpl = promptSelectorInteractorImpl.promptRepository;
        if (((PromptKind) promptRepositoryImpl.promptKind.$$delegate_0.getValue()).isBiometric()) {
            BiometricModalities biometricModalities = ((PromptKind.Biometric) promptRepositoryImpl.promptKind.$$delegate_0.getValue()).activeModalities;
        }
        Object value = promptRepositoryImpl.promptInfo.$$delegate_0.getValue();
        value.getClass();
        Object value2 = promptRepositoryImpl.userId.$$delegate_0.getValue();
        value2.getClass();
        int iIntValue = ((Number) value2).intValue();
        Object value3 = promptRepositoryImpl.requestId.$$delegate_0.getValue();
        value3.getClass();
        long jLongValue = ((Number) value3).longValue();
        BiometricModalities biometricModalities2 = (BiometricModalities) promptRepositoryImpl.modalities.$$delegate_0.getValue();
        Object value4 = promptRepositoryImpl.challenge.$$delegate_0.getValue();
        value4.getClass();
        long jLongValue2 = ((Number) value4).longValue();
        Object value5 = promptRepositoryImpl.opPackageName.$$delegate_0.getValue();
        value5.getClass();
        promptSelectorInteractorImpl.setPrompt((PromptInfo) value, iIntValue, jLongValue, biometricModalities2, jLongValue2, (String) value5, true, false, true);
        promptSelectorInteractorImpl.logEvent(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object showAuthenticated(com.android.systemui.biometrics.shared.model.BiometricModality r18, long r19, java.lang.String r21, kotlin.coroutines.jvm.internal.ContinuationImpl r22) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.biometrics.ui.viewmodel.PromptViewModel.showAuthenticated(com.android.systemui.biometrics.shared.model.BiometricModality, long, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final void showHelp(String str) {
        StateFlowImpl stateFlowImpl = this._isAuthenticated;
        if (!((PromptAuthState) stateFlowImpl.getValue()).isAuthenticated) {
            Boolean bool = Boolean.FALSE;
            StateFlowImpl stateFlowImpl2 = this._isAuthenticating;
            stateFlowImpl2.getClass();
            stateFlowImpl2.updateState(null, bool);
            PromptAuthState promptAuthState = new PromptAuthState(false, (BiometricModality) null, false, 14);
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, promptAuthState);
        }
        Object help = !StringsKt.isBlank(str) ? new PromptMessage.Help(str) : PromptMessage.Empty.INSTANCE;
        StateFlowImpl stateFlowImpl3 = this._message;
        stateFlowImpl3.getClass();
        stateFlowImpl3.updateState(null, help);
        Boolean bool2 = Boolean.TRUE;
        StateFlowImpl stateFlowImpl4 = this._forceMediumSize;
        stateFlowImpl4.getClass();
        stateFlowImpl4.updateState(null, bool2);
        Job job = this.messageJob;
        if (job != null) {
            job.cancel(null);
        }
        this.messageJob = null;
    }
}
