package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda26 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ CommunalHubKt$$ExternalSyntheticLambda26(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((Function0) obj).invoke();
                break;
            case 1:
                ((BaseCommunalViewModel) obj).onOpenWidgetEditor(true);
                break;
            default:
                LazyGridState lazyGridState = (LazyGridState) obj;
                return new Pair(Integer.valueOf(lazyGridState.scrollPosition.index$delegate.getIntValue()), Integer.valueOf(lazyGridState.scrollPosition.scrollOffset$delegate.getIntValue()));
        }
        return Unit.INSTANCE;
    }
}
