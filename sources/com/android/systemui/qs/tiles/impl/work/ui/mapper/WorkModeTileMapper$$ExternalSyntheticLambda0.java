package com.android.systemui.qs.tiles.impl.work.ui.mapper;

import android.app.admin.DevicePolicyResourcesManager;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.work.domain.model.WorkModeTileModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class WorkModeTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ WorkModeTileMapper f$0;
    public /* synthetic */ WorkModeTileModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WorkModeTileMapper workModeTileMapper = this.f$0;
        WorkModeTileModel workModeTileModel = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        DevicePolicyResourcesManager resources = workModeTileMapper.devicePolicyManager.getResources();
        WorkModeTileMapper$getTileLabel$1 workModeTileMapper$getTileLabel$1 = new WorkModeTileMapper$getTileLabel$1();
        workModeTileMapper$getTileLabel$1.this$0 = workModeTileMapper;
        VarHandle.storeStoreFence();
        String string = resources.getString("SystemUi.QS_WORK_PROFILE_LABEL", workModeTileMapper$getTileLabel$1);
        string.getClass();
        builder.label = string;
        builder.contentDescription = string;
        boolean z = workModeTileModel instanceof WorkModeTileModel.HasActiveProfile;
        int i = (z && ((WorkModeTileModel.HasActiveProfile) workModeTileModel).isEnabled) ? R.drawable.qs_work_mode_icon_on : R.drawable.qs_work_mode_icon_off;
        builder.icon = new Icon.Loaded(workModeTileMapper.resources.getDrawable(i, workModeTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8);
        if (z) {
            if (((WorkModeTileModel.HasActiveProfile) workModeTileModel).isEnabled) {
                builder.activationState = QSTileState.ActivationState.ACTIVE;
                builder.secondaryLabel = "";
            } else {
                builder.activationState = QSTileState.ActivationState.INACTIVE;
                builder.secondaryLabel = workModeTileMapper.resources.getString(R.string.quick_settings_work_mode_paused_state);
            }
            builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
        } else {
            if (!(workModeTileModel instanceof WorkModeTileModel.NoActiveProfile)) {
                throw new NoWhenBranchMatchedException();
            }
            builder.activationState = QSTileState.ActivationState.UNAVAILABLE;
            builder.secondaryLabel = workModeTileMapper.resources.getStringArray(R.array.tile_states_work)[0];
            builder.supportedActions = EmptySet.INSTANCE;
        }
        builder.sideViewIcon = QSTileState.SideViewIcon.None.INSTANCE;
        return Unit.INSTANCE;
    }
}
