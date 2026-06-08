package com.android.systemui.qs.tileimpl;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class QSTileImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QSTileImpl f$0;

    public /* synthetic */ QSTileImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        QSTileImpl qSTileImpl = this.f$0;
        switch (i) {
            case 0:
                qSTileImpl.mLifecycle.setCurrentState(Lifecycle.State.CREATED);
                break;
            case 1:
                qSTileImpl.mLifecycle.setCurrentState(Lifecycle.State.DESTROYED);
                break;
            case 2:
                if (!qSTileImpl.mLifecycle.state.equals(Lifecycle.State.DESTROYED)) {
                    qSTileImpl.mLifecycle.setCurrentState(Lifecycle.State.RESUMED);
                    if (qSTileImpl.mReadyState == 0) {
                        qSTileImpl.mReadyState = 1;
                    }
                    qSTileImpl.refreshState();
                    break;
                }
                break;
            default:
                LifecycleRegistry lifecycleRegistry = qSTileImpl.mLifecycle;
                if (!lifecycleRegistry.state.equals(Lifecycle.State.DESTROYED)) {
                    lifecycleRegistry.setCurrentState(Lifecycle.State.STARTED);
                    break;
                }
                break;
        }
    }
}
