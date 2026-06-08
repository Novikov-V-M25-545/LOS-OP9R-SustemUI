package androidx.compose.material3;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FloatingToolbarKt$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ Shape f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Shape shape = this.f$0;
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) obj;
        reusableGraphicsLayerScope.setShadowElevation(reusableGraphicsLayerScope.graphicsDensity.getDensity() * ((Dp) this.f$1.getValue()).value);
        reusableGraphicsLayerScope.setShape(shape);
        reusableGraphicsLayerScope.setClip(true);
        return Unit.INSTANCE;
    }
}
