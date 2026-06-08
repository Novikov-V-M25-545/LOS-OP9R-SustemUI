package com.android.systemui.media.dialog;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.android.settingslib.media.MediaDevice;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MediaOutputAdapterBase$Api34Impl {
    public static View.OnClickListener getClickListenerBasedOnSelectionBehavior(MediaDevice mediaDevice, MediaSwitchingController mediaSwitchingController, View.OnClickListener onClickListener) {
        int selectionBehavior = mediaDevice.getSelectionBehavior();
        if (selectionBehavior == 0) {
            return null;
        }
        if (selectionBehavior != 2) {
            return onClickListener;
        }
        MediaOutputAdapterBase$Api34Impl$$ExternalSyntheticLambda0 mediaOutputAdapterBase$Api34Impl$$ExternalSyntheticLambda0 = new MediaOutputAdapterBase$Api34Impl$$ExternalSyntheticLambda0(0);
        mediaOutputAdapterBase$Api34Impl$$ExternalSyntheticLambda0.f$0 = mediaSwitchingController;
        mediaOutputAdapterBase$Api34Impl$$ExternalSyntheticLambda0.f$1 = mediaDevice;
        VarHandle.storeStoreFence();
        return mediaOutputAdapterBase$Api34Impl$$ExternalSyntheticLambda0;
    }

    public static Drawable getDeviceStatusIconBasedOnSelectionBehavior(MediaDevice mediaDevice, Context context) {
        int selectionBehavior = mediaDevice.getSelectionBehavior();
        if (selectionBehavior == 0) {
            return context.getDrawable(R.drawable.media_output_status_failed);
        }
        if (selectionBehavior != 2) {
            return null;
        }
        return context.getDrawable(R.drawable.media_output_status_help);
    }
}
