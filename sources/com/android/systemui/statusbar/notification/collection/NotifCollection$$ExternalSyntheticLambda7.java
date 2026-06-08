package com.android.systemui.statusbar.notification.collection;

import java.util.Objects;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotifCollection$$ExternalSyntheticLambda7 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;

    public /* synthetic */ NotifCollection$$ExternalSyntheticLambda7(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i = this.$r8$classId;
        String str = this.f$0;
        NotificationEntry notificationEntry = (NotificationEntry) obj;
        switch (i) {
        }
        return Objects.equals(notificationEntry.mSbn.getGroupKey(), str);
    }
}
