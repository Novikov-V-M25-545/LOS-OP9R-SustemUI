package com.android.systemui.qs.tiles.dialog;

import com.android.systemui.qs.tiles.dialog.InternetDetailsContentController;
import java.util.Set;
import java.util.function.Predicate;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InternetDetailsContentController$$ExternalSyntheticLambda1 implements Predicate {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Set f$0;

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean zAdd;
        int i = this.$r8$classId;
        Set set = this.f$0;
        InternetDetailsContentController.C1DisplayInfo c1DisplayInfo = (InternetDetailsContentController.C1DisplayInfo) obj;
        switch (i) {
            case 0:
                zAdd = set.add(c1DisplayInfo.originalName);
                break;
            default:
                zAdd = set.add(c1DisplayInfo.uniqueName);
                break;
        }
        return !zAdd;
    }
}
