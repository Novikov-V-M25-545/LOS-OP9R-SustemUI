package com.android.systemui.statusbar.notification.row;

import android.net.Uri;
import android.os.SystemClock;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationInlineImageResolver$$ExternalSyntheticLambda1 implements Consumer {
    public /* synthetic */ NotificationInlineImageResolver f$0;
    public /* synthetic */ long f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationInlineImageResolver notificationInlineImageResolver = this.f$0;
        long j = this.f$1;
        notificationInlineImageResolver.getClass();
        notificationInlineImageResolver.loadImageFromCache((Uri) obj, j - SystemClock.elapsedRealtime());
    }
}
