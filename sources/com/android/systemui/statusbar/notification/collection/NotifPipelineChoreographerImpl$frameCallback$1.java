package com.android.systemui.statusbar.notification.collection;

import android.view.Choreographer;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifPipelineChoreographerImpl$frameCallback$1 implements Choreographer.FrameCallback {
    public /* synthetic */ NotifPipelineChoreographerImpl this$0;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        NotifPipelineChoreographerImpl notifPipelineChoreographerImpl = this.this$0;
        if (notifPipelineChoreographerImpl.isScheduled) {
            notifPipelineChoreographerImpl.isScheduled = false;
            ExecutorImpl.ExecutionToken executionToken = notifPipelineChoreographerImpl.timeoutSubscription;
            if (executionToken != null) {
                executionToken.run();
            }
            Iterator it = this.this$0.listeners.listeners.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
        }
    }
}
