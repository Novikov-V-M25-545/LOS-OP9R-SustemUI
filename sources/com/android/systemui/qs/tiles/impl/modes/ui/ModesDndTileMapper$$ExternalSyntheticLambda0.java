package com.android.systemui.qs.tiles.impl.modes.ui;

import android.widget.Switch;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.modes.domain.model.ModesDndTileModel;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ModesDndTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ModesDndTileModel f$0;
    public /* synthetic */ ModesDndTileMapper f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ModesDndTileModel modesDndTileModel = this.f$0;
        ModesDndTileMapper modesDndTileMapper = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        boolean z = modesDndTileModel.isActivated;
        int i = z ? R.drawable.qs_dnd_icon_on : R.drawable.qs_dnd_icon_off;
        builder.icon = new Icon.Loaded(modesDndTileMapper.resources.getDrawable(i, modesDndTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8);
        builder.activationState = z ? QSTileState.ActivationState.ACTIVE : QSTileState.ActivationState.INACTIVE;
        String string = modesDndTileMapper.resources.getString(R.string.quick_settings_dnd_label);
        builder.label = string;
        String str = modesDndTileModel.extraStatus;
        builder.secondaryLabel = str;
        builder.contentDescription = string;
        builder.stateDescription = str;
        builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
        builder.expandedAccessibilityClass = Reflection.getOrCreateKotlinClass(Switch.class);
        return Unit.INSTANCE;
    }
}
