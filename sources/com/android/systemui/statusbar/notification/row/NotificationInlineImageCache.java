package com.android.systemui.statusbar.notification.row;

import android.net.Uri;
import android.os.AsyncTask;
import java.lang.invoke.VarHandle;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationInlineImageCache {
    public ConcurrentHashMap mCache;
    public NotificationInlineImageResolver mResolver;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class PreloadImageTask extends AsyncTask {
        public NotificationInlineImageResolver mResolver;

        @Override // android.os.AsyncTask
        public final Object doInBackground(Object[] objArr) {
            return this.mResolver.resolveImage(((Uri[]) objArr)[0]);
        }
    }

    public final void preload(Uri uri) {
        NotificationInlineImageResolver notificationInlineImageResolver = this.mResolver;
        PreloadImageTask preloadImageTask = new PreloadImageTask();
        preloadImageTask.mResolver = notificationInlineImageResolver;
        VarHandle.storeStoreFence();
        preloadImageTask.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, uri);
        this.mCache.put(uri, preloadImageTask);
    }
}
