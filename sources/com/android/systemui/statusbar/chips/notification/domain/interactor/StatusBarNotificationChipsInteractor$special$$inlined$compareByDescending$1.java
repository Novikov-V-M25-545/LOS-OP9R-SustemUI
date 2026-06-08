package com.android.systemui.statusbar.chips.notification.domain.interactor;

import com.android.systemui.statusbar.chips.notification.domain.model.NotificationChipModel;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarNotificationChipsInteractor$special$$inlined$compareByDescending$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        NotificationChipModel notificationChipModel = (NotificationChipModel) obj2;
        long j = notificationChipModel.creationTime;
        Long l = notificationChipModel.lastAppVisibleTime;
        Long lValueOf = Long.valueOf(Math.max(j, l != null ? l.longValue() : Long.MIN_VALUE));
        NotificationChipModel notificationChipModel2 = (NotificationChipModel) obj;
        long j2 = notificationChipModel2.creationTime;
        Long l2 = notificationChipModel2.lastAppVisibleTime;
        return ComparisonsKt___ComparisonsJvmKt.compareValues(lValueOf, Long.valueOf(Math.max(j2, l2 != null ? l2.longValue() : Long.MIN_VALUE)));
    }
}
