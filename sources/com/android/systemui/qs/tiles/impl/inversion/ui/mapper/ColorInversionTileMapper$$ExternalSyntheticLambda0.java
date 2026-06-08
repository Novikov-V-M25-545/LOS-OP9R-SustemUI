package com.android.systemui.qs.tiles.impl.inversion.ui.mapper;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorInversionTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ ColorInversionTileMapper f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        boolean z = this.f$0;
        ColorInversionTileMapper colorInversionTileMapper = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        if (z) {
            builder.activationState = QSTileState.ActivationState.ACTIVE;
            i = R.drawable.qs_invert_colors_icon_on;
        } else {
            builder.activationState = QSTileState.ActivationState.INACTIVE;
            i = R.drawable.qs_invert_colors_icon_off;
        }
        builder.icon = new Icon.Loaded(colorInversionTileMapper.resources.getDrawable(i, colorInversionTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8);
        builder.contentDescription = builder.label;
        builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
        return Unit.INSTANCE;
    }
}
