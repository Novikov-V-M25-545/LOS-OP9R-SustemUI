package com.android.systemui.bouncer.domain.interactor;

import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerCallbackInteractor;
import java.util.ArrayList;
import java.util.Iterator;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class PrimaryBouncerInteractor$showRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PrimaryBouncerInteractor this$0;

    public /* synthetic */ PrimaryBouncerInteractor$showRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                StateFlowImpl stateFlowImpl = this.this$0.repository._primaryBouncerShow;
                Boolean bool = Boolean.TRUE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, bool);
                StateFlowImpl stateFlowImpl2 = this.this$0.repository._primaryBouncerShowingSoon;
                Boolean bool2 = Boolean.FALSE;
                stateFlowImpl2.getClass();
                stateFlowImpl2.updateState(null, bool2);
                ArrayList arrayList = this.this$0.primaryBouncerCallbackInteractor.expansionCallbacks;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((PrimaryBouncerCallbackInteractor.PrimaryBouncerExpansionCallback) obj).onVisibilityChanged(true);
                }
                return;
            default:
                Iterator it = this.this$0.primaryBouncerCallbackInteractor.resetCallbacks.listeners.iterator();
                if (it.hasNext()) {
                    throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
                }
                return;
        }
    }
}
