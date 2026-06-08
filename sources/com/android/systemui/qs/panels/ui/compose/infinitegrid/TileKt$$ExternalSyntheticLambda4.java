package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.animation.Expandable;
import com.android.systemui.haptics.msdl.qs.TileHapticsViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ TileHapticsViewModel f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ TileViewModel f$2;
    public /* synthetic */ Expandable f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TileHapticsViewModel tileHapticsViewModel = this.f$0;
        boolean z = this.f$1;
        TileViewModel tileViewModel = this.f$2;
        Expandable expandable = this.f$3;
        if (tileHapticsViewModel != null) {
            TileHapticsViewModel.TileInteractionState tileInteractionState = TileHapticsViewModel.TileInteractionState.LONG_CLICKED;
            StateFlowImpl stateFlowImpl = tileHapticsViewModel.tileInteractionState;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, tileInteractionState);
        }
        if (z) {
            tileViewModel.tile.longClick(expandable);
        } else {
            tileViewModel.tile.click(expandable);
        }
        return Unit.INSTANCE;
    }
}
