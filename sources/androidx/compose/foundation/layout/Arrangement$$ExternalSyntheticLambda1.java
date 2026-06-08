package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Arrangement$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iAlign;
        Integer num = (Integer) obj;
        switch (this.$r8$classId) {
            case 0:
                Arrangement arrangement = Arrangement.INSTANCE;
                iAlign = Alignment.Companion.getStart().align(0, num.intValue(), (LayoutDirection) obj2);
                break;
            default:
                int iIntValue = num.intValue();
                Arrangement arrangement2 = Arrangement.INSTANCE;
                iAlign = Math.round((1 + 0.0f) * ((iIntValue - 0) / 2.0f));
                break;
        }
        return Integer.valueOf(iAlign);
    }
}
