package androidx.lifecycle;

import android.os.Handler;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleOwner implements LifecycleOwner {
    public static final ProcessLifecycleOwner newInstance;
    public ProcessLifecycleOwner$$ExternalSyntheticLambda0 delayedPauseRunnable;
    public Handler handler;
    public boolean pauseSent;
    public LifecycleRegistry registry;
    public int resumedCounter;
    public int startedCounter;
    public boolean stopSent;

    static {
        ProcessLifecycleOwner processLifecycleOwner = new ProcessLifecycleOwner();
        processLifecycleOwner.pauseSent = true;
        processLifecycleOwner.stopSent = true;
        processLifecycleOwner.registry = new LifecycleRegistry(processLifecycleOwner, true);
        ProcessLifecycleOwner$$ExternalSyntheticLambda0 processLifecycleOwner$$ExternalSyntheticLambda0 = new ProcessLifecycleOwner$$ExternalSyntheticLambda0();
        processLifecycleOwner$$ExternalSyntheticLambda0.f$0 = processLifecycleOwner;
        VarHandle.storeStoreFence();
        processLifecycleOwner.delayedPauseRunnable = processLifecycleOwner$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        newInstance = processLifecycleOwner;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.registry;
    }
}
