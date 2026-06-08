package androidx.compose.material3;

import androidx.compose.ui.layout.Measurable;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OutlinedTextFieldMeasurePolicy$$ExternalSyntheticLambda2 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iMinIntrinsicHeight;
        Measurable measurable = (Measurable) obj;
        Integer num = (Integer) obj2;
        switch (this.$r8$classId) {
            case 0:
                iMinIntrinsicHeight = measurable.minIntrinsicHeight(num.intValue());
                break;
            case 1:
                iMinIntrinsicHeight = measurable.maxIntrinsicWidth(num.intValue());
                break;
            case 2:
                iMinIntrinsicHeight = measurable.maxIntrinsicHeight(num.intValue());
                break;
            default:
                iMinIntrinsicHeight = measurable.minIntrinsicWidth(num.intValue());
                break;
        }
        return Integer.valueOf(iMinIntrinsicHeight);
    }
}
