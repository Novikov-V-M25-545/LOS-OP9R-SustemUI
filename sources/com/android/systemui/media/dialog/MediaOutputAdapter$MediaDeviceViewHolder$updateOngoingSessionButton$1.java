package com.android.systemui.media.dialog;

import android.view.View;
import com.android.settingslib.media.MediaDevice;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputAdapter$MediaDeviceViewHolder$updateOngoingSessionButton$1 implements View.OnClickListener {
    public /* synthetic */ MediaDevice $device;
    public /* synthetic */ MediaOutputAdapter this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.this$0.mController.tryToLaunchInAppRoutingIntent(view, this.$device.getId());
    }
}
