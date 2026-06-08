package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.MutableState;
import com.android.systemui.communal.domain.model.CommunalContentModel;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return Boolean.valueOf(((MutableState) this.f$0).getValue() != null || ((Boolean) ((MutableState) this.f$1).getValue()).booleanValue());
            case 1:
                ((BaseCommunalViewModel) this.f$0).setSelectedKey(((CommunalContentModel.WidgetContent.Widget) this.f$1).key);
                break;
            default:
                BaseCommunalViewModel baseCommunalViewModel = (BaseCommunalViewModel) this.f$0;
                baseCommunalViewModel.setSelectedKey(((CommunalContentModel.WidgetContent.Widget) this.f$1).key);
                baseCommunalViewModel.onOpenWidgetEditor(false);
                break;
        }
        return Unit.INSTANCE;
    }
}
