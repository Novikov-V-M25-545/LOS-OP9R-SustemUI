package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.qs.QSEditEvent;
import com.android.systemui.qs.panels.domain.interactor.IconTilesInteractor;
import com.android.systemui.qs.panels.domain.interactor.QSPreferencesInteractor;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.pipeline.shared.TileSpecKt;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class IconTilesViewModelImpl implements IconTilesViewModel {
    public final IconTilesInteractor interactor;
    public final ReadonlyStateFlow largeTiles;

    public IconTilesViewModelImpl(IconTilesInteractor iconTilesInteractor) {
        this.interactor = iconTilesInteractor;
        this.largeTiles = iconTilesInteractor.largeTilesSpecs;
    }

    @Override // com.android.systemui.qs.panels.ui.viewmodel.IconTilesViewModel
    public final StateFlow getLargeTiles() {
        return this.largeTiles;
    }

    @Override // com.android.systemui.qs.panels.ui.viewmodel.IconTilesViewModel
    public final boolean isIconTile(TileSpec tileSpec) {
        return !((Set) this.interactor.largeTilesSpecs.$$delegate_0.getValue()).contains(tileSpec);
    }

    @Override // com.android.systemui.qs.panels.ui.viewmodel.IconTilesViewModel
    public final void resize(TileSpec tileSpec, boolean z) {
        IconTilesInteractor iconTilesInteractor = this.interactor;
        QSPreferencesInteractor qSPreferencesInteractor = iconTilesInteractor.preferencesInteractor;
        ReadonlyStateFlow readonlyStateFlow = iconTilesInteractor.largeTilesSpecs;
        if (iconTilesInteractor.currentTilesInteractor.getCurrentTilesSpecs().contains(tileSpec)) {
            StateFlow stateFlow = readonlyStateFlow.$$delegate_0;
            StateFlow stateFlow2 = readonlyStateFlow.$$delegate_0;
            boolean zContains = ((Set) stateFlow.getValue()).contains(tileSpec);
            if (z && zContains) {
                qSPreferencesInteractor.setLargeTilesSpecs(SetsKt.minus((Set) stateFlow2.getValue(), tileSpec));
                iconTilesInteractor.uiEventLogger.log(QSEditEvent.QS_EDIT_RESIZE_SMALL, 0, TileSpecKt.getMetricSpec(tileSpec));
            } else {
                if (z || zContains) {
                    return;
                }
                qSPreferencesInteractor.setLargeTilesSpecs(SetsKt.plus((Set) stateFlow2.getValue(), tileSpec));
                iconTilesInteractor.uiEventLogger.log(QSEditEvent.QS_EDIT_RESIZE_LARGE, 0, TileSpecKt.getMetricSpec(tileSpec));
            }
        }
    }
}
