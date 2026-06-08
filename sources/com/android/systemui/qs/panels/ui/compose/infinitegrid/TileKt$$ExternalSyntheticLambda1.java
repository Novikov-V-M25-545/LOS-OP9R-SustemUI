package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.haptics.msdl.qs.TileHapticsViewModel;
import com.android.systemui.haptics.msdl.qs.TileHapticsViewModelFactoryProvider;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ TileViewModel f$1;

    public /* synthetic */ TileKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                TileHapticsViewModelFactoryProvider tileHapticsViewModelFactoryProvider = (TileHapticsViewModelFactoryProvider) this.f$0;
                TileViewModel tileViewModel = this.f$1;
                DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass75 anonymousClass75 = tileHapticsViewModelFactoryProvider.tileHapticsViewModelFactory;
                if (anonymousClass75 != null) {
                    return anonymousClass75.create(tileViewModel);
                }
                return null;
            default:
                TileHapticsViewModel tileHapticsViewModel = (TileHapticsViewModel) this.f$0;
                TileViewModel tileViewModel2 = this.f$1;
                if (tileHapticsViewModel != null) {
                    TileHapticsViewModel.TileInteractionState tileInteractionState = TileHapticsViewModel.TileInteractionState.CLICKED;
                    StateFlowImpl stateFlowImpl = tileHapticsViewModel.tileInteractionState;
                    stateFlowImpl.getClass();
                    stateFlowImpl.updateState(null, tileInteractionState);
                }
                tileViewModel2.tile.secondaryClick(null);
                return Unit.INSTANCE;
        }
    }
}
