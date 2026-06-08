package com.android.systemui.complication;

import java.util.Collection;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ComplicationHostViewController$$ExternalSyntheticLambda4 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean zContains;
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                zContains = ((Collection) obj2).contains((ComplicationId) obj);
                break;
            default:
                zContains = ((ComplicationHostViewController) obj2).mComplications.containsKey(((ComplicationViewModel) obj).mId);
                break;
        }
        return !zContains;
    }
}
