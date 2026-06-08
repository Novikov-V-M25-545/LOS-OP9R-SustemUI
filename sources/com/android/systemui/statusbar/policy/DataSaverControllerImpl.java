package com.android.systemui.statusbar.policy;

import android.net.NetworkPolicyManager;
import android.os.Handler;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DataSaverControllerImpl implements CallbackController {
    public Handler mHandler;
    public ArrayList mListeners;
    public AnonymousClass1 mPolicyListener;
    public NetworkPolicyManager mPolicyManager;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.DataSaverControllerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 extends NetworkPolicyManager.Listener {

        /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.DataSaverControllerImpl$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class RunnableC04511 implements Runnable {
            public /* synthetic */ AnonymousClass1 this$1;
            public /* synthetic */ boolean val$isDataSaving;

            @Override // java.lang.Runnable
            public final void run() {
                ArrayList arrayList;
                DataSaverControllerImpl dataSaverControllerImpl = DataSaverControllerImpl.this;
                boolean z = this.val$isDataSaving;
                synchronized (dataSaverControllerImpl.mListeners) {
                    arrayList = new ArrayList(dataSaverControllerImpl.mListeners);
                }
                for (int i = 0; i < arrayList.size(); i++) {
                    ((DataSaverController$Listener) arrayList.get(i)).onDataSaverChanged(z);
                }
            }
        }

        public AnonymousClass1() {
        }

        public final void onRestrictBackgroundChanged(boolean z) {
            Handler handler = DataSaverControllerImpl.this.mHandler;
            RunnableC04511 runnableC04511 = new RunnableC04511();
            runnableC04511.this$1 = this;
            runnableC04511.val$isDataSaving = z;
            VarHandle.storeStoreFence();
            handler.post(runnableC04511);
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        DataSaverController$Listener dataSaverController$Listener = (DataSaverController$Listener) obj;
        synchronized (this.mListeners) {
            try {
                this.mListeners.add(dataSaverController$Listener);
                if (this.mListeners.size() == 1) {
                    this.mPolicyManager.registerListener(this.mPolicyListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        dataSaverController$Listener.onDataSaverChanged(this.mPolicyManager.getRestrictBackground());
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        DataSaverController$Listener dataSaverController$Listener = (DataSaverController$Listener) obj;
        synchronized (this.mListeners) {
            try {
                this.mListeners.remove(dataSaverController$Listener);
                if (this.mListeners.size() == 0) {
                    this.mPolicyManager.unregisterListener(this.mPolicyListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
