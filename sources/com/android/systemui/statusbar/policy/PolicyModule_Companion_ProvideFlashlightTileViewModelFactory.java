package com.android.systemui.statusbar.policy;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl;
import com.android.systemui.qs.tiles.impl.flashlight.domain.interactor.FlashlightTileDataInteractor;
import com.android.systemui.qs.tiles.impl.flashlight.domain.interactor.FlashlightTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.flashlight.ui.mapper.FlashlightTileMapper;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PolicyModule_Companion_ProvideFlashlightTileViewModelFactory implements Provider {
    public static QSTileViewModelImpl provideFlashlightTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, FlashlightTileMapper flashlightTileMapper, FlashlightTileDataInteractor flashlightTileDataInteractor, FlashlightTileUserActionInteractor flashlightTileUserActionInteractor) {
        return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("flashlight"), flashlightTileUserActionInteractor, flashlightTileDataInteractor, flashlightTileMapper, null);
    }
}
