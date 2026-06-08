package com.android.systemui.volume;

import android.content.Context;
import android.content.DialogInterface;
import android.media.AudioManager;
import android.util.Log;
import android.view.KeyEvent;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.volume.dialog.VolumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1;
import kotlin.Unit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SafetyWarningDialog extends SystemUIDialog implements DialogInterface.OnDismissListener, DialogInterface.OnClickListener {
    public static final String TAG = Util.logTag(SafetyWarningDialog.class);
    public AudioManager mAudioManager;
    public Context mContext;
    public boolean mDisableOnVolumeUp;
    public boolean mNewVolumeUp;
    public AnonymousClass1 mReceiver;
    public long mShowTime;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        this.mAudioManager.disableSafeMediaVolume();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        try {
            this.mContext.unregisterReceiver(this.mReceiver);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }
        VolumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1 volumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1 = (VolumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1) this;
        volumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1.$onDismissed.invoke();
        if (volumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1.$continuation.isCompleted()) {
            return;
        }
        volumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1.$continuation.resumeWith(Unit.INSTANCE);
    }

    @Override // android.app.AlertDialog, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (this.mDisableOnVolumeUp && i == 24 && keyEvent.getRepeatCount() == 0) {
            this.mNewVolumeUp = true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.AlertDialog, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 24 && this.mNewVolumeUp && System.currentTimeMillis() - this.mShowTime > 1000) {
            if (D.BUG) {
                Log.d(TAG, "Confirmed warning via VOLUME_UP");
            }
            this.mAudioManager.disableSafeMediaVolume();
            dismiss();
        }
        return super.onKeyUp(i, keyEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog
    public final void start() {
        this.mShowTime = System.currentTimeMillis();
    }
}
