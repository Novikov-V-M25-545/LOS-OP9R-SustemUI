package com.android.systemui.dreams.homecontrols.system.domain.interactor;

import android.content.ComponentName;
import com.android.systemui.controls.dagger.ControlsComponent;
import com.android.systemui.controls.management.ControlsListingController;
import com.android.systemui.controls.panels.AuthorizedPanelsRepositoryImpl;
import com.android.systemui.controls.panels.SelectedComponentRepositoryImpl;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.EmptyFlow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HomeControlsComponentInteractor {
    public final ChannelFlowTransformLatest allAuthorizedPanels;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 allAvailableAndAuthorizedPanels;
    public final ControlsListingController controlsListingController;
    public final ReadonlyStateFlow panelComponent;
    public final SelectedComponentRepositoryImpl selectedComponentRepository;
    public final HomeControlsComponentInteractor$special$$inlined$map$1 selectedPanel;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PanelComponent {
        public ComponentName componentName;
        public ComponentName panelActivity;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PanelComponent)) {
                return false;
            }
            PanelComponent panelComponent = (PanelComponent) obj;
            return Intrinsics.areEqual(this.componentName, panelComponent.componentName) && Intrinsics.areEqual(this.panelActivity, panelComponent.panelActivity);
        }

        public final int hashCode() {
            return this.panelActivity.hashCode() + (this.componentName.hashCode() * 31);
        }

        public final String toString() {
            return "PanelComponent(componentName=" + this.componentName + ", panelActivity=" + this.panelActivity + ")";
        }
    }

    public HomeControlsComponentInteractor(SelectedComponentRepositoryImpl selectedComponentRepositoryImpl, ControlsComponent controlsComponent, AuthorizedPanelsRepositoryImpl authorizedPanelsRepositoryImpl, UserRepositoryImpl userRepositoryImpl, CoroutineScope coroutineScope) {
        this.selectedComponentRepository = selectedComponentRepositoryImpl;
        ControlsListingController controlsListingController = (ControlsListingController) controlsComponent.controlsListingController.orElse(null);
        this.controlsListingController = controlsListingController;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(userRepositoryImpl.selectedUserInfo, new HomeControlsComponentInteractor$special$$inlined$flatMapLatest$1(this, null));
        HomeControlsComponentInteractor$special$$inlined$map$1 homeControlsComponentInteractor$special$$inlined$map$1 = new HomeControlsComponentInteractor$special$$inlined$map$1();
        homeControlsComponentInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = channelFlowTransformLatestTransformLatest;
        VarHandle.storeStoreFence();
        this.selectedPanel = homeControlsComponentInteractor$special$$inlined$map$1;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest2 = FlowKt.transformLatest(userRepositoryImpl.selectedUserInfo, new HomeControlsComponentInteractor$special$$inlined$flatMapLatest$2(null, authorizedPanelsRepositoryImpl));
        this.allAuthorizedPanels = channelFlowTransformLatestTransformLatest2;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(controlsListingController == null ? EmptyFlow.INSTANCE : FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new HomeControlsComponentInteractor$allAvailableServices$1(this, null)), new HomeControlsComponentInteractor$allAvailableServices$2(this, null)), channelFlowTransformLatestTransformLatest2, new HomeControlsComponentInteractor$allAvailableAndAuthorizedPanels$1(3, null));
        this.allAvailableAndAuthorizedPanels = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        this.panelComponent = FlowKt.stateIn(FlowKt.flowCombine(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, homeControlsComponentInteractor$special$$inlined$map$1, new HomeControlsComponentInteractor$panelComponent$1(3, null)), coroutineScope, SharingStarted.Companion.Eagerly, null);
    }
}
