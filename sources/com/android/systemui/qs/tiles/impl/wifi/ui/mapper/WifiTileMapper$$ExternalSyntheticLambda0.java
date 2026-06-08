package com.android.systemui.qs.tiles.impl.wifi.ui.mapper;

import android.widget.Switch;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.wifi.domain.model.WifiTileModel;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WifiTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ WifiTileMapper f$0;
    public /* synthetic */ WifiTileModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WifiTileMapper wifiTileMapper = this.f$0;
        WifiTileModel wifiTileModel = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        builder.label = wifiTileMapper.resources.getString(R.string.quick_settings_wifi_label);
        builder.expandedAccessibilityClass = Reflection.getOrCreateKotlinClass(Switch.class);
        CharSequence secondaryLabel = wifiTileModel.getSecondaryLabel() != null ? wifiTileModel.getSecondaryLabel() : null;
        builder.secondaryLabel = secondaryLabel;
        builder.stateDescription = secondaryLabel;
        builder.contentDescription = ((Object) builder.label) + "," + ((Object) secondaryLabel);
        builder.icon = new Icon.Loaded(wifiTileMapper.resources.getDrawable(wifiTileModel.getIcon().resId, wifiTileMapper.theme), (ContentDescription) null, Integer.valueOf(wifiTileModel.getIcon().resId), 8);
        builder.activationState = wifiTileModel instanceof WifiTileModel.Active ? QSTileState.ActivationState.ACTIVE : QSTileState.ActivationState.INACTIVE;
        builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK, QSTileState.UserAction.TOGGLE_CLICK});
        return Unit.INSTANCE;
    }
}
