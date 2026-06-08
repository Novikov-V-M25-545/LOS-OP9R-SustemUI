package com.android.systemui.qs.tiles.impl.sensorprivacy.ui.mapper;

import android.content.res.Resources;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.sensorprivacy.ui.model.SensorPrivacyTileResources;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SensorPrivacyToggleTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ SensorPrivacyToggleTileMapper f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SensorPrivacyToggleTileMapper sensorPrivacyToggleTileMapper = this.f$0;
        boolean z = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        Resources resources = sensorPrivacyToggleTileMapper.resources;
        SensorPrivacyTileResources sensorPrivacyTileResources = sensorPrivacyToggleTileMapper.sensorPrivacyTileResources;
        String string = resources.getString(sensorPrivacyTileResources.getTileLabelRes());
        builder.label = string;
        builder.contentDescription = string;
        builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
        int iconRes = sensorPrivacyTileResources.getIconRes(z);
        builder.icon = new Icon.Loaded(sensorPrivacyToggleTileMapper.resources.getDrawable(iconRes, sensorPrivacyToggleTileMapper.theme), (ContentDescription) null, Integer.valueOf(iconRes), 8);
        builder.sideViewIcon = QSTileState.SideViewIcon.None.INSTANCE;
        if (z) {
            builder.activationState = QSTileState.ActivationState.INACTIVE;
            builder.secondaryLabel = sensorPrivacyToggleTileMapper.resources.getString(R.string.quick_settings_camera_mic_blocked);
        } else {
            builder.activationState = QSTileState.ActivationState.ACTIVE;
            builder.secondaryLabel = sensorPrivacyToggleTileMapper.resources.getString(R.string.quick_settings_camera_mic_available);
        }
        return Unit.INSTANCE;
    }
}
