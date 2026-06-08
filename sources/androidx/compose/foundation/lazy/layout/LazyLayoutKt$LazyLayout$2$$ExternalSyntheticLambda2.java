package androidx.compose.foundation.lazy.layout;

import androidx.collection.IntObjectMapKt;
import androidx.compose.ui.layout.SubcomposeMeasureScope;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyLayoutKt$LazyLayout$2$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ LazyLayoutItemContentFactory f$0;
    public /* synthetic */ LazyLayoutMeasurePolicy f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        LazyLayoutItemContentFactory lazyLayoutItemContentFactory = this.f$0;
        LazyLayoutMeasurePolicy lazyLayoutMeasurePolicy = this.f$1;
        LazyLayoutMeasureScopeImpl lazyLayoutMeasureScopeImpl = new LazyLayoutMeasureScopeImpl();
        lazyLayoutMeasureScopeImpl.itemContentFactory = lazyLayoutItemContentFactory;
        lazyLayoutMeasureScopeImpl.subcomposeMeasureScope = (SubcomposeMeasureScope) obj;
        lazyLayoutMeasureScopeImpl.itemProvider = (LazyLayoutItemProvider) lazyLayoutItemContentFactory.itemProvider.invoke();
        IntObjectMapKt.mutableIntObjectMapOf();
        lazyLayoutMeasureScopeImpl.measurablesCache = IntObjectMapKt.mutableIntObjectMapOf();
        VarHandle.storeStoreFence();
        return lazyLayoutMeasurePolicy.mo149measure0kLqBqw(lazyLayoutMeasureScopeImpl, ((Constraints) obj2).value);
    }
}
