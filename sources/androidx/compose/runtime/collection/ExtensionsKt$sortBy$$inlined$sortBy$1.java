package androidx.compose.runtime.collection;

import androidx.compose.runtime.MovableContentState$$ExternalSyntheticLambda0;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt___ComparisonsJvmKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ExtensionsKt$sortBy$$inlined$sortBy$1 implements Comparator {
    public /* synthetic */ MovableContentState$$ExternalSyntheticLambda0 $selector;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        MovableContentState$$ExternalSyntheticLambda0 movableContentState$$ExternalSyntheticLambda0 = this.$selector;
        return ComparisonsKt___ComparisonsJvmKt.compareValues((Comparable) movableContentState$$ExternalSyntheticLambda0.invoke(obj), (Comparable) movableContentState$$ExternalSyntheticLambda0.invoke(obj2));
    }
}
