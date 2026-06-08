package androidx.compose.material3;

import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MinimumInteractiveModifierNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ int f$0;
    public /* synthetic */ Placeable f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        ((Placeable.PlacementScope) obj).place(this.f$1, MathKt.roundToInt((i - r1.width) / 2.0f), MathKt.roundToInt((this.f$2 - r1.height) / 2.0f), 0.0f);
        return Unit.INSTANCE;
    }
}
