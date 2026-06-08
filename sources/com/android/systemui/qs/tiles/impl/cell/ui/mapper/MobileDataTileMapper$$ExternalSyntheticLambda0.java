package com.android.systemui.qs.tiles.impl.cell.ui.mapper;

import android.content.res.Resources;
import com.android.settingslib.graph.SignalDrawable;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.cell.domain.model.MobileDataTileIcon;
import com.android.systemui.qs.tiles.impl.cell.domain.model.MobileDataTileModel;
import com.android.wm.shell.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MobileDataTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MobileDataTileMapper f$0;
    public /* synthetic */ MobileDataTileModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MobileDataTileMapper mobileDataTileMapper = this.f$0;
        MobileDataTileModel mobileDataTileModel = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        String string = mobileDataTileMapper.resources.getString(R.string.quick_settings_cellular_detail_title);
        MobileDataTileIcon mobileDataTileIcon = mobileDataTileModel.icon;
        if (mobileDataTileIcon instanceof MobileDataTileIcon.SignalIcon) {
            SignalDrawable signalDrawable = new SignalDrawable(mobileDataTileMapper.context, mobileDataTileMapper.handler);
            signalDrawable.setLevel(((MobileDataTileIcon.SignalIcon) mobileDataTileIcon).level);
            builder.icon = new Icon.Loaded(signalDrawable, (ContentDescription) null, (Integer) null, 12);
        } else {
            if (!(mobileDataTileIcon instanceof MobileDataTileIcon.ResourceIcon)) {
                throw new NoWhenBranchMatchedException();
            }
            Resources resources = mobileDataTileMapper.resources;
            int i = ((MobileDataTileIcon.ResourceIcon) mobileDataTileIcon).resourceIcon.resId;
            builder.icon = new Icon.Loaded(resources.getDrawable(i, mobileDataTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8);
        }
        builder.contentDescription = String.valueOf(string).toString();
        builder.activationState = mobileDataTileModel.isSimActive ? mobileDataTileModel.isEnabled ? QSTileState.ActivationState.ACTIVE : QSTileState.ActivationState.INACTIVE : QSTileState.ActivationState.UNAVAILABLE;
        builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
        return Unit.INSTANCE;
    }
}
