package com.android.systemui.communal.ui.compose;

import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalTouchableSurfaceKt$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CommunalViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        CommunalViewModel communalViewModel = this.f$0;
        switch (i) {
            case 0:
                BaseCommunalViewModel.changeScene$default(communalViewModel, CommunalScenes.Blank, "closed by accessibility", null, 12);
                break;
            default:
                communalViewModel.onOpenWidgetEditor(false);
                break;
        }
        return Boolean.TRUE;
    }
}
