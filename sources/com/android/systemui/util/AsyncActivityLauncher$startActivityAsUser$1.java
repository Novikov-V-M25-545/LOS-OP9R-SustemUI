package com.android.systemui.util;

import android.app.IApplicationThread;
import android.app.ProfilerInfo;
import android.app.WaitResult;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.UserHandle;
import com.android.systemui.mediaprojection.appselector.MediaProjectionAppSelectorActivity$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AsyncActivityLauncher$startActivityAsUser$1 implements Runnable {
    public /* synthetic */ Bundle $activityOptions;
    public /* synthetic */ Intent $intent;
    public /* synthetic */ UserHandle $userHandle;
    public /* synthetic */ AsyncActivityLauncher this$0;

    /* JADX INFO: renamed from: com.android.systemui.util.AsyncActivityLauncher$startActivityAsUser$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ WaitResult $waitResult;
        public /* synthetic */ AsyncActivityLauncher this$0;

        @Override // java.lang.Runnable
        public final void run() {
            MediaProjectionAppSelectorActivity$$ExternalSyntheticLambda0 mediaProjectionAppSelectorActivity$$ExternalSyntheticLambda0 = this.this$0.pendingCallback;
            if (mediaProjectionAppSelectorActivity$$ExternalSyntheticLambda0 != null) {
                WaitResult waitResult = this.$waitResult;
                waitResult.getClass();
                mediaProjectionAppSelectorActivity$$ExternalSyntheticLambda0.invoke(waitResult);
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        AsyncActivityLauncher asyncActivityLauncher = this.this$0;
        WaitResult waitResultStartActivityAndWait = asyncActivityLauncher.activityTaskManager.startActivityAndWait((IApplicationThread) null, asyncActivityLauncher.context.getPackageName(), this.this$0.context.getAttributionTag(), this.$intent, (String) null, (IBinder) null, (String) null, 0, 0, (ProfilerInfo) null, this.$activityOptions, this.$userHandle.getIdentifier());
        AsyncActivityLauncher asyncActivityLauncher2 = this.this$0;
        Executor executor = asyncActivityLauncher2.mainExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = asyncActivityLauncher2;
        anonymousClass1.$waitResult = waitResultStartActivityAndWait;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }
}
