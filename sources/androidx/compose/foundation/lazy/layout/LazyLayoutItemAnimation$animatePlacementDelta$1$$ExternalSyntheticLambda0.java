package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.unit.IntOffset;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyLayoutItemAnimation$animatePlacementDelta$1$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ LazyLayoutItemAnimation f$0;
    public /* synthetic */ long f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        LazyLayoutItemAnimation lazyLayoutItemAnimation = this.f$0;
        long jM751minusqkQi6aY = IntOffset.m751minusqkQi6aY(((IntOffset) ((Animatable) obj).internalState.value$delegate.getValue()).packedValue, this.f$1);
        int i = LazyLayoutItemAnimation.$r8$clinit;
        lazyLayoutItemAnimation.m163setPlacementDeltagyyYBs(jM751minusqkQi6aY);
        lazyLayoutItemAnimation.onLayerPropertyChanged.invoke();
        return Unit.INSTANCE;
    }
}
