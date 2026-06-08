package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.qs.panels.ui.viewmodel.BounceableTileViewModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda11 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BounceableTileViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float fFloatValue;
        int i = this.$r8$classId;
        BounceableTileViewModel bounceableTileViewModel = this.f$0;
        switch (i) {
            case 0:
                fFloatValue = ((Number) bounceableTileViewModel.animatableIconBounceScale.internalState.value$delegate.getValue()).floatValue();
                break;
            default:
                fFloatValue = ((Number) bounceableTileViewModel.animatableTextBounceScale.internalState.value$delegate.getValue()).floatValue();
                break;
        }
        return Float.valueOf(fFloatValue);
    }
}
