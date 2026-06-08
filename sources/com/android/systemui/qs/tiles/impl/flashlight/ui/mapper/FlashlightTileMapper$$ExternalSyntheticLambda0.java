package com.android.systemui.qs.tiles.impl.flashlight.ui.mapper;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.flashlight.shared.model.FlashlightModel;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.wm.shell.R;
import java.util.Collections;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FlashlightTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ FlashlightModel f$0;
    public /* synthetic */ FlashlightTileMapper f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FlashlightModel flashlightModel = this.f$0;
        FlashlightTileMapper flashlightTileMapper = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        boolean z = flashlightModel instanceof FlashlightModel.Available;
        int i = (z && ((FlashlightModel.Available) flashlightModel).getEnabled()) ? R.drawable.qs_flashlight_icon_on : R.drawable.qs_flashlight_icon_off;
        builder.icon = new Icon.Loaded(flashlightTileMapper.res.getDrawable(i, flashlightTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8);
        builder.contentDescription = builder.label;
        if (flashlightModel instanceof FlashlightModel.Unavailable) {
            builder.activationState = QSTileState.ActivationState.UNAVAILABLE;
            builder.secondaryLabel = flashlightTileMapper.res.getString(R.string.quick_settings_flashlight_camera_in_use);
            builder.supportedActions = EmptySet.INSTANCE;
        } else {
            if (z && ((FlashlightModel.Available) flashlightModel).getEnabled()) {
                builder.activationState = QSTileState.ActivationState.ACTIVE;
            } else {
                builder.activationState = QSTileState.ActivationState.INACTIVE;
            }
            builder.stateDescription = builder.secondaryLabel;
            builder.supportedActions = Collections.singleton(QSTileState.UserAction.CLICK);
        }
        return Unit.INSTANCE;
    }
}
