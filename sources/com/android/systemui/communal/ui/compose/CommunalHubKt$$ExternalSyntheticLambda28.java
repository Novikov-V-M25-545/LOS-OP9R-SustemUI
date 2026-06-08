package com.android.systemui.communal.ui.compose;

import androidx.compose.material3.SheetState;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.ui.viewmodel.CommunalEditModeViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda28 implements Function1 {
    public /* synthetic */ SheetState f$0;
    public /* synthetic */ BaseCommunalViewModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SheetState sheetState = this.f$0;
        BaseCommunalViewModel baseCommunalViewModel = this.f$1;
        if (!sheetState.isVisible()) {
            ((CommunalEditModeViewModel) baseCommunalViewModel).communalInteractor.setDisclaimerDismissed();
        }
        return Unit.INSTANCE;
    }
}
