package com.android.systemui.qs.tiles.impl.custom.ui.mapper;

import android.widget.Button;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.custom.domain.model.CustomTileDataModel;
import com.android.systemui.qs.tiles.impl.custom.ui.mapper.CustomTileMapper;
import java.util.Collections;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CustomTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ CustomTileDataModel f$0;
    public /* synthetic */ CustomTileMapper.IconResult f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        QSTileState.ActivationState activationState;
        CustomTileDataModel customTileDataModel = this.f$0;
        CustomTileMapper.IconResult iconResult = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        int state = customTileDataModel.tile.getState();
        builder.icon = iconResult.icon;
        if (iconResult.failedToLoad) {
            activationState = QSTileState.ActivationState.UNAVAILABLE;
        } else {
            QSTileState.ActivationState.Companion.getClass();
            activationState = state != 1 ? state != 2 ? QSTileState.ActivationState.UNAVAILABLE : QSTileState.ActivationState.ACTIVE : QSTileState.ActivationState.INACTIVE;
        }
        builder.activationState = activationState;
        CharSequence subtitle = customTileDataModel.tile.getSubtitle();
        if (subtitle != null && subtitle.length() != 0) {
            builder.secondaryLabel = customTileDataModel.tile.getSubtitle();
        }
        builder.contentDescription = customTileDataModel.tile.getContentDescription();
        builder.stateDescription = customTileDataModel.tile.getStateDescription();
        builder.sideViewIcon = QSTileState.SideViewIcon.Chevron.INSTANCE;
        builder.supportedActions = state == 0 ? Collections.singleton(QSTileState.UserAction.LONG_CLICK) : ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
        builder.expandedAccessibilityClass = Reflection.getOrCreateKotlinClass(Button.class);
        return Unit.INSTANCE;
    }
}
