package com.android.systemui.statusbar.notification.row;

import android.net.Uri;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationInlineImageResolver$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ NotificationInlineImageResolver f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        NotificationInlineImageResolver notificationInlineImageResolver = this.f$0;
        Uri uri = (Uri) obj;
        if (notificationInlineImageResolver.mImageCache.mCache.containsKey(uri)) {
            return;
        }
        notificationInlineImageResolver.mImageCache.preload(uri);
    }
}
