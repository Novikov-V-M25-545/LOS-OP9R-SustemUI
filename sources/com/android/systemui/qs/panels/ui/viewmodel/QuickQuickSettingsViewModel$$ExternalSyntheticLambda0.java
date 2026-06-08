package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.panels.shared.model.SizedTileImpl;
import com.android.systemui.qs.panels.shared.model.TileRowKt;
import com.android.systemui.qs.pipeline.domain.model.TileModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QuickQuickSettingsViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ QuickQuickSettingsViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        QuickQuickSettingsViewModel quickQuickSettingsViewModel = this.f$0;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = quickQuickSettingsViewModel.rowsWithoutMedia$delegate;
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = quickQuickSettingsViewModel.currentTiles$delegate;
        QSColumnsViewModel qSColumnsViewModel = quickQuickSettingsViewModel.qsColumnsViewModel;
        List<TileModel> list = (List) parcelableSnapshotMutableState2.getValue();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (TileModel tileModel : list) {
            QSTile qSTile = tileModel.tile;
            TileSpec tileSpec = tileModel.spec;
            arrayList.add(new SizedTileImpl(((Set) quickQuickSettingsViewModel.largeTiles$delegate.getValue()).contains(tileSpec) ? qSColumnsViewModel.getLargeSpan() : 1, new TileViewModel(qSTile, tileSpec)));
        }
        return CollectionsKt__IterablesKt.flatten(SequencesKt.toList(SequencesKt.take(TileRowKt.splitInRowsSequence(qSColumnsViewModel.getColumns(), arrayList), quickQuickSettingsViewModel.mediaInRowViewModel.getShouldMediaShowInRow() ? ((Number) parcelableSnapshotMutableState.getValue()).intValue() * 2 : ((Number) parcelableSnapshotMutableState.getValue()).intValue())));
    }
}
