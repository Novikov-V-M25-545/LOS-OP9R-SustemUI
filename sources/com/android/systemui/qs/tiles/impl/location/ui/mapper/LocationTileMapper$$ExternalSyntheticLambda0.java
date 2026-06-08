package com.android.systemui.qs.tiles.impl.location.ui.mapper;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class LocationTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ LocationTileMapper f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z = this.f$0;
        LocationTileMapper locationTileMapper = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        int i = z ? R.drawable.qs_location_icon_on : R.drawable.qs_location_icon_off;
        builder.icon = new Icon.Loaded(locationTileMapper.resources.getDrawable(i, locationTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8);
        String string = locationTileMapper.resources.getString(R.string.quick_settings_location_label);
        builder.label = string;
        if (z) {
            builder.activationState = QSTileState.ActivationState.ACTIVE;
        } else {
            builder.activationState = QSTileState.ActivationState.INACTIVE;
        }
        builder.contentDescription = string;
        builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
        return Unit.INSTANCE;
    }
}
