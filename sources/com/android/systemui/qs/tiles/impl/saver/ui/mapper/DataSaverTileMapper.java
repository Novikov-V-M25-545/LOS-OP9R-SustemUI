package com.android.systemui.qs.tiles.impl.saver.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.saver.domain.model.DataSaverTileModel;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DataSaverTileMapper implements QSTileDataToStateMapper {
    public Resources resources;
    public Resources.Theme theme;

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public final QSTileState map(QSTileConfig qSTileConfig, Object obj) {
        boolean z = ((DataSaverTileModel) obj).isEnabled;
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig qSTileUIConfig = qSTileConfig.uiConfig;
        DataSaverTileMapper$$ExternalSyntheticLambda0 dataSaverTileMapper$$ExternalSyntheticLambda0 = new DataSaverTileMapper$$ExternalSyntheticLambda0();
        dataSaverTileMapper$$ExternalSyntheticLambda0.f$0 = z;
        dataSaverTileMapper$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return QSTileState.Companion.build(resources, theme, qSTileUIConfig, dataSaverTileMapper$$ExternalSyntheticLambda0);
    }
}
