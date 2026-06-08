package com.android.systemui.qs.panels.domain.interactor;

import com.android.systemui.qs.panels.data.repository.TileSquishinessRepository;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileSquishinessInteractor {
    public final TileSquishinessRepository repository;
    public final ReadonlyStateFlow squishiness;

    public TileSquishinessInteractor(TileSquishinessRepository tileSquishinessRepository) {
        this.repository = tileSquishinessRepository;
        this.squishiness = tileSquishinessRepository.squishiness;
    }
}
