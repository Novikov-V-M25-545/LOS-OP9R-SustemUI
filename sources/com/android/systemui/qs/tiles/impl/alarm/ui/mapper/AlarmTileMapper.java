package com.android.systemui.qs.tiles.impl.alarm.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.alarm.domain.model.AlarmTileModel;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import java.time.format.DateTimeFormatter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AlarmTileMapper implements QSTileDataToStateMapper {
    public static final DateTimeFormatter formatter12Hour = DateTimeFormatter.ofPattern("E hh:mm a");
    public static final DateTimeFormatter formatter24Hour = DateTimeFormatter.ofPattern("E HH:mm");
    public static final DateTimeFormatter formatterDateOnly = DateTimeFormatter.ofPattern("E MMM d");
    public SystemClock clock;
    public Resources resources;
    public Resources.Theme theme;

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public final QSTileState map(QSTileConfig qSTileConfig, Object obj) {
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig qSTileUIConfig = qSTileConfig.uiConfig;
        AlarmTileMapper$$ExternalSyntheticLambda0 alarmTileMapper$$ExternalSyntheticLambda0 = new AlarmTileMapper$$ExternalSyntheticLambda0();
        alarmTileMapper$$ExternalSyntheticLambda0.f$0 = (AlarmTileModel) obj;
        alarmTileMapper$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return QSTileState.Companion.build(resources, theme, qSTileUIConfig, alarmTileMapper$$ExternalSyntheticLambda0);
    }
}
