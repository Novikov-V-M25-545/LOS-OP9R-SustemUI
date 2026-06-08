package com.android.systemui.volume.panel.component.spatialaudio.ui.composable;

import com.android.systemui.volume.panel.component.spatial.ui.viewmodel.SpatialAudioButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SpatialAudioPopup$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ SpatialAudioPopup f$0;
    public /* synthetic */ SpatialAudioButtonViewModel f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.viewModel.setEnabled(this.f$1.model);
        return Unit.INSTANCE;
    }
}
