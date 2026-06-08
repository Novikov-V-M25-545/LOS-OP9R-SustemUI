package com.android.systemui.media;

import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.util.Objects;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotificationMediaManager$3$$ExternalSyntheticLambda0 implements Predicate {
    public /* synthetic */ String f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return Objects.equals(((NotificationEntry) obj).key, this.f$0);
    }
}
