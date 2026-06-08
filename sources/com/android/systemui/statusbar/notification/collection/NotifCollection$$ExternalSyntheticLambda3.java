package com.android.systemui.statusbar.notification.collection;

import android.util.ArrayMap;
import com.android.systemui.statusbar.notification.collection.coalescer.GroupCoalescer;
import java.util.Collections;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NotifCollection$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ NotifCollection$$ExternalSyntheticLambda3(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return ((Map) obj).keySet();
            default:
                return Collections.unmodifiableSet(((ArrayMap) ((GroupCoalescer) obj).mCoalescedEvents).keySet());
        }
    }
}
