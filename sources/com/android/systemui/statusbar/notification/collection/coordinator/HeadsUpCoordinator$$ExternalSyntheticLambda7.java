package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpCoordinator$$ExternalSyntheticLambda7 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ HeadsUpCoordinator$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean zContainsKey;
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(((Function1) obj2).invoke(((NotificationEntry) obj).key) != GroupLocation.Detached);
            case 1:
                zContainsKey = ((Map) obj2).containsKey(((NotificationEntry) obj).mSbn.getGroupKey());
                break;
            default:
                zContainsKey = !Intrinsics.areEqual(((HeadsUpCoordinator.PostedEntry) obj).key, ((NotificationEntry) obj2).key);
                break;
        }
        return Boolean.valueOf(zContainsKey);
    }
}
