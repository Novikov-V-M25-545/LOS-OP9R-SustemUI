package com.android.systemui.statusbar.policy;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl;
import com.android.systemui.qs.tiles.impl.work.domain.interactor.WorkModeTileDataInteractor;
import com.android.systemui.qs.tiles.impl.work.domain.interactor.WorkModeTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.work.ui.mapper.WorkModeTileMapper;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PolicyModule_Companion_ProvideWorkModeTileViewModelFactory implements Provider {
    public static QSTileViewModelImpl provideWorkModeTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, WorkModeTileMapper workModeTileMapper, WorkModeTileDataInteractor workModeTileDataInteractor, WorkModeTileUserActionInteractor workModeTileUserActionInteractor) {
        return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("work"), workModeTileUserActionInteractor, workModeTileDataInteractor, workModeTileMapper, null);
    }
}
