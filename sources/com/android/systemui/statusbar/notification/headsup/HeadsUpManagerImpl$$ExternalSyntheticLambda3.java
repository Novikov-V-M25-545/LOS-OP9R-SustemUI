package com.android.systemui.statusbar.notification.headsup;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import com.android.systemui.statusbar.notification.headsup.HeadsUpManagerImpl;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HeadsUpManagerImpl$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ HeadsUpManagerImpl f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        HeadsUpManagerImpl headsUpManagerImpl = this.f$0;
        if (headsUpManagerImpl.mHeadsUpEntryMap.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (HeadsUpManagerImpl.HeadsUpEntry headsUpEntry : headsUpManagerImpl.mHeadsUpEntryMap.values()) {
            sb.append("\n ");
            NotificationEntry notificationEntry = headsUpEntry.mEntry;
            sb.append(notificationEntry == null ? "null" : notificationEntry.key);
        }
        return sb.toString();
    }
}
