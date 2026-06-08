package com.android.systemui.broadcast;

import android.content.Context;
import android.content.Intent;
import com.android.systemui.util.wakelock.WakeLock;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BroadcastSender {
    public final Executor bgExecutor;
    public final Context context;
    public final WakeLock.Builder wakeLockBuilder;

    /* JADX INFO: renamed from: com.android.systemui.broadcast.BroadcastSender$sendInBackground$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ WakeLock $broadcastWakelock;
        public /* synthetic */ Function0 $callable;
        public /* synthetic */ String $reason;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.$callable.invoke();
            } finally {
                this.$broadcastWakelock.release(this.$reason);
            }
        }
    }

    public BroadcastSender(Context context, WakeLock.Builder builder, Executor executor) {
        this.context = context;
        this.wakeLockBuilder = builder;
        this.bgExecutor = executor;
    }

    public final void closeSystemDialogs() {
        BroadcastSender$$ExternalSyntheticLambda0 broadcastSender$$ExternalSyntheticLambda0 = new BroadcastSender$$ExternalSyntheticLambda0();
        broadcastSender$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        sendInBackground("closeSystemDialogs", broadcastSender$$ExternalSyntheticLambda0);
    }

    public final void sendBroadcast(Intent intent) {
        String strValueOf = String.valueOf(intent);
        BroadcastSender$$ExternalSyntheticLambda1 broadcastSender$$ExternalSyntheticLambda1 = new BroadcastSender$$ExternalSyntheticLambda1(0);
        broadcastSender$$ExternalSyntheticLambda1.f$0 = this;
        broadcastSender$$ExternalSyntheticLambda1.f$1 = intent;
        VarHandle.storeStoreFence();
        sendInBackground(strValueOf, broadcastSender$$ExternalSyntheticLambda1);
    }

    public final void sendInBackground(String str, Function0 function0) {
        WakeLock.Builder builder = this.wakeLockBuilder;
        builder.mTag = "SysUI:BroadcastSender";
        builder.mMaxTimeout = 5000L;
        WakeLock wakeLockBuild = builder.build();
        wakeLockBuild.acquire(str);
        Executor executor = this.bgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$callable = function0;
        anonymousClass1.$broadcastWakelock = wakeLockBuild;
        anonymousClass1.$reason = str;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }
}
