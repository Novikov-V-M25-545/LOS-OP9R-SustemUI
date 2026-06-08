package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BoxMeasurePolicy$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ Placeable f$0;
    public /* synthetic */ Measurable f$1;
    public /* synthetic */ MeasureScope f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ BoxMeasurePolicy f$5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Placeable placeable = this.f$0;
        Measurable measurable = this.f$1;
        MeasureScope measureScope = this.f$2;
        BoxKt.access$placeInBox((Placeable.PlacementScope) obj, placeable, measurable, measureScope.getLayoutDirection(), this.f$3, this.f$4, this.f$5.alignment);
        return Unit.INSTANCE;
    }
}
