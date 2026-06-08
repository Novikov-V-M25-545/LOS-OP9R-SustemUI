package androidx.compose.foundation.text;

import androidx.compose.ui.layout.Measurable;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldSizeKt$textFieldMinSize$1$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ TextFieldSize f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MeasureScope measureScope = (MeasureScope) obj;
        Constraints constraints = (Constraints) obj3;
        long j = this.f$0.minSize;
        long j2 = constraints.value;
        int iM728getMinWidthimpl = Constraints.m728getMinWidthimpl(j2);
        long j3 = constraints.value;
        Placeable placeableMo549measureBRTryo0 = ((Measurable) obj2).mo549measureBRTryo0(Constraints.m719copyZbe2FdA$default(j2, RangesKt.coerceIn((int) (j >> 32), iM728getMinWidthimpl, Constraints.m726getMaxWidthimpl(j3)), 0, RangesKt.coerceIn((int) (j & 4294967295L), Constraints.m727getMinHeightimpl(j3), Constraints.m725getMaxHeightimpl(j3)), 0, 10, null));
        int i = placeableMo549measureBRTryo0.width;
        int i2 = placeableMo549measureBRTryo0.height;
        TextFieldSizeKt$textFieldMinSize$1$$ExternalSyntheticLambda1 textFieldSizeKt$textFieldMinSize$1$$ExternalSyntheticLambda1 = new TextFieldSizeKt$textFieldMinSize$1$$ExternalSyntheticLambda1();
        textFieldSizeKt$textFieldMinSize$1$$ExternalSyntheticLambda1.f$0 = placeableMo549measureBRTryo0;
        VarHandle.storeStoreFence();
        return MeasureScope.layout$default(measureScope, i, i2, null, textFieldSizeKt$textFieldMinSize$1$$ExternalSyntheticLambda1, 4, null);
    }
}
