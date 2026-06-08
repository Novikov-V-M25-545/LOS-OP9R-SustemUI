package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InfiniteGridLayout$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ InfiniteGridViewModel f$0;

    public /* synthetic */ InfiniteGridLayout$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        InfiniteGridViewModel infiniteGridViewModel = this.f$0;
        switch (i) {
            case 0:
                return infiniteGridViewModel.columnsWithMediaViewModelFactory.create(null, null);
            case 1:
                return infiniteGridViewModel.snapshotViewModelFactory.create();
            default:
                return infiniteGridViewModel.editTopBarActionsViewModelFactory.create();
        }
    }
}
