package com.android.systemui.volume.panel.component.anc.domain.interactor;

import com.android.systemui.volume.domain.interactor.AudioOutputInteractor;
import com.android.systemui.volume.panel.component.anc.data.repository.AncSliceRepositoryImpl;
import com.android.systemui.volume.panel.component.anc.domain.model.AncSlices;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AncSliceInteractor {
    public final AncSliceRepositoryImpl ancSliceRepository;
    public final ReadonlyStateFlow ancSlices;
    public final AudioOutputInteractor audioOutputInteractor;
    public final StateFlowImpl buttonSliceWidth;
    public final StateFlowImpl popupSliceWidth;

    public AncSliceInteractor(AudioOutputInteractor audioOutputInteractor, AncSliceRepositoryImpl ancSliceRepositoryImpl, CoroutineScope coroutineScope) {
        this.audioOutputInteractor = audioOutputInteractor;
        this.ancSliceRepository = ancSliceRepositoryImpl;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(1);
        this.buttonSliceWidth = stateFlowImplMutableStateFlow;
        StateFlowImpl stateFlowImplMutableStateFlow2 = StateFlowKt.MutableStateFlow(1);
        this.popupSliceWidth = stateFlowImplMutableStateFlow2;
        this.ancSlices = FlowKt.stateIn(FlowKt.flowCombine(FlowKt.transformLatest(stateFlowImplMutableStateFlow, new AncSliceInteractor$special$$inlined$flatMapLatest$1(null, this)), FlowKt.transformLatest(stateFlowImplMutableStateFlow2, new AncSliceInteractor$special$$inlined$flatMapLatest$2(null, this)), new AncSliceInteractor$ancSlices$3(3, null)), coroutineScope, SharingStarted.Companion.Eagerly, AncSlices.Unavailable.INSTANCE);
    }
}
