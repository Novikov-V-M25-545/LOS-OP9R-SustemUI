package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.BiasAlignment;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class WrapContentElement$Companion$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                return IntOffset.m748boximpl((((long) ((Alignment.Horizontal) obj3).align(0, (int) (((IntSize) obj).packedValue >> 32), (LayoutDirection) obj2)) << 32) | (((long) 0) & 4294967295L));
            case 1:
                return IntOffset.m748boximpl((((long) 0) << 32) | (4294967295L & ((long) ((BiasAlignment.Vertical) ((Alignment.Vertical) obj3)).align(0, (int) (((IntSize) obj).packedValue & 4294967295L)))));
            default:
                return IntOffset.m748boximpl(((Alignment) obj3).mo342alignKFBX0sM(0L, ((IntSize) obj).packedValue, (LayoutDirection) obj2));
        }
    }
}
