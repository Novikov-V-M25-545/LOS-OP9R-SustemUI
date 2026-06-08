package com.android.systemui.screenrecord.service;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import com.android.systemui.screenrecord.RecordingServiceStrings;
import com.android.systemui.screenrecord.ScreenMediaRecorder;
import com.android.systemui.screenrecord.notification.ScreenRecordingServiceNotificationInteractor;
import com.android.systemui.screenrecord.service.ScreenRecordingService;
import com.android.wm.shell.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenRecordingService$$ExternalSyntheticLambda1 implements Function3 {
    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ScreenRecordingService.RecordingContext recordingContext = (ScreenRecordingService.RecordingContext) obj2;
        ScreenMediaRecorder.SavedRecording savedRecording = (ScreenMediaRecorder.SavedRecording) obj3;
        ScreenRecordingServiceNotificationInteractor screenRecordingServiceNotificationInteractor = ((ScreenRecordingService) obj).notificationInteractor;
        if (screenRecordingServiceNotificationInteractor == null) {
            screenRecordingServiceNotificationInteractor = null;
        }
        int i = recordingContext.notificationId;
        RecordingServiceStrings recordingServiceStrings = screenRecordingServiceNotificationInteractor.strings;
        screenRecordingServiceNotificationInteractor.notifyGroupSummary(4274, recordingServiceStrings.getSaveTitle(), "screen_record_saved");
        Intent dataAndType = new Intent("android.intent.action.VIEW").setFlags(268435457).setDataAndType(savedRecording.mUri, "video/mp4");
        dataAndType.getClass();
        Notification.Builder group = new Notification.Builder(screenRecordingServiceNotificationInteractor.context, "screen_record").setSmallIcon(R.drawable.ic_screenrecord).setContentTitle(recordingServiceStrings.getSaveTitle()).setContentText(recordingServiceStrings.res.getString(R.string.screenrecord_save_text)).setContentIntent(PendingIntent.getActivity(screenRecordingServiceNotificationInteractor.context, 2, dataAndType, 67108864)).addAction(new Notification.Action.Builder(Icon.createWithResource(screenRecordingServiceNotificationInteractor.context, R.drawable.ic_screenrecord), recordingServiceStrings.res.getString(R.string.screenrecord_share_label), PendingIntent.getService(screenRecordingServiceNotificationInteractor.context, 2, new Intent(screenRecordingServiceNotificationInteractor.context, (Class<?>) screenRecordingServiceNotificationInteractor.serviceClass).setAction("com.android.systemui.screenrecord.ScreenRecordingService.ACTION_SHARE").setDataAndType(savedRecording.mUri, "video/mp4"), 201326592)).build()).setAutoCancel(true).setGroup("screen_record_saved");
        Bundle bundle = new Bundle();
        bundle.putString("android.substName", recordingServiceStrings.getTitle());
        Notification.Builder builderAddExtras = group.addExtras(bundle);
        Icon icon = savedRecording.mThumbnailIcon;
        if (icon != null) {
            builderAddExtras.setStyle(new Notification.BigPictureStyle().bigPicture(icon).showBigPictureWhenCollapsed(true));
        }
        screenRecordingServiceNotificationInteractor.notificationManager.notify(i, builderAddExtras.build());
        return Unit.INSTANCE;
    }
}
