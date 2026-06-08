package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Arrangement$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int iAlign;
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                Arrangement arrangement = Arrangement.INSTANCE;
                iAlign = ((BiasAlignment.Vertical) ((Alignment.Vertical) obj3)).align(0, iIntValue);
                break;
            default:
                Arrangement arrangement2 = Arrangement.INSTANCE;
                iAlign = ((Alignment.Horizontal) obj3).align(0, ((Integer) obj).intValue(), (LayoutDirection) obj2);
                break;
        }
        return Integer.valueOf(iAlign);
    }
}
