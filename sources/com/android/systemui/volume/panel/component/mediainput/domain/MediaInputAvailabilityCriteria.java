package com.android.systemui.volume.panel.component.mediainput.domain;

import com.android.systemui.volume.dialog.domain.interactor.DesktopAudioTileDetailsFeatureInteractor;
import com.android.systemui.volume.panel.domain.ComponentAvailabilityCriteria;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaInputAvailabilityCriteria implements ComponentAvailabilityCriteria {
    public DesktopAudioTileDetailsFeatureInteractor desktopAudioTileDetailsFeatureInteractor;

    @Override // com.android.systemui.volume.panel.domain.ComponentAvailabilityCriteria
    public final Flow isAvailable() {
        this.desktopAudioTileDetailsFeatureInteractor.getClass();
        return FlowKt.flowOf(Boolean.FALSE);
    }
}
