package com.android.systemui.statusbar.notification.collection.coordinator;

import androidx.compose.runtime.ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HeadsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1 implements Runnable {
    public /* synthetic */ NotificationEntry $entry;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ int $reason;
    public /* synthetic */ HeadsUpCoordinator this$0;

    public /* synthetic */ HeadsUpCoordinator$mLifetimeExtender$1$maybeExtendLifetime$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((HeadsUpManagerImpl) this.this$0.mHeadsUpManager).removeNotification(this.$entry.key, ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.$reason, "cancel lifetime extension - extended for reason: ", ", isSticky: true"), true);
                break;
            default:
                ((HeadsUpManagerImpl) this.this$0.mHeadsUpManager).removeNotification(this.$entry.key, ParcelableSnapshotMutableState$Companion$CREATOR$1$$ExternalSyntheticOutline0.m(this.$reason, "lifetime extension - extended for reason: ", ", isSticky: false"), false);
                break;
        }
    }
}
