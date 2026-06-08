package com.android.systemui.volume.panel.component.anc.domain;

import com.android.systemui.volume.panel.component.anc.domain.interactor.AncSliceInteractor;
import com.android.systemui.volume.panel.domain.ComponentAvailabilityCriteria;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AncAvailabilityCriteria implements ComponentAvailabilityCriteria {
    public AncSliceInteractor ancSliceInteractor;

    @Override // com.android.systemui.volume.panel.domain.ComponentAvailabilityCriteria
    public final Flow isAvailable() {
        ReadonlyStateFlow readonlyStateFlow = this.ancSliceInteractor.ancSlices;
        AncAvailabilityCriteria$isAvailable$$inlined$map$1 ancAvailabilityCriteria$isAvailable$$inlined$map$1 = new AncAvailabilityCriteria$isAvailable$$inlined$map$1();
        ancAvailabilityCriteria$isAvailable$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        return ancAvailabilityCriteria$isAvailable$$inlined$map$1;
    }
}
