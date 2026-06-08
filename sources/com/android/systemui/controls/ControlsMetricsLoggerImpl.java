package com.android.systemui.controls;

import android.util.StatsEvent;
import android.util.StatsLog;
import com.android.internal.logging.InstanceIdSequence;
import com.android.systemui.controls.ui.ControlViewHolder;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsMetricsLoggerImpl {
    public int instanceId;
    public final InstanceIdSequence instanceIdSequence = new InstanceIdSequence(LineageHardwareManager.FEATURE_DISPLAY_MODES);

    public final void drag(ControlViewHolder controlViewHolder, boolean z) {
        log(ControlsMetricsLogger$ControlsEvents.CONTROL_DRAG.getId(), controlViewHolder.getDeviceType(), controlViewHolder.uid, z);
    }

    public final void log(int i, int i2, int i3, boolean z) {
        int i4 = this.instanceId;
        StatsEvent.Builder builderNewBuilder = StatsEvent.newBuilder();
        builderNewBuilder.setAtomId(349);
        builderNewBuilder.writeInt(i);
        builderNewBuilder.writeInt(i4);
        builderNewBuilder.writeInt(i2);
        builderNewBuilder.writeInt(i3);
        builderNewBuilder.addBooleanAnnotation((byte) 1, true);
        builderNewBuilder.writeBoolean(z);
        builderNewBuilder.usePooledBuffer();
        StatsLog.write(builderNewBuilder.build());
    }

    public final void longPress(ControlViewHolder controlViewHolder, boolean z) {
        log(ControlsMetricsLogger$ControlsEvents.CONTROL_LONG_PRESS.getId(), controlViewHolder.getDeviceType(), controlViewHolder.uid, z);
    }

    public final void refreshBegin(int i, boolean z) {
        this.instanceId = this.instanceIdSequence.newInstanceId().getId();
        log(ControlsMetricsLogger$ControlsEvents.CONTROL_REFRESH_BEGIN.getId(), 0, i, z);
    }

    public final void refreshEnd(ControlViewHolder controlViewHolder, boolean z) {
        log(ControlsMetricsLogger$ControlsEvents.CONTROL_REFRESH_END.getId(), controlViewHolder.getDeviceType(), controlViewHolder.uid, z);
    }

    public final void touch(ControlViewHolder controlViewHolder, boolean z) {
        log(ControlsMetricsLogger$ControlsEvents.CONTROL_TOUCH.getId(), controlViewHolder.getDeviceType(), controlViewHolder.uid, z);
    }
}
