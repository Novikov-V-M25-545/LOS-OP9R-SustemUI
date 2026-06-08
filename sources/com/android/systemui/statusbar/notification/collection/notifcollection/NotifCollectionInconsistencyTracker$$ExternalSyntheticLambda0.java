package com.android.systemui.statusbar.notification.collection.notifcollection;

import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotifCollectionInconsistencyTracker$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Set f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zContains;
        int i = this.$r8$classId;
        Set set = this.f$0;
        String str = (String) obj;
        switch (i) {
            case 0:
                zContains = set.contains(str);
                break;
            default:
                zContains = set.contains(str);
                break;
        }
        return Boolean.valueOf(!zContains);
    }
}
