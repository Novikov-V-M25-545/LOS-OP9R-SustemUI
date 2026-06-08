package com.android.systemui.statusbar.policy;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl;
import com.android.systemui.qs.tiles.impl.location.domain.interactor.LocationTileDataInteractor;
import com.android.systemui.qs.tiles.impl.location.domain.interactor.LocationTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.location.ui.mapper.LocationTileMapper;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PolicyModule_Companion_ProvideLocationTileViewModelFactory implements Provider {
    public static QSTileViewModelImpl provideLocationTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, LocationTileMapper locationTileMapper, LocationTileDataInteractor locationTileDataInteractor, LocationTileUserActionInteractor locationTileUserActionInteractor) {
        return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("location"), locationTileUserActionInteractor, locationTileDataInteractor, locationTileMapper, null);
    }
}
