package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.MutableState;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.animation.Expandable;
import com.android.systemui.haptics.msdl.qs.TileHapticsViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.BounceableTileViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.TileUiState;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda5 implements Function0 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ BounceableTileViewModel f$10;
    public /* synthetic */ MutableState f$11;
    public /* synthetic */ MutableState f$12;
    public /* synthetic */ TileViewModel f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ boolean f$4;
    public /* synthetic */ Expandable f$5;
    public /* synthetic */ TileHapticsViewModel f$6;
    public /* synthetic */ CoroutineScope f$7;
    public /* synthetic */ Function1 f$8;
    public /* synthetic */ boolean f$9;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z = this.f$0;
        TileViewModel tileViewModel = this.f$2;
        boolean z2 = this.f$3;
        boolean z3 = this.f$4;
        Expandable expandable = this.f$5;
        TileHapticsViewModel tileHapticsViewModel = this.f$6;
        CoroutineScope coroutineScope = this.f$7;
        Function1 function1 = this.f$8;
        boolean z4 = this.f$9;
        BounceableTileViewModel bounceableTileViewModel = this.f$10;
        MutableState mutableState = this.f$11;
        MutableState mutableState2 = this.f$12;
        if (z) {
            if (z2 && z3) {
                tileViewModel.tile.secondaryClick(null);
            } else {
                tileViewModel.tile.click(expandable);
            }
            if (tileHapticsViewModel != null) {
                TileHapticsViewModel.TileInteractionState tileInteractionState = TileHapticsViewModel.TileInteractionState.CLICKED;
                StateFlowImpl stateFlowImpl = tileHapticsViewModel.tileInteractionState;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, tileInteractionState);
            }
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new TileKt$Tile$3$3$2$1$1(z4, bounceableTileViewModel, z2, mutableState, null), 7);
            if (((TileUiState) mutableState2.getValue()).accessibilityUiState.toggleableState != null && z2) {
                function1.invoke(tileViewModel.spec);
            }
        }
        return Unit.INSTANCE;
    }
}
