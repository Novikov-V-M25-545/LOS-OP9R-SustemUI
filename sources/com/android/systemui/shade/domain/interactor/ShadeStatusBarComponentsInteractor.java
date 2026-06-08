package com.android.systemui.shade.domain.interactor;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.app.tracing.FlowTracing;
import com.android.app.tracing.TraceStateLogger;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.statusbar.data.repository.HomeStatusBarComponentsRepository;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StartedEagerly;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeStatusBarComponentsInteractor {
    public final ReadonlyStateFlow homeStatusBarComponent;
    public final FlowKt__TransformKt$withIndex$$inlined$unsafeFlow$1 ongoingActivityChipsViewModel;
    public final ReadonlyStateFlow phoneStatusBarViewController;

    public ShadeStatusBarComponentsInteractor(CoroutineScope coroutineScope, Lazy lazy, HomeStatusBarComponentsRepository homeStatusBarComponentsRepository, PerDisplayRepository perDisplayRepository) {
        StateFlowImpl stateFlowImplMutableStateFlow = ShadeWindowGoesAround.FLAG.isTrue() ? ((ShadeDisplaysInteractorImpl) lazy.get()).displayId : StateFlowKt.MutableStateFlow(0);
        FlowTracing flowTracing = FlowTracing.INSTANCE;
        FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1 flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach = FlowKt.onEach(FlowKt.flowCombine(stateFlowImplMutableStateFlow, homeStatusBarComponentsRepository.componentsByDisplayId, new ShadeStatusBarComponentsInteractor$homeStatusBarComponent$1(3, null)), new ShadeStatusBarComponentsInteractor$special$$inlined$traceEach$default$1(new TraceStateLogger(6, "ShadeStatusBarComponentsInteractor#homeStatusBarComponent", true), null));
        StartedEagerly startedEagerly = SharingStarted.Companion.Eagerly;
        ReadonlyStateFlow readonlyStateFlowStateIn = FlowKt.stateIn(flowKt__TransformKt$onEach$$inlined$unsafeTransform$1OnEach, coroutineScope, startedEagerly, null);
        this.homeStatusBarComponent = readonlyStateFlowStateIn;
        ShadeStatusBarComponentsInteractor$special$$inlined$map$1 shadeStatusBarComponentsInteractor$special$$inlined$map$1 = new ShadeStatusBarComponentsInteractor$special$$inlined$map$1();
        shadeStatusBarComponentsInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlowStateIn;
        VarHandle.storeStoreFence();
        this.phoneStatusBarViewController = FlowKt.stateIn(FlowKt.onEach(shadeStatusBarComponentsInteractor$special$$inlined$map$1, new ShadeStatusBarComponentsInteractor$special$$inlined$traceEach$default$2(new TraceStateLogger(6, "ShadeStatusBarComponentsInteractor#phoneStatusBarViewController", true), null)), coroutineScope, startedEagerly, null);
        ShadeStatusBarComponentsInteractor$special$$inlined$map$2 shadeStatusBarComponentsInteractor$special$$inlined$map$2 = new ShadeStatusBarComponentsInteractor$special$$inlined$map$2();
        shadeStatusBarComponentsInteractor$special$$inlined$map$2.$this_unsafeTransform$inlined = stateFlowImplMutableStateFlow;
        shadeStatusBarComponentsInteractor$special$$inlined$map$2.$perDisplaySubcomponentRepository$inlined = perDisplayRepository;
        VarHandle.storeStoreFence();
        this.ongoingActivityChipsViewModel = FlowKt.filterNotNull(shadeStatusBarComponentsInteractor$special$$inlined$map$2);
    }
}
