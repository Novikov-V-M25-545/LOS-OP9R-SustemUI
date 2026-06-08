package com.android.systemui.communal.ui.compose;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda13 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ int f$2;

    public /* synthetic */ CommunalHubKt$$ExternalSyntheticLambda13(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                LazyGridState lazyGridState = (LazyGridState) this.f$0;
                BaseCommunalViewModel baseCommunalViewModel = (BaseCommunalViewModel) this.f$1;
                int i = this.f$2;
                ((Integer) obj2).intValue();
                CommunalHubKt.ObserveScrollEffect(lazyGridState, baseCommunalViewModel, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                BaseCommunalViewModel baseCommunalViewModel2 = (BaseCommunalViewModel) this.f$1;
                Function2 function2 = (Function2) this.f$0;
                int i2 = this.f$2;
                ((Integer) obj2).intValue();
                CommunalHubKt.AccessibilityContainer(baseCommunalViewModel2, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            default:
                CommunalContentModel.WidgetContent.PendingWidget pendingWidget = (CommunalContentModel.WidgetContent.PendingWidget) this.f$0;
                Modifier modifier = (Modifier) this.f$1;
                int i3 = this.f$2;
                ((Integer) obj2).getClass();
                CommunalHubKt.PendingWidgetPlaceholder(pendingWidget, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
