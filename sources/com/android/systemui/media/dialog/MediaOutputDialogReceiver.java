package com.android.systemui.media.dialog;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputDialogReceiver extends BroadcastReceiver {
    public final MediaOutputDialogManager mediaOutputDialogManager;

    public MediaOutputDialogReceiver(MediaOutputDialogManager mediaOutputDialogManager) {
        this.mediaOutputDialogManager = mediaOutputDialogManager;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -2095758866) {
                if (action.equals("com.android.systemui.action.LAUNCH_SYSTEM_MEDIA_OUTPUT_DIALOG")) {
                    this.mediaOutputDialogManager.createAndShow(null, false, null, false, null, null);
                }
            } else if (iHashCode == 1575256440 && action.equals("com.android.systemui.action.LAUNCH_MEDIA_OUTPUT_DIALOG")) {
                String stringExtra = intent.getStringExtra("package_name");
                if (stringExtra == null || stringExtra.length() == 0) {
                    if (MediaOutputDialogReceiverKt.DEBUG) {
                        Log.e("MediaOutputDlgReceiver", "Unable to launch media output dialog. Package name is empty.");
                    }
                } else {
                    MediaOutputDialogManager mediaOutputDialogManager = this.mediaOutputDialogManager;
                    mediaOutputDialogManager.getClass();
                    MediaOutputDialogManager.createAndShowWithController$default(mediaOutputDialogManager, stringExtra, false, null, null, null, 32);
                }
            }
        }
    }
}
