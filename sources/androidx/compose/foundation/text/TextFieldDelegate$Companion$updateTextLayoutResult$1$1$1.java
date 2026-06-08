package androidx.compose.foundation.text;

import androidx.compose.ui.graphics.Matrix;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TextFieldDelegate$Companion$updateTextLayoutResult$1$1$1 implements Function1 {
    public /* synthetic */ LayoutCoordinates $innerTextFieldCoordinates;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float[] fArr = ((Matrix) obj).values;
        LayoutCoordinates layoutCoordinates = this.$innerTextFieldCoordinates;
        if (layoutCoordinates.isAttached()) {
            LayoutCoordinatesKt.findRootCoordinates(layoutCoordinates).mo558transformFromEL8BTi8(layoutCoordinates, fArr);
        }
        return Unit.INSTANCE;
    }
}
