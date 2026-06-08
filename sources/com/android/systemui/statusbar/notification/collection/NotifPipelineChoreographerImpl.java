package com.android.systemui.statusbar.notification.collection;

import android.view.Choreographer;
import com.android.systemui.util.ListenerSet;
import com.android.systemui.util.concurrency.DelayableExecutor;
import com.android.systemui.util.concurrency.ExecutorImpl;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotifPipelineChoreographerImpl {
    public final DelayableExecutor executor;
    public final NotifPipelineChoreographerImpl$frameCallback$1 frameCallback;
    public boolean isScheduled;
    public final ListenerSet listeners = new ListenerSet();
    public ExecutorImpl.ExecutionToken timeoutSubscription;
    public final Choreographer viewChoreographer;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.NotifPipelineChoreographerImpl$schedule$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements Runnable {
        public /* synthetic */ NotifPipelineChoreographerImpl $tmp0;

        @Override // java.lang.Runnable
        public final void run() {
            NotifPipelineChoreographerImpl notifPipelineChoreographerImpl = this.$tmp0;
            if (notifPipelineChoreographerImpl.isScheduled) {
                notifPipelineChoreographerImpl.isScheduled = false;
                notifPipelineChoreographerImpl.viewChoreographer.removeFrameCallback(notifPipelineChoreographerImpl.frameCallback);
                Iterator it = notifPipelineChoreographerImpl.listeners.listeners.iterator();
                while (it.hasNext()) {
                    ((Runnable) it.next()).run();
                }
            }
        }
    }

    public NotifPipelineChoreographerImpl(Choreographer choreographer, DelayableExecutor delayableExecutor) {
        this.viewChoreographer = choreographer;
        this.executor = delayableExecutor;
        NotifPipelineChoreographerImpl$frameCallback$1 notifPipelineChoreographerImpl$frameCallback$1 = new NotifPipelineChoreographerImpl$frameCallback$1();
        notifPipelineChoreographerImpl$frameCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.frameCallback = notifPipelineChoreographerImpl$frameCallback$1;
    }

    public final void schedule() {
        if (this.isScheduled) {
            return;
        }
        this.isScheduled = true;
        this.viewChoreographer.postFrameCallback(this.frameCallback);
        if (this.isScheduled) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.$tmp0 = this;
            VarHandle.storeStoreFence();
            this.timeoutSubscription = this.executor.executeDelayed(anonymousClass1, 100L);
        }
    }
}
