package com.android.systemui.qs.tiles.impl.uimodenight.ui.mapper;

import android.text.TextUtils;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor.model.UiModeNightTileModel;
import com.android.wm.shell.R;
import java.time.LocalTime;
import java.util.Collections;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class UiModeNightTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ UiModeNightTileModel f$0;
    public /* synthetic */ UiModeNightTileMapper f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        UiModeNightTileModel uiModeNightTileModel = this.f$0;
        UiModeNightTileMapper uiModeNightTileMapper = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        boolean z = uiModeNightTileModel.isPowerSave;
        boolean z2 = uiModeNightTileModel.isNightMode;
        if (z) {
            builder.secondaryLabel = uiModeNightTileMapper.resources.getString(R.string.quick_settings_dark_mode_secondary_label_battery_saver);
        } else {
            int i = uiModeNightTileModel.uiMode;
            if (i == 0 && uiModeNightTileModel.isLocationEnabled) {
                builder.secondaryLabel = uiModeNightTileMapper.resources.getString(z2 ? R.string.quick_settings_dark_mode_secondary_label_until_sunrise : R.string.quick_settings_dark_mode_secondary_label_on_at_sunset);
            } else if (i == 3) {
                int i2 = uiModeNightTileModel.nightModeCustomType;
                if (i2 == 0) {
                    LocalTime localTime = z2 ? uiModeNightTileModel.customNightModeEnd : uiModeNightTileModel.customNightModeStart;
                    builder.secondaryLabel = uiModeNightTileMapper.resources.getString(z2 ? R.string.quick_settings_dark_mode_secondary_label_until : R.string.quick_settings_dark_mode_secondary_label_on_at, (uiModeNightTileModel.is24HourFormat ? UiModeNightTileMapper.formatter24Hour : UiModeNightTileMapper.formatter12Hour).format(localTime));
                } else if (i2 == 1) {
                    builder.secondaryLabel = uiModeNightTileMapper.resources.getString(z2 ? R.string.quick_settings_dark_mode_secondary_label_until_bedtime_ends : R.string.quick_settings_dark_mode_secondary_label_on_at_bedtime);
                } else {
                    builder.secondaryLabel = null;
                }
            } else {
                builder.secondaryLabel = null;
            }
        }
        builder.contentDescription = TextUtils.isEmpty(builder.secondaryLabel) ? builder.label : TextUtils.concat(builder.label, ", ", builder.secondaryLabel);
        if (z) {
            builder.activationState = QSTileState.ActivationState.UNAVAILABLE;
        } else {
            builder.activationState = z2 ? QSTileState.ActivationState.ACTIVE : QSTileState.ActivationState.INACTIVE;
        }
        int i3 = builder.activationState == QSTileState.ActivationState.ACTIVE ? R.drawable.qs_light_dark_theme_icon_on : R.drawable.qs_light_dark_theme_icon_off;
        builder.icon = new Icon.Loaded(uiModeNightTileMapper.resources.getDrawable(i3, uiModeNightTileMapper.theme), (ContentDescription) null, Integer.valueOf(i3), 8);
        builder.supportedActions = builder.activationState == QSTileState.ActivationState.UNAVAILABLE ? Collections.singleton(QSTileState.UserAction.LONG_CLICK) : ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
        return Unit.INSTANCE;
    }
}
