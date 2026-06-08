package com.android.systemui.qs.tiles.impl.rotation.ui.mapper;

import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.impl.rotation.domain.model.RotationLockTileModel;
import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import com.android.systemui.util.Utils;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RotationLockTileMapper$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ RotationLockTileMapper f$0;
    public /* synthetic */ RotationLockTileModel f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        RotationLockTileMapper rotationLockTileMapper = this.f$0;
        RotationLockTileModel rotationLockTileModel = this.f$1;
        QSTileState.Builder builder = (QSTileState.Builder) obj;
        builder.label = rotationLockTileMapper.resources.getString(R.string.quick_settings_rotation_unlocked_label);
        builder.contentDescription = rotationLockTileMapper.resources.getString(R.string.accessibility_quick_settings_rotation);
        if (rotationLockTileModel.isRotationLocked) {
            builder.activationState = QSTileState.ActivationState.INACTIVE;
            builder.secondaryLabel = "";
            i = R.drawable.qs_auto_rotate_icon_off;
        } else {
            builder.activationState = QSTileState.ActivationState.ACTIVE;
            builder.secondaryLabel = rotationLockTileModel.isCameraRotationEnabled ? rotationLockTileMapper.resources.getString(R.string.rotation_lock_camera_rotation_on) : "";
            i = R.drawable.qs_auto_rotate_icon_on;
        }
        builder.icon = new Icon.Loaded(rotationLockTileMapper.resources.getDrawable(i, rotationLockTileMapper.theme), (ContentDescription) null, Integer.valueOf(i), 8);
        if (Utils.isDeviceFoldable(rotationLockTileMapper.deviceStateManager)) {
            String str = rotationLockTileMapper.resources.getStringArray(R.array.tile_states_rotation)[builder.activationState == QSTileState.ActivationState.ACTIVE ? (char) 2 : (char) 1];
            String string = ((DevicePostureControllerImpl) rotationLockTileMapper.devicePostureController).getDevicePosture() == 1 ? rotationLockTileMapper.resources.getString(R.string.quick_settings_rotation_posture_folded) : rotationLockTileMapper.resources.getString(R.string.quick_settings_rotation_posture_unfolded);
            string.getClass();
            builder.secondaryLabel = rotationLockTileMapper.resources.getString(R.string.rotation_tile_with_posture_secondary_label_template, str, string);
        }
        builder.stateDescription = builder.secondaryLabel;
        builder.sideViewIcon = QSTileState.SideViewIcon.None.INSTANCE;
        builder.supportedActions = ArraysKt.toSet(new QSTileState.UserAction[]{QSTileState.UserAction.CLICK, QSTileState.UserAction.LONG_CLICK});
        return Unit.INSTANCE;
    }
}
