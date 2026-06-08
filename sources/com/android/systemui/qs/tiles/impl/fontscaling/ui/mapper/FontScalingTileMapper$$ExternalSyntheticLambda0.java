package com.android.systemui.qs.tiles.impl.fontscaling.ui.mapper;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FontScalingTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ FontScalingTileMapper f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FontScalingTileMapper fontScalingTileMapper = this.f$0;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        builder.icon = new Icon.Loaded(fontScalingTileMapper.resources.getDrawable(R.drawable.ic_qs_font_scaling, fontScalingTileMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.ic_qs_font_scaling), 8);
        builder.contentDescription = builder.label;
        builder.activationState = QSTileState.ActivationState.ACTIVE;
        builder.sideViewIcon = QSTileState.SideViewIcon.Chevron.INSTANCE;
        builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
        return Unit.INSTANCE;
    }
}
