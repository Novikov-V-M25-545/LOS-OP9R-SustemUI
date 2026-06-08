package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.lazy.grid.LazyGridSpanLayoutProvider;
import androidx.compose.ui.unit.Constraints;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyGridKt$rememberLazyGridMeasurePolicy$1$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ LazyGridSpanLayoutProvider f$0;
    public /* synthetic */ LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider = this.f$0;
        LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 = this.f$1;
        LazyGridSpanLayoutProvider.LineConfiguration lineConfiguration = lazyGridSpanLayoutProvider.getLineConfiguration(((Integer) obj).intValue());
        int i = lineConfiguration.firstItemIndex;
        ArrayList arrayList = new ArrayList(lineConfiguration.spans.size());
        List list = lineConfiguration.spans;
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int i4 = (int) ((GridItemSpan) list.get(i3)).packedValue;
            arrayList.add(new Pair(Integer.valueOf(i), Constraints.m717boximpl(lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1.m158childConstraintsJhjzzOo$foundation(i2, i4))));
            i++;
            i2 += i4;
        }
        return arrayList;
    }
}
