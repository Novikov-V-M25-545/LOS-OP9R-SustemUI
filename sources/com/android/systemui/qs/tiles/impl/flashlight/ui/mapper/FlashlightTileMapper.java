package com.android.systemui.qs.tiles.impl.flashlight.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FlashlightTileMapper implements QSTileDataToStateMapper {
    public Resources res;
    public Resources.Theme theme;

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public final QSTileState map(QSTileConfig qSTileConfig, Object obj) {
        Resources resources = this.res;
        Resources.Theme theme = this.theme;
        QSTileUIConfig qSTileUIConfig = qSTileConfig.uiConfig;
        FlashlightTileMapper$$ExternalSyntheticLambda0 flashlightTileMapper$$ExternalSyntheticLambda0 = new FlashlightTileMapper$$ExternalSyntheticLambda0();
        flashlightTileMapper$$ExternalSyntheticLambda0.f$0 = (FlashlightModel) obj;
        flashlightTileMapper$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return QSTileState.Companion.build(resources, theme, qSTileUIConfig, flashlightTileMapper$$ExternalSyntheticLambda0);
    }
}
