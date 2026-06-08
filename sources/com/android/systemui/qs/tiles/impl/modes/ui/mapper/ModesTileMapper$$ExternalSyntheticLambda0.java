package com.android.systemui.qs.tiles.impl.modes.ui.mapper;

import android.content.res.Resources;
import android.widget.Button;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.modes.domain.model.ModesTileModel;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ModesTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ModesTileModel f$0;
    public /* synthetic */ ModesTileMapper f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ModesTileModel modesTileModel = this.f$0;
        ModesTileMapper modesTileMapper = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        builder.icon = modesTileModel.icon;
        builder.activationState = modesTileModel.isActivated ? QSTileState.ActivationState.ACTIVE : QSTileState.ActivationState.INACTIVE;
        Resources resources = modesTileMapper.resources;
        builder.label = modesTileModel.activeModes.size() >= 2 ? resources.getString(R.string.zen_modes_multiple_on_title, Integer.valueOf(modesTileModel.activeModes.size())) : modesTileModel.activeModes.size() == 1 ? ((ModesTileModel.ActiveMode) CollectionsKt.first(modesTileModel.activeModes)).name : resources.getString(R.string.quick_settings_modes_label);
        Resources resources2 = modesTileMapper.resources;
        String string = modesTileModel.activeModes.size() >= 2 ? resources2.getString(R.string.zen_modes_multiple_on_status) : modesTileModel.activeModes.size() == 1 ? resources2.getString(R.string.zen_mode_on) : "";
        builder.secondaryLabel = string;
        builder.contentDescription = ((Object) builder.label) + ". " + ((Object) string);
        builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK, QSTileState.UserAction.TOGGLE_CLICK});
        builder.sideViewIcon = QSTileState.SideViewIcon.Chevron.INSTANCE;
        builder.expandedAccessibilityClass = Reflection.getOrCreateKotlinClass(Button.class);
        return Unit.INSTANCE;
    }
}
