package com.android.systemui.volume;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.AudioManager;
import android.util.Log;
import android.view.KeyEvent;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import com.android.wm.shell.R;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CsdWarningDialog extends SystemUIDialog implements DialogInterface.OnDismissListener, DialogInterface.OnClickListener {
    public static final String TAG = Util.logTag(CsdWarningDialog.class);
    public Optional mActionIntents;
    public AudioManager mAudioManager;
    public BroadcastDispatcher mBroadcastDispatcher;
    public int mCachedMediaStreamVolume;
    public ExecutorImpl.ExecutionToken mCancelScheduledNoUserActionRunnable;
    public Context mContext;
    public int mCsdWarning;
    public DelayableExecutor mDelayableExecutor;
    public CsdWarningDialog$$ExternalSyntheticLambda0 mNoUserActionRunnable;
    public NotificationManager mNotificationManager;
    public Runnable mOnCleanup;
    public AnonymousClass1 mReceiver;
    public BroadcastReceiver mReceiverDismissNotification;
    public BroadcastReceiver mReceiverUndo;
    public long mShowTime;
    public Object mTimerLock;

    public void destroy() {
        if (!this.mActionIntents.isPresent() || ((List) this.mActionIntents.get()).isEmpty()) {
            return;
        }
        this.mBroadcastDispatcher.unregisterReceiver(this.mReceiverUndo);
        this.mBroadcastDispatcher.unregisterReceiver(this.mReceiverDismissNotification);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        if (i == -2) {
            BluetoothEventManager$AclStateChangedHandler$$ExternalSyntheticOutline0.m(new StringBuilder("Lower volume pressed for CSD warning "), this.mCsdWarning, TAG);
            this.mAudioManager.lowerVolumeToRs1();
            dismiss();
        }
        if (D.BUG) {
            ExifInterface$$ExternalSyntheticOutline0.m(i, "on click ", TAG);
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        try {
            this.mContext.unregisterReceiver(this.mReceiver);
        } catch (IllegalArgumentException e) {
            Log.e(TAG, "Error unregistering broadcast receiver", e);
        }
        Runnable runnable = this.mOnCleanup;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (i == 24) {
            return true;
        }
        if (i == 25 && System.currentTimeMillis() - this.mShowTime > 1000) {
            Log.i(TAG, "Confirmed CSD exposure warning via VOLUME_DOWN");
            dismiss();
        }
        return super.onKeyUp(i, keyEvent);
    }

    public final void sendNotification(boolean z) {
        PendingIntent activity = PendingIntent.getActivity(this.mContext, 0, new Intent("android.settings.SOUND_SETTINGS"), 67108864);
        String string = z ? this.mContext.getString(R.string.csd_500_system_lowered_text) : this.mContext.getString(R.string.csd_system_lowered_text);
        Notification.Builder category = new Notification.Builder(this.mContext, "ALR").setSmallIcon(R.drawable.hearing).setContentTitle(this.mContext.getString(R.string.csd_lowered_title)).setContentText(string).setContentIntent(activity).setStyle(new Notification.BigTextStyle().bigText(string)).setVisibility(1).setLocalOnly(true).setAutoCancel(true).setCategory("sys");
        if (this.mActionIntents.isPresent() && !((List) this.mActionIntents.get()).isEmpty()) {
            Iterator it = ((List) this.mActionIntents.get()).iterator();
            if (it.hasNext()) {
                throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
            }
        }
        this.mNotificationManager.notify(1007, category.build());
    }

    @Override // android.app.Dialog
    public final void show() {
        int i = this.mCsdWarning;
        if (i != 2) {
            super.show();
            return;
        }
        if (i != 2) {
            Log.w(TAG, "Notification dose repeat 5x is not shown for " + this.mCsdWarning);
        } else {
            this.mCachedMediaStreamVolume = this.mAudioManager.getStreamVolume(3);
            this.mAudioManager.lowerVolumeToRs1();
            sendNotification(true);
        }
        try {
            this.mContext.unregisterReceiver(this.mReceiver);
        } catch (IllegalArgumentException e) {
            Log.e(TAG, "Error unregistering broadcast receiver", e);
        }
        Runnable runnable = this.mOnCleanup;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog
    public final void start() {
        this.mShowTime = System.currentTimeMillis();
        synchronized (this.mTimerLock) {
            try {
                CsdWarningDialog$$ExternalSyntheticLambda0 csdWarningDialog$$ExternalSyntheticLambda0 = this.mNoUserActionRunnable;
                if (csdWarningDialog$$ExternalSyntheticLambda0 != null) {
                    this.mCancelScheduledNoUserActionRunnable = this.mDelayableExecutor.executeDelayed(csdWarningDialog$$ExternalSyntheticLambda0, 5000L);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog
    public final void stop() {
        synchronized (this.mTimerLock) {
            try {
                ExecutorImpl.ExecutionToken executionToken = this.mCancelScheduledNoUserActionRunnable;
                if (executionToken != null) {
                    executionToken.run();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
