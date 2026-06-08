package com.android.systemui.screenrecord.service;

import android.app.NotificationManager;
import android.content.Context;
import com.android.systemui.screenrecord.RecordingServiceStrings;
import com.android.systemui.screenrecord.notification.ScreenRecordingServiceNotificationInteractor;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ScreenRecordingService$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Context context = (Context) obj;
                int i = ScreenRecordingService.$r8$clinit;
                Object systemService = context.getSystemService((Class<Object>) NotificationManager.class);
                systemService.getClass();
                RecordingServiceStrings recordingServiceStrings = new RecordingServiceStrings(context.getResources());
                ScreenRecordingServiceNotificationInteractor screenRecordingServiceNotificationInteractor = new ScreenRecordingServiceNotificationInteractor();
                screenRecordingServiceNotificationInteractor.context = context;
                screenRecordingServiceNotificationInteractor.notificationManager = (NotificationManager) systemService;
                screenRecordingServiceNotificationInteractor.strings = recordingServiceStrings;
                screenRecordingServiceNotificationInteractor.serviceClass = ScreenRecordingService.class;
                VarHandle.storeStoreFence();
                return screenRecordingServiceNotificationInteractor;
            default:
                ((IScreenRecordingServiceCallback) obj).onRecordingStarted();
                return Unit.INSTANCE;
        }
    }
}
