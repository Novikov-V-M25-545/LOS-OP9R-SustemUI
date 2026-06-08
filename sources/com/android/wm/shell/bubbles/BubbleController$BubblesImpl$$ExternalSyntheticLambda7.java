package com.android.wm.shell.bubbles;

import android.app.NotificationChannel;
import android.os.UserHandle;
import com.android.wm.shell.bubbles.BubbleController;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class BubbleController$BubblesImpl$$ExternalSyntheticLambda7 implements Runnable {
    public /* synthetic */ BubbleController.BubblesImpl f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ UserHandle f$2;
    public /* synthetic */ NotificationChannel f$3;
    public /* synthetic */ int f$4;

    @Override // java.lang.Runnable
    public final void run() {
        BubbleController.BubblesImpl bubblesImpl = this.f$0;
        bubblesImpl.this$0.onNotificationChannelModified(this.f$1, this.f$2, this.f$3, this.f$4);
    }
}
