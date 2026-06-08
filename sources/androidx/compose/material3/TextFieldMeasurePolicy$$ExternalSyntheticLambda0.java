package androidx.compose.material3;

import androidx.compose.ui.layout.Measurable;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldMeasurePolicy$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iMinIntrinsicWidth;
        Measurable measurable = (Measurable) obj;
        Integer num = (Integer) obj2;
        switch (this.$r8$classId) {
            case 0:
                iMinIntrinsicWidth = measurable.minIntrinsicWidth(num.intValue());
                break;
            case 1:
                iMinIntrinsicWidth = measurable.maxIntrinsicWidth(num.intValue());
                break;
            case 2:
                iMinIntrinsicWidth = measurable.minIntrinsicHeight(num.intValue());
                break;
            default:
                iMinIntrinsicWidth = measurable.maxIntrinsicHeight(num.intValue());
                break;
        }
        return Integer.valueOf(iMinIntrinsicWidth);
    }
}
