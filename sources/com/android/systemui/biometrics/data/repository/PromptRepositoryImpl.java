package com.android.systemui.biometrics.data.repository;

import com.android.systemui.biometrics.AuthController;
import com.android.systemui.biometrics.shared.model.BiometricModalities;
import com.android.systemui.biometrics.shared.model.PromptKind;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PromptRepositoryImpl {
    public final StateFlowImpl _challenge;
    public final PromptRepositoryImpl$special$$inlined$map$1 _isConfirmationRequired;
    public final StateFlowImpl _modalities;
    public final StateFlowImpl _opPackageName;
    public final StateFlowImpl _promptInfo;
    public final StateFlowImpl _promptKind;
    public final StateFlowImpl _requestId;
    public final StateFlowImpl _userId;
    public final AuthController authController;
    public final ReadonlyStateFlow challenge;
    public final FaceSettingsRepositoryImpl faceSettings;
    public final PromptRepositoryImpl$special$$inlined$map$1 fallbackOptions;
    public final Flow isConfirmationRequired;
    public final Flow isShowing = FlowConflatedKt.conflatedCallbackFlow(new PromptRepositoryImpl$isShowing$1(this, null));
    public final ReadonlyStateFlow modalities;
    public final ReadonlyStateFlow opPackageName;
    public final ReadonlyStateFlow promptInfo;
    public final ReadonlyStateFlow promptKind;
    public final ReadonlyStateFlow requestId;
    public final ReadonlyStateFlow userId;

    public PromptRepositoryImpl(FaceSettingsRepositoryImpl faceSettingsRepositoryImpl, AuthController authController) {
        this.faceSettings = faceSettingsRepositoryImpl;
        this.authController = authController;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._promptInfo = stateFlowImplMutableStateFlow;
        ReadonlyStateFlow readonlyStateFlow = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
        this.promptInfo = readonlyStateFlow;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(new BiometricModalities(null, null));
        this._modalities = stateFlowImplMutableStateFlow2;
        this.modalities = new ReadonlyStateFlow(stateFlowImplMutableStateFlow2);
        StateFlowImpl stateFlowImplMutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this._challenge = stateFlowImplMutableStateFlow3;
        this.challenge = new ReadonlyStateFlow(stateFlowImplMutableStateFlow3);
        StateFlowImpl stateFlowImplMutableStateFlow4 = StateFlowKt.MutableStateFlow(null);
        this._userId = stateFlowImplMutableStateFlow4;
        this.userId = new ReadonlyStateFlow(stateFlowImplMutableStateFlow4);
        StateFlowImpl stateFlowImplMutableStateFlow5 = StateFlowKt.MutableStateFlow(null);
        this._requestId = stateFlowImplMutableStateFlow5;
        this.requestId = new ReadonlyStateFlow(stateFlowImplMutableStateFlow5);
        StateFlowImpl stateFlowImplMutableStateFlow6 = StateFlowKt.MutableStateFlow(PromptKind.None.INSTANCE);
        this._promptKind = stateFlowImplMutableStateFlow6;
        this.promptKind = new ReadonlyStateFlow(stateFlowImplMutableStateFlow6);
        StateFlowImpl stateFlowImplMutableStateFlow7 = StateFlowKt.MutableStateFlow(null);
        this._opPackageName = stateFlowImplMutableStateFlow7;
        this.opPackageName = new ReadonlyStateFlow(stateFlowImplMutableStateFlow7);
        PromptRepositoryImpl$special$$inlined$map$1 promptRepositoryImpl$special$$inlined$map$1 = new PromptRepositoryImpl$special$$inlined$map$1(0);
        promptRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.fallbackOptions = promptRepositoryImpl$special$$inlined$map$1;
        PromptRepositoryImpl$special$$inlined$map$2 promptRepositoryImpl$special$$inlined$map$2 = new PromptRepositoryImpl$special$$inlined$map$2();
        promptRepositoryImpl$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlowImplMutableStateFlow4;
        promptRepositoryImpl$special$$inlined$map$2.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.transformLatest(FlowKt.distinctUntilChanged(promptRepositoryImpl$special$$inlined$map$2), new PromptRepositoryImpl$special$$inlined$flatMapLatest$1(3, null)));
        PromptRepositoryImpl$special$$inlined$map$1 promptRepositoryImpl$special$$inlined$map$12 = new PromptRepositoryImpl$special$$inlined$map$1(1);
        promptRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowImplMutableStateFlow;
        VarHandle.storeStoreFence();
        this._isConfirmationRequired = promptRepositoryImpl$special$$inlined$map$12;
        this.isConfirmationRequired = FlowKt.distinctUntilChanged(FlowKt.flowCombine(promptRepositoryImpl$special$$inlined$map$12, flowDistinctUntilChanged, new PromptRepositoryImpl$isConfirmationRequired$1(3, null)));
    }
}
