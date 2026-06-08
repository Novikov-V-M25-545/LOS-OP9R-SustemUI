package com.android.systemui.statusbar.notification.row;

import android.app.NotificationChannel;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ChannelEditorDialogController$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ ChannelEditorDialogController f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ChannelEditorDialogController channelEditorDialogController = this.f$0;
        String id = ((NotificationChannel) obj).getId();
        NotificationChannel notificationChannel = channelEditorDialogController.channel;
        notificationChannel.getClass();
        return Boolean.valueOf(Intrinsics.areEqual(id, notificationChannel.getId()));
    }
}
