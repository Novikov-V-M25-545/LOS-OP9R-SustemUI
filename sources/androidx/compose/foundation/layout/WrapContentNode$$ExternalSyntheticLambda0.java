package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WrapContentNode$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ WrapContentNode f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ Placeable f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ MeasureScope f$4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WrapContentNode wrapContentNode = this.f$0;
        int i = this.f$1;
        Placeable placeable = this.f$2;
        int i2 = this.f$3;
        MeasureScope measureScope = this.f$4;
        Placeable.PlacementScope.m567place70tqf50$default((Placeable.PlacementScope) obj, placeable, ((IntOffset) wrapContentNode.alignmentCallback.invoke(IntSize.m760boximpl((((long) (i - placeable.width)) << 32) | (((long) (i2 - placeable.height)) & 4294967295L)), measureScope.getLayoutDirection())).packedValue);
        return Unit.INSTANCE;
    }
}
