package com.android.systemui.qs.panels.domain.interactor;

import com.android.internal.logging.UiEventLogger;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SizedTilesResetInteractor {
    public final CurrentTilesInteractor currentTilesInteractor;
    public final IconTilesInteractor iconTilesInteractor;
    public final UiEventLogger uiEventLogger;

    public SizedTilesResetInteractor(CurrentTilesInteractor currentTilesInteractor, IconTilesInteractor iconTilesInteractor, UiEventLogger uiEventLogger) {
        this.currentTilesInteractor = currentTilesInteractor;
        this.iconTilesInteractor = iconTilesInteractor;
        this.uiEventLogger = uiEventLogger;
    }
}
