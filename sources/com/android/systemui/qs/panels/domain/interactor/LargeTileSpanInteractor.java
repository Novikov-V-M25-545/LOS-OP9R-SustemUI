package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.panels.data.repository.LargeTileSpanRepository;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LargeTileSpanInteractor {
    public final int defaultTileMaxWidth;
    public final Flow tileMaxWidth;
    public final Flow useExtraLargeTiles;

    public LargeTileSpanInteractor(LargeTileSpanRepository largeTileSpanRepository) {
        this.useExtraLargeTiles = largeTileSpanRepository.useExtraLargeTiles;
        this.tileMaxWidth = largeTileSpanRepository.tileMaxWidth;
        this.defaultTileMaxWidth = largeTileSpanRepository.defaultTileMaxWidth;
    }
}
