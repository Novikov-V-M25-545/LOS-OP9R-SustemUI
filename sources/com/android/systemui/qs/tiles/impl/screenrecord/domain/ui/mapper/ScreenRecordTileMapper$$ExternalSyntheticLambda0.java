package com.android.systemui.qs.tiles.impl.screenrecord.domain.ui.mapper;

import android.text.TextUtils;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.screenrecord.data.model.ScreenRecordModel;
import com.android.wm.shell.R;
import java.util.Arrays;
import java.util.Collections;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenRecordTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ScreenRecordTileMapper f$0;
    public /* synthetic */ ScreenRecordModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ScreenRecordTileMapper screenRecordTileMapper = this.f$0;
        ScreenRecordModel screenRecordModel = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        builder.label = screenRecordTileMapper.resources.getString(R.string.quick_settings_screen_record_label);
        builder.supportedActions = Collections.singleton(QSTileState.UserAction.CLICK);
        boolean z = screenRecordModel instanceof ScreenRecordModel.Recording;
        QSTileState.SideViewIcon.None none = QSTileState.SideViewIcon.None.INSTANCE;
        int i = R.drawable.qs_screen_record_icon_on;
        if (z) {
            builder.activationState = QSTileState.ActivationState.ACTIVE;
            builder.sideViewIcon = none;
            builder.secondaryLabel = screenRecordTileMapper.resources.getString(R.string.quick_settings_screen_record_stop);
        } else if (screenRecordModel instanceof ScreenRecordModel.Starting) {
            builder.activationState = QSTileState.ActivationState.ACTIVE;
            long j = ((ScreenRecordModel.Starting) screenRecordModel).countdownSeconds;
            builder.sideViewIcon = none;
            builder.secondaryLabel = String.format("%d...", Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
        } else {
            if (!(screenRecordModel instanceof ScreenRecordModel.DoingNothing)) {
                throw new NoWhenBranchMatchedException();
            }
            builder.activationState = QSTileState.ActivationState.INACTIVE;
            builder.sideViewIcon = QSTileState.SideViewIcon.Chevron.INSTANCE;
            builder.secondaryLabel = screenRecordTileMapper.resources.getString(R.string.quick_settings_screen_record_start);
            i = R.drawable.qs_screen_record_icon_off;
        }
        builder.icon = new Icon.Loaded(screenRecordTileMapper.resources.getDrawable(i, screenRecordTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8);
        builder.contentDescription = TextUtils.isEmpty(builder.secondaryLabel) ? builder.label : TextUtils.concat(builder.label, ", ", builder.secondaryLabel);
        return Unit.INSTANCE;
    }
}
