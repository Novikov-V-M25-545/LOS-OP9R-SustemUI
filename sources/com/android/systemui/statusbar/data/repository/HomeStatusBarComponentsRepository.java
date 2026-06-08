package com.android.systemui.statusbar.data.repository;

import com.android.systemui.statusbar.core.StatusBarInitializer;
import com.android.systemui.statusbar.phone.fragment.dagger.HomeStatusBarComponent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HomeStatusBarComponentsRepository implements StatusBarInitializer.StatusBarViewLifecycleListener {
    public final StateFlowImpl _componentsByDisplayId;
    public final ReadonlyStateFlow componentsByDisplayId;

    public HomeStatusBarComponentsRepository() {
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        this._componentsByDisplayId = stateFlowImplMutableStateFlow;
        this.componentsByDisplayId = new ReadonlyStateFlow(stateFlowImplMutableStateFlow);
    }

    @Override // com.android.systemui.statusbar.core.StatusBarInitializer.StatusBarViewLifecycleListener
    public final void onStatusBarViewDestroyed(HomeStatusBarComponent homeStatusBarComponent) {
        StateFlowImpl stateFlowImpl = this._componentsByDisplayId;
        Map map = (Map) stateFlowImpl.getValue();
        Integer numValueOf = Integer.valueOf(homeStatusBarComponent.getDisplayId());
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        linkedHashMap.remove(numValueOf);
        stateFlowImpl.setValue(MapsKt.optimizeReadOnlyMap(linkedHashMap));
    }

    @Override // com.android.systemui.statusbar.core.StatusBarInitializer.StatusBarViewLifecycleListener
    public final void onStatusBarViewInitialized(HomeStatusBarComponent homeStatusBarComponent) {
        StateFlowImpl stateFlowImpl = this._componentsByDisplayId;
        stateFlowImpl.setValue(MapsKt.plus((Map) stateFlowImpl.getValue(), new Pair(Integer.valueOf(homeStatusBarComponent.getDisplayId()), homeStatusBarComponent)));
    }
}
