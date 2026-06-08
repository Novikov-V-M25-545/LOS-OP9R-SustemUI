package com.android.systemui.qs.tiles.impl.hearingdevices.ui.mapper;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.hearingdevices.domain.model.HearingDevicesTileModel;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HearingDevicesTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ HearingDevicesTileMapper f$0;
    public /* synthetic */ HearingDevicesTileModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        HearingDevicesTileMapper hearingDevicesTileMapper = this.f$0;
        HearingDevicesTileModel hearingDevicesTileModel = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        builder.label = hearingDevicesTileMapper.resources.getString(R.string.quick_settings_hearing_devices_label);
        builder.icon = new Icon.Loaded(hearingDevicesTileMapper.resources.getDrawable(R.drawable.qs_hearing_devices_icon, hearingDevicesTileMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.qs_hearing_devices_icon), 8);
        builder.sideViewIcon = QSTileState.SideViewIcon.Chevron.INSTANCE;
        builder.contentDescription = builder.label;
        if (hearingDevicesTileModel.isAnyActiveHearingDevice) {
            builder.activationState = QSTileState.ActivationState.ACTIVE;
            builder.secondaryLabel = hearingDevicesTileMapper.resources.getString(R.string.quick_settings_hearing_devices_connected);
        } else if (hearingDevicesTileModel.isAnyPairedHearingDevice) {
            builder.activationState = QSTileState.ActivationState.INACTIVE;
            builder.secondaryLabel = hearingDevicesTileMapper.resources.getString(R.string.quick_settings_hearing_devices_disconnected);
        } else {
            builder.activationState = QSTileState.ActivationState.INACTIVE;
            builder.secondaryLabel = "";
        }
        builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
        return Unit.INSTANCE;
    }
}
