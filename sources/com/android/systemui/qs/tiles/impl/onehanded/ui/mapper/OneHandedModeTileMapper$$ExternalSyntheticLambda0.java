package com.android.systemui.qs.tiles.impl.onehanded.ui.mapper;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OneHandedModeTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ OneHandedModeTileMapper f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        OneHandedModeTileMapper oneHandedModeTileMapper = this.f$0;
        boolean z = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        builder.label = oneHandedModeTileMapper.resources.getString(R.string.quick_settings_onehanded_label);
        builder.icon = new Icon.Loaded(oneHandedModeTileMapper.resources.getDrawable(android.R.drawable.ic_settings_language, oneHandedModeTileMapper.theme), (ContentDescription) null, Integer.valueOf(android.R.drawable.ic_settings_language), 8);
        if (z) {
            builder.activationState = QSTileState.ActivationState.ACTIVE;
        } else {
            builder.activationState = QSTileState.ActivationState.INACTIVE;
        }
        builder.sideViewIcon = QSTileState.SideViewIcon.None.INSTANCE;
        builder.contentDescription = builder.label;
        builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
        return Unit.INSTANCE;
    }
}
