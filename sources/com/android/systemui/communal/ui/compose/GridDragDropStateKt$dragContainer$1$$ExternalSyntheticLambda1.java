package com.android.systemui.communal.ui.compose;

import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class GridDragDropStateKt$dragContainer$1$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GridDragDropState f$0;
    public /* synthetic */ BaseCommunalViewModel f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                GridDragDropState gridDragDropState = this.f$0;
                BaseCommunalViewModel baseCommunalViewModel = this.f$1;
                gridDragDropState.onDragInterrupted();
                baseCommunalViewModel.onReorderWidgetEnd();
                break;
            default:
                GridDragDropState gridDragDropState2 = this.f$0;
                BaseCommunalViewModel baseCommunalViewModel2 = this.f$1;
                gridDragDropState2.onDragInterrupted();
                baseCommunalViewModel2.onReorderWidgetCancel();
                break;
        }
        return Unit.INSTANCE;
    }
}
