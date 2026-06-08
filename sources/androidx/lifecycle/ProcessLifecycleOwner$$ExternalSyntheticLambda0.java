package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ProcessLifecycleOwner$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ProcessLifecycleOwner f$0;

    @Override // java.lang.Runnable
    public final void run() {
        ProcessLifecycleOwner processLifecycleOwner = this.f$0;
        LifecycleRegistry lifecycleRegistry = processLifecycleOwner.registry;
        if (processLifecycleOwner.resumedCounter == 0) {
            processLifecycleOwner.pauseSent = true;
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        }
        if (processLifecycleOwner.startedCounter == 0 && processLifecycleOwner.pauseSent) {
            lifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
            processLifecycleOwner.stopSent = true;
        }
    }
}
