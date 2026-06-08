package androidx.compose.foundation.lazy.layout;

import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1 implements Comparator {
    public /* synthetic */ NearestRangeKeyIndexMap $previousKeyToIndexMap$inlined;
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ LazyLayoutItemAnimator$onMeasured$$inlined$sortBy$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.$r8$classId) {
        }
        return ComparisonsKt___ComparisonsJvmKt.compareValues(Integer.valueOf(this.$previousKeyToIndexMap$inlined.getIndex(((LazyLayoutMeasuredItem) obj2).getKey())), Integer.valueOf(this.$previousKeyToIndexMap$inlined.getIndex(((LazyLayoutMeasuredItem) obj).getKey())));
    }
}
