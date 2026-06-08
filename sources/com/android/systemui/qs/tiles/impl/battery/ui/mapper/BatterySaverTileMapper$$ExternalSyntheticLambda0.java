package com.android.systemui.qs.tiles.impl.battery.ui.mapper;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.battery.domain.model.BatterySaverTileModel$Standard;
import com.android.wm.shell.R;
import java.util.Collections;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BatterySaverTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ BatterySaverTileMapper f$0;
    public /* synthetic */ BatterySaverTileModel$Standard f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        BatterySaverTileMapper batterySaverTileMapper = this.f$0;
        BatterySaverTileModel$Standard batterySaverTileModel$Standard = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        String string = batterySaverTileMapper.resources.getString(R.string.battery_detail_switch_title);
        builder.label = string;
        builder.contentDescription = string;
        boolean z = batterySaverTileModel$Standard.isPowerSaving;
        int i = z ? R.drawable.qs_battery_saver_icon_on : R.drawable.qs_battery_saver_icon_off;
        builder.icon = new Icon.Loaded(batterySaverTileMapper.resources.getDrawable(i, batterySaverTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8);
        builder.sideViewIcon = QSTileState.SideViewIcon.None.INSTANCE;
        if (batterySaverTileModel$Standard.isPluggedIn) {
            builder.activationState = QSTileState.ActivationState.UNAVAILABLE;
            builder.supportedActions = Collections.singleton(QSTileState.UserAction.LONG_CLICK);
            builder.secondaryLabel = "";
        } else if (z) {
            builder.activationState = QSTileState.ActivationState.ACTIVE;
            builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
            builder.secondaryLabel = "";
        } else {
            builder.activationState = QSTileState.ActivationState.INACTIVE;
            builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
            builder.secondaryLabel = "";
        }
        return Unit.INSTANCE;
    }
}
