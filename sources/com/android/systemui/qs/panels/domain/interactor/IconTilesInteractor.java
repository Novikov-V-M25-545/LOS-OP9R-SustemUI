package com.android.systemui.qs.panels.domain.interactor;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.qs.panels.data.repository.DefaultLargeTilesRepositoryImpl;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IconTilesInteractor {
    public final CurrentTilesInteractor currentTilesInteractor;
    public final ReadonlyStateFlow largeTilesSpecs;
    public final LogBuffer logBuffer;
    public final QSPreferencesInteractor preferencesInteractor;
    public final DefaultLargeTilesRepositoryImpl repo;
    public final UiEventLogger uiEventLogger;

    public IconTilesInteractor(DefaultLargeTilesRepositoryImpl defaultLargeTilesRepositoryImpl, CurrentTilesInteractor currentTilesInteractor, QSPreferencesInteractor qSPreferencesInteractor, UiEventLogger uiEventLogger, LogBuffer logBuffer, CoroutineScope coroutineScope) {
        this.repo = defaultLargeTilesRepositoryImpl;
        this.currentTilesInteractor = currentTilesInteractor;
        this.preferencesInteractor = qSPreferencesInteractor;
        this.uiEventLogger = uiEventLogger;
        this.logBuffer = logBuffer;
        this.largeTilesSpecs = FlowKt.stateIn(FlowKt.onEach(qSPreferencesInteractor.largeTilesSpecs, new IconTilesInteractor$largeTilesSpecs$1(this, null)), coroutineScope, SharingStarted.Companion.Eagerly, defaultLargeTilesRepositoryImpl.defaultLargeTiles);
    }
}
