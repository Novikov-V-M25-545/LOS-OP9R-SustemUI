package com.android.systemui.communal.smartspace;

import android.app.smartspace.SmartspaceSession;
import com.android.systemui.plugins.BcSmartspaceDataPlugin;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalSmartspaceController$sessionListener$1 implements SmartspaceSession.OnTargetsAvailableListener {
    public /* synthetic */ CommunalSmartspaceController this$0;

    public final void onTargetsAvailable(List list) {
        this.this$0.execution.assertIsMainThread();
        CommunalSmartspaceController communalSmartspaceController = this.this$0;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            communalSmartspaceController.getClass();
            arrayList.add(obj);
        }
        BcSmartspaceDataPlugin bcSmartspaceDataPlugin = this.this$0.plugin;
        if (bcSmartspaceDataPlugin != null) {
            bcSmartspaceDataPlugin.onTargetsAvailable(arrayList);
        }
    }
}
