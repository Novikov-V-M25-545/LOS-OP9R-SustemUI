package com.android.systemui.screenrecord;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl;
import com.android.systemui.qs.tiles.impl.screenrecord.domain.interactor.ScreenRecordTileDataInteractor;
import com.android.systemui.qs.tiles.impl.screenrecord.domain.interactor.ScreenRecordTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.screenrecord.domain.ui.mapper.ScreenRecordTileMapper;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ScreenRecordModule_Companion_ProvideScreenRecordTileViewModelFactory implements Provider {
    public static QSTileViewModelImpl provideScreenRecordTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, ScreenRecordTileMapper screenRecordTileMapper, ScreenRecordTileDataInteractor screenRecordTileDataInteractor, ScreenRecordTileUserActionInteractor screenRecordTileUserActionInteractor) {
        return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("screenrecord"), screenRecordTileUserActionInteractor, screenRecordTileDataInteractor, screenRecordTileMapper, null);
    }
}
