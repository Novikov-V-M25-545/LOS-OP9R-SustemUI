package com.android.systemui.qs.panels.data.repository;

import android.content.res.Resources;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.common.ui.data.repository.ConfigurationRepositoryImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class LargeTileSpanRepository {
    public final int defaultTileMaxWidth = 2;
    public final Resources resources;
    public final Flow tileMaxWidth;
    public final Flow useExtraLargeTiles;

    public LargeTileSpanRepository(Resources resources, ConfigurationRepository configurationRepository) {
        this.resources = resources;
        ConfigurationRepositoryImpl configurationRepositoryImpl = (ConfigurationRepositoryImpl) configurationRepository;
        this.useExtraLargeTiles = FlowKt.distinctUntilChanged(FlowKt.mapLatest(FlowKt.onStart(configurationRepositoryImpl.onConfigurationChange, new LargeTileSpanRepository$special$$inlined$emitOnStart$1(2, null)), new LargeTileSpanRepository$useExtraLargeTiles$1(this, null)));
        this.tileMaxWidth = FlowKt.distinctUntilChanged(FlowKt.mapLatest(FlowKt.onStart(configurationRepositoryImpl.onConfigurationChange, new LargeTileSpanRepository$special$$inlined$emitOnStart$2(2, null)), new LargeTileSpanRepository$tileMaxWidth$1(this, null)));
    }
}
