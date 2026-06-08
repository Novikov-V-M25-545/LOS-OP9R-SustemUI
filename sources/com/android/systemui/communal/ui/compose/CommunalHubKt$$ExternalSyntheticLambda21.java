package com.android.systemui.communal.ui.compose;

import android.widget.RemoteViews;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda21 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;
    public /* synthetic */ Object f$2;
    public /* synthetic */ int f$3;

    public /* synthetic */ CommunalHubKt$$ExternalSyntheticLambda21(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                List list = (List) this.f$0;
                LazyGridState lazyGridState = (LazyGridState) this.f$1;
                BaseCommunalViewModel baseCommunalViewModel = (BaseCommunalViewModel) this.f$2;
                int i = this.f$3;
                ((Integer) obj2).intValue();
                CommunalHubKt.ObserveNewWidgetAddedEffect(list, lazyGridState, baseCommunalViewModel, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            case 1:
                BaseCommunalViewModel baseCommunalViewModel2 = (BaseCommunalViewModel) this.f$2;
                ContentScope contentScope = (ContentScope) this.f$0;
                Modifier modifier = (Modifier) this.f$1;
                int i2 = this.f$3;
                ((Integer) obj2).getClass();
                CommunalHubKt.Umo(baseCommunalViewModel2, contentScope, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
            default:
                RemoteViews.InteractionHandler interactionHandler = (RemoteViews.InteractionHandler) this.f$0;
                CommunalContentModel.Smartspace smartspace = (CommunalContentModel.Smartspace) this.f$1;
                Modifier modifier2 = (Modifier) this.f$2;
                int i3 = this.f$3;
                ((Integer) obj2).getClass();
                CommunalHubKt.SmartspaceContent(interactionHandler, smartspace, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
