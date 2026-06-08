package com.android.systemui.volume.dialog;

import android.R;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.media.AudioManager;
import android.util.Log;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.volume.SafetyWarningDialog;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VolumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1 extends SafetyWarningDialog {
    public final /* synthetic */ CancellableContinuationImpl $continuation;
    public final /* synthetic */ VolumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0 $onDismissed;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.android.systemui.volume.SafetyWarningDialog$1] */
    public VolumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1(VolumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0 volumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0, CancellableContinuationImpl cancellableContinuationImpl, Context context, AudioManager audioManager) {
        super(context);
        this.$onDismissed = volumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0;
        this.$continuation = cancellableContinuationImpl;
        this.mReceiver = new BroadcastReceiver() { // from class: com.android.systemui.volume.SafetyWarningDialog.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                    if (D.BUG) {
                        Log.d(SafetyWarningDialog.TAG, "Received ACTION_CLOSE_SYSTEM_DIALOGS");
                    }
                    SafetyWarningDialog.this.cancel();
                }
            }
        };
        ((SafetyWarningDialog) this).mContext = context;
        this.mAudioManager = audioManager;
        try {
            this.mDisableOnVolumeUp = context.getResources().getBoolean(R.bool.config_showGesturalNavigationHints);
        } catch (Resources.NotFoundException unused) {
            this.mDisableOnVolumeUp = true;
        }
        getWindow().setType(2010);
        SystemUIDialog.setShowForAllUsers(this);
        setMessage(((SafetyWarningDialog) this).mContext.getString(R.string.satellite_sos_unsupported_default_sms_app_notification_summary));
        setButton(-1, ((SafetyWarningDialog) this).mContext.getString(R.string.yes), this);
        setButton(-2, ((SafetyWarningDialog) this).mContext.getString(R.string.no), (DialogInterface.OnClickListener) null);
        setOnDismissListener(this);
        context.registerReceiver(this.mReceiver, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"), 2);
    }
}
