package com.android.systemui.communal.ui.compose.section;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalPopupSection$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CommunalPopupSection f$0;

    public /* synthetic */ CommunalPopupSection$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        CommunalPopupSection communalPopupSection = this.f$0;
        switch (i) {
            case 0:
                communalPopupSection.viewModel.setCurrentPopupType(null);
                communalPopupSection.viewModel.onOpenWidgetEditor(false);
                break;
            default:
                communalPopupSection.viewModel.setCurrentPopupType(null);
                communalPopupSection.viewModel.setSelectedKey(null);
                break;
        }
        return Unit.INSTANCE;
    }
}
