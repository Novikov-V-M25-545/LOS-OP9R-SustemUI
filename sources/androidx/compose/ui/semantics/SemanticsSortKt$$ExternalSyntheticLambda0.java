package androidx.compose.ui.semantics;

import java.util.Comparator;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SemanticsSortKt$$ExternalSyntheticLambda0 implements Comparator {
    public /* synthetic */ Function2 f$0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ((Number) this.f$0.invoke(obj, obj2)).intValue();
    }
}
