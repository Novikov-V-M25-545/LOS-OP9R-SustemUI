package com.android.systemui.screenrecord.notification;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import com.android.systemui.screenrecord.RecordingServiceStrings;
import com.android.systemui.screenrecord.ScreenRecordingAudioSource;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenRecordingServiceNotificationInteractor {
    public Context context;
    public NotificationManager notificationManager;
    public Class serviceClass;
    public RecordingServiceStrings strings;

    public final Notification createErrorNotification(String str, String str2) {
        Notification.Builder group = new Notification.Builder(this.context, "screen_record").setSmallIcon(R.drawable.ic_screenrecord).setContentTitle(str).setGroup(str2);
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", this.strings.getTitle());
        return group.addExtras(bundle).build();
    }

    public final void notifyGroupSummary(int i, String str, String str2) {
        Notification.Builder groupSummary = new Notification.Builder(this.context, "screen_record").setSmallIcon(R.drawable.ic_screenrecord).setContentTitle(str).setGroup(str2).setGroupSummary(true);
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", this.strings.getTitle());
        this.notificationManager.notify("ScreenRecordingService", i, groupSummary.setExtras(bundle).build());
    }

    public final void notifyProcessing(int i, ScreenRecordingAudioSource screenRecordingAudioSource) {
        RecordingServiceStrings recordingServiceStrings = this.strings;
        Notification.Builder group = new Notification.Builder(this.context, "screen_record").setContentTitle(screenRecordingAudioSource == ScreenRecordingAudioSource.NONE ? recordingServiceStrings.getOngoingRecording() : recordingServiceStrings.res.getString(R.string.screenrecord_ongoing_screen_and_audio)).setContentText(recordingServiceStrings.getBackgroundProcessingLabel()).setSmallIcon(R.drawable.ic_screenrecord).setGroup("screen_record_saved");
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", recordingServiceStrings.getTitle());
        this.notificationManager.notify(i, group.addExtras(bundle).build());
    }

    public final void notifyRecording(int i, ScreenRecordingAudioSource screenRecordingAudioSource) {
        RecordingServiceStrings recordingServiceStrings = this.strings;
        Notification.Builder builderAddAction = new Notification.Builder(this.context, "screen_record").setSmallIcon(R.drawable.ic_screenrecord).setContentTitle(screenRecordingAudioSource == ScreenRecordingAudioSource.NONE ? recordingServiceStrings.getOngoingRecording() : recordingServiceStrings.res.getString(R.string.screenrecord_ongoing_screen_and_audio)).setUsesChronometer(true).setColorized(true).setColor(this.context.getColor(R.color.GM2_red_700)).setOngoing(true).setForegroundServiceBehavior(1).addAction(new Notification.Action.Builder(Icon.createWithResource(this.context, R.drawable.ic_screenrecord), recordingServiceStrings.res.getString(R.string.screenrecord_stop_label), PendingIntent.getService(this.context, 2, new Intent(this.context, (Class<?>) this.serviceClass).setAction("com.android.systemui.screenrecord.ScreenRecordingService.ACTION_STOP").putExtra("com.android.systemui.screenrecord.ScreenRecordingService.EXTRA_STOP_REASON", 1), 201326592)).build());
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", recordingServiceStrings.getTitle());
        this.notificationManager.notify(i, builderAddAction.addExtras(bundle).build());
    }
}
