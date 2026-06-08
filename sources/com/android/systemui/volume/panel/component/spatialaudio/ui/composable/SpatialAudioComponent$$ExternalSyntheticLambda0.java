package com.android.systemui.volume.panel.component.spatialaudio.ui.composable;

import com.android.systemui.volume.panel.component.spatial.domain.model.SpatialAudioEnabledModel;
import com.android.systemui.volume.panel.component.spatial.ui.viewmodel.SpatialAudioViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SpatialAudioComponent$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SpatialAudioComponent f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SpatialAudioViewModel spatialAudioViewModel = this.f$0.viewModel;
        if (((Boolean) obj).booleanValue()) {
            spatialAudioViewModel.setEnabled(SpatialAudioEnabledModel.SpatialAudioEnabled.Companion.$$INSTANCE);
        } else {
            spatialAudioViewModel.setEnabled(SpatialAudioEnabledModel.Disabled.INSTANCE);
        }
        return Unit.INSTANCE;
    }
}
