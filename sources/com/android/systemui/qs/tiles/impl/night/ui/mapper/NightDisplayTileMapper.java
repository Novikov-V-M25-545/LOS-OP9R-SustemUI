package com.android.systemui.qs.tiles.impl.night.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.qs.tiles.base.shared.logging.QSTileLogger;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.night.domain.model.NightDisplayTileModel;
import java.lang.invoke.VarHandle;
import java.time.format.DateTimeFormatter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NightDisplayTileMapper implements QSTileDataToStateMapper {
    public static final DateTimeFormatter formatter12Hour = DateTimeFormatter.ofPattern("hh:mm a");
    public static final DateTimeFormatter formatter24Hour = DateTimeFormatter.ofPattern("HH:mm");
    public static final TileSpec spec = TileSpec.Companion.create("night");
    public QSTileLogger logger;
    public Resources resources;
    public Resources.Theme theme;

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public final QSTileState map(QSTileConfig qSTileConfig, Object obj) {
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig qSTileUIConfig = qSTileConfig.uiConfig;
        NightDisplayTileMapper$$ExternalSyntheticLambda0 nightDisplayTileMapper$$ExternalSyntheticLambda0 = new NightDisplayTileMapper$$ExternalSyntheticLambda0();
        nightDisplayTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        nightDisplayTileMapper$$ExternalSyntheticLambda0.f$1 = (NightDisplayTileModel) obj;
        VarHandle.storeStoreFence();
        return QSTileState.Companion.build(resources, theme, qSTileUIConfig, nightDisplayTileMapper$$ExternalSyntheticLambda0);
    }
}
