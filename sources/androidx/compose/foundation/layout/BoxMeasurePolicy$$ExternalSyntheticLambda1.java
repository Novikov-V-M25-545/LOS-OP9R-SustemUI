package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BoxMeasurePolicy$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ Placeable[] f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ MeasureScope f$2;
    public /* synthetic */ Ref$IntRef f$3;
    public /* synthetic */ Ref$IntRef f$4;
    public /* synthetic */ BoxMeasurePolicy f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable[] placeableArr = this.f$0;
        List list = this.f$1;
        MeasureScope measureScope = this.f$2;
        Ref$IntRef ref$IntRef = this.f$3;
        Ref$IntRef ref$IntRef2 = this.f$4;
        BoxMeasurePolicy boxMeasurePolicy = this.f$5;
        Placeable.PlacementScope placementScope = (Placeable.PlacementScope) obj;
        int length = placeableArr.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            int i3 = i;
            BoxKt.access$placeInBox(placementScope, placeableArr[i2], (Measurable) list.get(i3), measureScope.getLayoutDirection(), ref$IntRef.element, ref$IntRef2.element, boxMeasurePolicy.alignment);
            i2++;
            i = i3 + 1;
        }
        return Unit.INSTANCE;
    }
}
