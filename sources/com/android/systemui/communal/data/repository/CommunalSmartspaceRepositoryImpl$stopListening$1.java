package com.android.systemui.communal.data.repository;

import android.app.smartspace.SmartspaceSession;
import android.util.Log;
import com.android.systemui.communal.smartspace.CommunalSmartspaceController;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import com.android.systemui.util.concurrency.ExecutionImpl;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalSmartspaceRepositoryImpl$stopListening$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CommunalSmartspaceRepositoryImpl this$0;

    public /* synthetic */ CommunalSmartspaceRepositoryImpl$stopListening$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                CommunalSmartspaceRepositoryImpl communalSmartspaceRepositoryImpl = this.this$0;
                CommunalSmartspaceController communalSmartspaceController = communalSmartspaceRepositoryImpl.communalSmartspaceController;
                BcSmartspaceDataPlugin bcSmartspaceDataPlugin = communalSmartspaceController.plugin;
                ExecutionImpl executionImpl = communalSmartspaceController.execution;
                executionImpl.assertIsMainThread();
                if (bcSmartspaceDataPlugin != null) {
                    bcSmartspaceDataPlugin.unregisterListener(communalSmartspaceRepositoryImpl);
                }
                communalSmartspaceController.listeners.remove(communalSmartspaceRepositoryImpl);
                if (communalSmartspaceController.listeners.isEmpty()) {
                    executionImpl.assertIsMainThread();
                    SmartspaceSession smartspaceSession = communalSmartspaceController.session;
                    if (smartspaceSession != null) {
                        smartspaceSession.removeOnTargetsAvailableListener(communalSmartspaceController.sessionListener);
                        smartspaceSession.close();
                        communalSmartspaceController.session = null;
                        if (bcSmartspaceDataPlugin != null) {
                            bcSmartspaceDataPlugin.setEventDispatcher(null);
                        }
                        if (bcSmartspaceDataPlugin != null) {
                            bcSmartspaceDataPlugin.onTargetsAvailable(EmptyList.INSTANCE);
                        }
                        Log.d("CommunalSmartspaceCtrlr", "Ending smartspace session for communal");
                        break;
                    }
                }
                break;
            default:
                CommunalSmartspaceRepositoryImpl communalSmartspaceRepositoryImpl2 = this.this$0;
                CommunalSmartspaceController communalSmartspaceController2 = communalSmartspaceRepositoryImpl2.communalSmartspaceController;
                BcSmartspaceDataPlugin bcSmartspaceDataPlugin2 = communalSmartspaceController2.plugin;
                communalSmartspaceController2.execution.assertIsMainThread();
                if (bcSmartspaceDataPlugin2 != null) {
                    bcSmartspaceDataPlugin2.registerListener(communalSmartspaceRepositoryImpl2);
                }
                communalSmartspaceController2.listeners.add(communalSmartspaceRepositoryImpl2);
                communalSmartspaceController2.connectSession();
                break;
        }
    }
}
