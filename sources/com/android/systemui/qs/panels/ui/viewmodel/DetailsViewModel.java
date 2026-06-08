package com.android.systemui.qs.panels.ui.viewmodel;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DetailsViewModel {
    public final ParcelableSnapshotMutableState _activeTileDetails = SnapshotStateKt.mutableStateOf$default(null);
    public final ShadeModeInteractorImpl shadeModeInteractor;

    public DetailsViewModel(CurrentTilesInteractor currentTilesInteractor, ShadeModeInteractorImpl shadeModeInteractorImpl) {
        this.shadeModeInteractor = shadeModeInteractorImpl;
    }
}
