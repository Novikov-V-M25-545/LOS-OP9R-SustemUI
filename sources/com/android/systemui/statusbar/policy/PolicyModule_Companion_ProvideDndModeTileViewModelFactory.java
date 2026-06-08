package com.android.systemui.statusbar.policy;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl;
import com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesDndTileDataInteractor;
import com.android.systemui.qs.tiles.impl.modes.domain.interactor.ModesDndTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.modes.ui.ModesDndTileMapper;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PolicyModule_Companion_ProvideDndModeTileViewModelFactory implements Provider {
    public static QSTileViewModelImpl provideDndModeTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, ModesDndTileMapper modesDndTileMapper, ModesDndTileDataInteractor modesDndTileDataInteractor, ModesDndTileUserActionInteractor modesDndTileUserActionInteractor) {
        return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("modes_dnd"), modesDndTileUserActionInteractor, modesDndTileDataInteractor, modesDndTileMapper, null);
    }
}
