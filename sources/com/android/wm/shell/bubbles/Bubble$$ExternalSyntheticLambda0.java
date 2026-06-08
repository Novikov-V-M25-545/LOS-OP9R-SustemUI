package com.android.wm.shell.bubbles;

import android.app.PendingIntent;
import com.android.wm.shell.bubbles.Bubbles;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Bubble$$ExternalSyntheticLambda0 implements PendingIntent.CancelListener {
    public /* synthetic */ Bubble f$0;
    public /* synthetic */ Executor f$1;
    public /* synthetic */ Bubbles.PendingIntentCanceledListener f$2;

    public final void onCanceled(PendingIntent pendingIntent) {
        Bubble bubble = this.f$0;
        Executor executor = this.f$1;
        Bubbles.PendingIntentCanceledListener pendingIntentCanceledListener = this.f$2;
        PendingIntent pendingIntent2 = bubble.mPendingIntent;
        if (pendingIntent2 != null) {
            pendingIntent2.unregisterCancelListener(bubble.mPendingIntentCancelListener);
        }
        Bubble$$ExternalSyntheticLambda1 bubble$$ExternalSyntheticLambda1 = new Bubble$$ExternalSyntheticLambda1();
        bubble$$ExternalSyntheticLambda1.f$0 = bubble;
        bubble$$ExternalSyntheticLambda1.f$1 = pendingIntentCanceledListener;
        VarHandle.storeStoreFence();
        executor.execute(bubble$$ExternalSyntheticLambda1);
    }
}
