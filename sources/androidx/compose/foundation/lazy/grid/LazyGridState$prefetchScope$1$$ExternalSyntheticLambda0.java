package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.lazy.layout.PrefetchHandleProvider;
import androidx.compose.ui.layout.SubcomposeLayoutState;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyGridState$prefetchScope$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ List f$0;
    public /* synthetic */ Ref$IntRef f$1;
    public /* synthetic */ List f$2;
    public /* synthetic */ LazyGridMeasureResult f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long jMo561getSizeYEO4UFw;
        List list = this.f$0;
        Ref$IntRef ref$IntRef = this.f$1;
        List list2 = this.f$2;
        LazyGridMeasureResult lazyGridMeasureResult = this.f$5;
        PrefetchHandleProvider.HandleAndRequestImpl handleAndRequestImpl = (PrefetchHandleProvider.HandleAndRequestImpl) obj;
        SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle = handleAndRequestImpl.precomposeHandle;
        int placeablesCount = precomposedSlotHandle != null ? precomposedSlotHandle.getPlaceablesCount() : 0;
        int i = 0;
        for (int i2 = 0; i2 < placeablesCount; i2++) {
            if (lazyGridMeasureResult.orientation == Orientation.Vertical) {
                SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle2 = handleAndRequestImpl.precomposeHandle;
                jMo561getSizeYEO4UFw = 4294967295L & (precomposedSlotHandle2 != null ? precomposedSlotHandle2.mo561getSizeYEO4UFw(i2) : 0L);
            } else {
                SubcomposeLayoutState.PrecomposedSlotHandle precomposedSlotHandle3 = handleAndRequestImpl.precomposeHandle;
                jMo561getSizeYEO4UFw = (precomposedSlotHandle3 != null ? precomposedSlotHandle3.mo561getSizeYEO4UFw(i2) : 0L) >> 32;
            }
            i += (int) jMo561getSizeYEO4UFw;
        }
        if (list != null) {
            list.add(Integer.valueOf(i));
        }
        if (ref$IntRef.element != list2.size()) {
            ref$IntRef.element++;
        }
        return Unit.INSTANCE;
    }
}
