package com.android.systemui.statusbar.notification.collection.listbuilder;

import com.android.systemui.statusbar.notification.collection.ShadeListBuilder$$ExternalSyntheticLambda0;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class SemiStableSort$sortTo$$inlined$sortBy$1 implements Comparator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShadeListBuilder$$ExternalSyntheticLambda0 $stableOrder$inlined;

    public /* synthetic */ SemiStableSort$sortTo$$inlined$sortBy$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Integer rank = this.$stableOrder$inlined.getRank(obj);
                rank.getClass();
                Integer rank2 = this.$stableOrder$inlined.getRank(obj2);
                rank2.getClass();
                return ComparisonsKt___ComparisonsJvmKt.compareValues(rank, rank2);
            default:
                Integer rank3 = this.$stableOrder$inlined.getRank(obj);
                rank3.getClass();
                Integer rank4 = this.$stableOrder$inlined.getRank(obj2);
                rank4.getClass();
                return ComparisonsKt___ComparisonsJvmKt.compareValues(rank3, rank4);
        }
    }
}
