package androidx.compose.foundation.lazy.layout;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class LazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GraphicsLayer f$0;
    public /* synthetic */ LazyLayoutItemAnimation f$1;

    public /* synthetic */ LazyLayoutItemAnimation$animateAppearance$2$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                GraphicsLayer graphicsLayer = this.f$0;
                LazyLayoutItemAnimation lazyLayoutItemAnimation = this.f$1;
                graphicsLayer.setAlpha(((Number) ((Animatable) obj).internalState.value$delegate.getValue()).floatValue());
                lazyLayoutItemAnimation.onLayerPropertyChanged.invoke();
                break;
            default:
                GraphicsLayer graphicsLayer2 = this.f$0;
                LazyLayoutItemAnimation lazyLayoutItemAnimation2 = this.f$1;
                graphicsLayer2.setAlpha(((Number) ((Animatable) obj).internalState.value$delegate.getValue()).floatValue());
                lazyLayoutItemAnimation2.onLayerPropertyChanged.invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
