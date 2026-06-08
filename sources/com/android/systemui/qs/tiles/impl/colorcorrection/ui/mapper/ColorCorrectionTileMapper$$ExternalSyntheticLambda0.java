package com.android.systemui.qs.tiles.impl.colorcorrection.ui.mapper;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ColorCorrectionTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ColorCorrectionTileMapper f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ColorCorrectionTileMapper colorCorrectionTileMapper = this.f$0;
        boolean z = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        colorCorrectionTileMapper.resources.getStringArray(R.array.tile_states_color_correction);
        builder.icon = new Icon.Loaded(colorCorrectionTileMapper.resources.getDrawable(R.drawable.ic_qs_color_correction, colorCorrectionTileMapper.theme), (ContentDescription) null, Integer.valueOf(R.drawable.ic_qs_color_correction), 8);
        if (z) {
            builder.activationState = QSTileState.ActivationState.ACTIVE;
        } else {
            builder.activationState = QSTileState.ActivationState.INACTIVE;
        }
        builder.contentDescription = builder.label;
        builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
        return Unit.INSTANCE;
    }
}
