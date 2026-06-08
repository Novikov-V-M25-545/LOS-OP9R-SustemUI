package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyGridMeasureKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 f$0;
    public /* synthetic */ LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1 = this.f$0;
        LazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1 = this.f$1;
        int iIntValue = ((Integer) obj).intValue();
        LazyGridSpanLayoutProvider lazyGridSpanLayoutProvider = lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1.spanLayoutProvider;
        int i = lazyGridSpanLayoutProvider.slotsPerLine;
        int iSpanOf = lazyGridSpanLayoutProvider.spanOf(iIntValue);
        return lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1.m157getAndMeasurem8Kt_7k(iIntValue, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredLineProvider$1.m158childConstraintsJhjzzOo$foundation(0, iSpanOf), 0, iSpanOf, lazyGridKt$rememberLazyGridMeasurePolicy$1$1$measuredItemProvider$1.defaultMainAxisSpacing);
    }
}
