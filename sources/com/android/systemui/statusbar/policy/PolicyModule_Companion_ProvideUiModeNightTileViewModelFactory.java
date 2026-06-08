package com.android.systemui.statusbar.policy;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl;
import com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor.UiModeNightTileDataInteractor;
import com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor.UiModeNightTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.uimodenight.ui.mapper.UiModeNightTileMapper;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PolicyModule_Companion_ProvideUiModeNightTileViewModelFactory implements Provider {
    public static QSTileViewModelImpl provideUiModeNightTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, UiModeNightTileMapper uiModeNightTileMapper, UiModeNightTileDataInteractor uiModeNightTileDataInteractor, UiModeNightTileUserActionInteractor uiModeNightTileUserActionInteractor) {
        return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("dark"), uiModeNightTileUserActionInteractor, uiModeNightTileDataInteractor, uiModeNightTileMapper, null);
    }
}
