package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.geometry.RoundRectKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda2 implements Function3 {
    public /* synthetic */ Density f$0;
    public /* synthetic */ Animatable f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        float fMo58toPx0680j_4 = this.f$0.mo58toPx0680j_4(Dp.m739constructorimpl((1 - ((Number) this.f$1.internalState.value$delegate.getValue()).floatValue()) * SearchBarKt.SearchBarCornerRadius));
        AndroidPath.addRoundRect$default((AndroidPath) obj, RoundRectKt.m397RoundRectsniSvfs(RectKt.m395Recttz77jQw(0L, ((Size) obj2).packedValue), (((long) Float.floatToRawIntBits(fMo58toPx0680j_4)) << 32) | (((long) Float.floatToRawIntBits(fMo58toPx0680j_4)) & 4294967295L)));
        return Unit.INSTANCE;
    }
}
