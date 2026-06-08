package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.headsup.HeadsUpManager;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class HeadsUpCoordinatorKt {
    public static final void access$modifyHuns(HeadsUpManager headsUpManager, Function1 function1) {
        HunMutatorImpl hunMutatorImpl = new HunMutatorImpl();
        hunMutatorImpl.headsUpManager = headsUpManager;
        ArrayList arrayList = new ArrayList();
        hunMutatorImpl.deferred = arrayList;
        VarHandle.storeStoreFence();
        function1.invoke(hunMutatorImpl);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Pair pair = (Pair) obj;
            ((HeadsUpManagerImpl) hunMutatorImpl.headsUpManager).removeNotification((String) pair.component1(), "commitModifications", ((Boolean) pair.component2()).booleanValue());
        }
        hunMutatorImpl.deferred.clear();
    }
}
