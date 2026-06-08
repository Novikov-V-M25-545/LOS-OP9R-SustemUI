package com.android.systemui.statusbar.pipeline.wifi.data.repository.prod;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WifiRepositoryImpl$lifecycle$1$2 implements Runnable {
    public /* synthetic */ Object $it;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ WifiRepositoryImpl$lifecycle$1$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((LifecycleRegistry) this.$it).setCurrentState(Lifecycle.State.CREATED);
                break;
            case 1:
                ((WifiRepositoryImpl) this.$it).lifecycle.setCurrentState(Lifecycle.State.STARTED);
                break;
            default:
                ((WifiRepositoryImpl) this.$it).lifecycle.setCurrentState(Lifecycle.State.CREATED);
                break;
        }
    }
}
