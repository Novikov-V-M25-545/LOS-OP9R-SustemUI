package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyLayoutPinnableItemKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Object f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ LazyLayoutPinnedItemList f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f$0;
        int i = this.f$1;
        LazyLayoutPinnedItemList lazyLayoutPinnedItemList = this.f$2;
        Function2 function2 = this.f$3;
        int i2 = this.f$4;
        ((Integer) obj2).intValue();
        LazyLayoutPinnableItemKt.LazyLayoutPinnableItem(obj3, i, lazyLayoutPinnedItemList, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
        return Unit.INSTANCE;
    }
}
