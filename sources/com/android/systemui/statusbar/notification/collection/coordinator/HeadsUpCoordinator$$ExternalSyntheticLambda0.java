package com.android.systemui.statusbar.notification.collection.coordinator;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.collection.coordinator.HeadsUpCoordinator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpCoordinator$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HeadsUpCoordinator f$0;

    public /* synthetic */ HeadsUpCoordinator$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        HeadsUpCoordinator headsUpCoordinator = this.f$0;
        switch (i) {
            case 0:
                HunMutatorImpl hunMutatorImpl = (HunMutatorImpl) obj;
                for (HeadsUpCoordinator.PostedEntry postedEntry : CollectionsKt.toList(headsUpCoordinator.mPostedEntries.values())) {
                    if (!postedEntry.entry.mSbn.isGroup()) {
                        headsUpCoordinator.handlePostedEntry(postedEntry, hunMutatorImpl, "non-group");
                        headsUpCoordinator.mPostedEntries.remove(postedEntry.key);
                    }
                }
                return Unit.INSTANCE;
            default:
                return Boolean.valueOf(!headsUpCoordinator.mPostedEntries.containsKey(((NotificationEntry) obj).key));
        }
    }
}
