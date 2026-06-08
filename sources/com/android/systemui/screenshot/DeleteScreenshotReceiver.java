package com.android.systemui.screenshot;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DeleteScreenshotReceiver extends BroadcastReceiver {
    public final Executor backgroundExecutor;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.DeleteScreenshotReceiver$onReceive$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ Uri $uri;

        @Override // java.lang.Runnable
        public final void run() {
            this.$context.getContentResolver().delete(this.$uri, null, null);
        }
    }

    public DeleteScreenshotReceiver(Executor executor) {
        this.backgroundExecutor = executor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if (data == null) {
            return;
        }
        Executor executor = this.backgroundExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        anonymousClass1.$uri = data;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }
}
