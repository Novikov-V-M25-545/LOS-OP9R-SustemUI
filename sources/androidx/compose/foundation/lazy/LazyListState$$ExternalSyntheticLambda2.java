package androidx.compose.foundation.lazy;

import java.util.Arrays;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyListState$$ExternalSyntheticLambda2 implements Function2 {
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LazyListState lazyListState = (LazyListState) obj2;
        return Arrays.asList(Integer.valueOf(lazyListState.scrollPosition.index$delegate.getIntValue()), Integer.valueOf(lazyListState.scrollPosition.scrollOffset$delegate.getIntValue()));
    }
}
