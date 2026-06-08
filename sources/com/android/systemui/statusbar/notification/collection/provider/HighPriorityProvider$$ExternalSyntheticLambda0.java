package com.android.systemui.statusbar.notification.collection.provider;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HighPriorityProvider$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ HighPriorityProvider f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return this.f$0.isHighPriority((NotificationEntry) obj, this.f$1);
    }
}
