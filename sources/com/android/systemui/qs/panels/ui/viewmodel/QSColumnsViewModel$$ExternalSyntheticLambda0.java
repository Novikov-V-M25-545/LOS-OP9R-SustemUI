package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSColumnsViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ QSColumnsViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        QSColumnsViewModel qSColumnsViewModel = this.f$0;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = qSColumnsViewModel.columnsWithoutMedia$delegate;
        MediaInRowInLandscapeViewModel mediaInRowInLandscapeViewModel = qSColumnsViewModel.mediaInRowInLandscapeViewModel;
        return Integer.valueOf((mediaInRowInLandscapeViewModel == null || !mediaInRowInLandscapeViewModel.getShouldMediaShowInRow()) ? ((Number) parcelableSnapshotMutableState.getValue()).intValue() : ((Number) parcelableSnapshotMutableState.getValue()).intValue() / 2);
    }
}
