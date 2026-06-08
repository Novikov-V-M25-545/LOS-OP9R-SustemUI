package com.android.systemui.qs.tiles.impl.rotation.ui.mapper;

import android.content.res.Resources;
import android.hardware.devicestate.DeviceStateManager;
import com.android.systemui.qs.tiles.base.shared.model.QSTileConfig;
import com.android.systemui.qs.tiles.base.shared.model.QSTileState;
import com.android.systemui.qs.tiles.base.shared.model.QSTileUIConfig;
import com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper;
import com.android.systemui.qs.tiles.impl.rotation.domain.model.RotationLockTileModel;
import com.android.systemui.statusbar.policy.DevicePostureController;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RotationLockTileMapper implements QSTileDataToStateMapper {
    public DevicePostureController devicePostureController;
    public DeviceStateManager deviceStateManager;
    public Resources resources;
    public Resources.Theme theme;

    @Override // com.android.systemui.qs.tiles.base.ui.model.QSTileDataToStateMapper
    public final QSTileState map(QSTileConfig qSTileConfig, Object obj) {
        Resources resources = this.resources;
        Resources.Theme theme = this.theme;
        QSTileUIConfig qSTileUIConfig = qSTileConfig.uiConfig;
        RotationLockTileMapper$$ExternalSyntheticLambda0 rotationLockTileMapper$$ExternalSyntheticLambda0 = new RotationLockTileMapper$$ExternalSyntheticLambda0();
        rotationLockTileMapper$$ExternalSyntheticLambda0.f$0 = this;
        rotationLockTileMapper$$ExternalSyntheticLambda0.f$1 = (RotationLockTileModel) obj;
        VarHandle.storeStoreFence();
        return QSTileState.Companion.build(resources, theme, qSTileUIConfig, rotationLockTileMapper$$ExternalSyntheticLambda0);
    }
}
