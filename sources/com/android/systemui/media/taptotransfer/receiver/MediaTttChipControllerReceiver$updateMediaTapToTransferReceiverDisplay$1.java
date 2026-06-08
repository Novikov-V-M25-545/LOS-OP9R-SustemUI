package com.android.systemui.media.taptotransfer.receiver;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.media.MediaRoute2Info;
import com.android.internal.logging.InstanceId;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaTttChipControllerReceiver$updateMediaTapToTransferReceiverDisplay$1 implements Icon.OnDrawableLoadedListener {
    public /* synthetic */ CharSequence $appName;
    public /* synthetic */ InstanceId $instanceId;
    public /* synthetic */ MediaRoute2Info $routeInfo;
    public /* synthetic */ MediaTttChipControllerReceiver this$0;

    @Override // android.graphics.drawable.Icon.OnDrawableLoadedListener
    public final void onDrawableLoaded(Drawable drawable) {
        MediaTttChipControllerReceiver mediaTttChipControllerReceiver = this.this$0;
        MediaRoute2Info mediaRoute2Info = this.$routeInfo;
        mediaTttChipControllerReceiver.displayView(new ChipReceiverInfo(mediaRoute2Info, drawable, this.$appName, mediaRoute2Info.getId(), this.$instanceId));
    }
}
