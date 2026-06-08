package com.android.systemui.dreams.homecontrols.system;

import com.android.systemui.controls.settings.ControlsSettingsRepository;
import com.android.systemui.controls.settings.ControlsSettingsRepositoryImpl;
import com.android.systemui.dreams.homecontrols.shared.model.HomeControlsDataSource;
import com.android.systemui.dreams.homecontrols.system.domain.interactor.HomeControlsComponentInteractor;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LocalHomeControlsDataSourceDelegator implements HomeControlsDataSource {
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 componentInfo;

    public LocalHomeControlsDataSourceDelegator(HomeControlsComponentInteractor homeControlsComponentInteractor, ControlsSettingsRepository controlsSettingsRepository) {
        this.componentInfo = FlowKt.flowCombine(homeControlsComponentInteractor.panelComponent, ((ControlsSettingsRepositoryImpl) controlsSettingsRepository).allowActionOnTrivialControlsInLockscreen, new LocalHomeControlsDataSourceDelegator$componentInfo$1(3, null));
    }

    @Override // com.android.systemui.dreams.homecontrols.shared.model.HomeControlsDataSource
    public final Flow getComponentInfo() {
        return this.componentInfo;
    }
}
