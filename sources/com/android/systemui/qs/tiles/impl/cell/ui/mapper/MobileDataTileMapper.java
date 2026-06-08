package com.android.systemui.qs.tiles.impl.cell.ui.mapper;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.cell.domain.model.MobileDataTileModel;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileDataTileMapper implements QSTileDataToStateMapper {
    public Context context;
    public Handler handler;
    public Resources resources;
    public Resources.Theme theme;

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public final QSTileState map(QSTileConfig qSTileConfig, Object obj) {
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig qSTileUIConfig = qSTileConfig.uiConfig;
        MobileDataTileMapper$$ExternalSyntheticLambda0 mobileDataTileMapper$$ExternalSyntheticLambda0 = new MobileDataTileMapper$$ExternalSyntheticLambda0();
        mobileDataTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        mobileDataTileMapper$$ExternalSyntheticLambda0.f$1 = (MobileDataTileModel) obj;
        VarHandle.storeStoreFence();
        return QSTileState.Companion.build(resources, theme, qSTileUIConfig, mobileDataTileMapper$$ExternalSyntheticLambda0);
    }
}
