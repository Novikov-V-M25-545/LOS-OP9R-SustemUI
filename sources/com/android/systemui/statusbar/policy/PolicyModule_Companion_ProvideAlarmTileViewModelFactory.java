package com.android.systemui.statusbar.policy;

import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelFactory$Static;
import com.android.systemui.qs.tiles.base.ui.viewmodel.QSTileViewModelImpl;
import com.android.systemui.qs.tiles.impl.alarm.domain.interactor.AlarmTileDataInteractor;
import com.android.systemui.qs.tiles.impl.alarm.domain.interactor.AlarmTileUserActionInteractor;
import com.android.systemui.qs.tiles.impl.alarm.ui.mapper.AlarmTileMapper;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PolicyModule_Companion_ProvideAlarmTileViewModelFactory implements Provider {
    public static QSTileViewModelImpl provideAlarmTileViewModel(QSTileViewModelFactory$Static qSTileViewModelFactory$Static, AlarmTileMapper alarmTileMapper, AlarmTileDataInteractor alarmTileDataInteractor, AlarmTileUserActionInteractor alarmTileUserActionInteractor) {
        return qSTileViewModelFactory$Static.create(TileSpec.Companion.create("alarm"), alarmTileUserActionInteractor, alarmTileDataInteractor, alarmTileMapper, null);
    }
}
