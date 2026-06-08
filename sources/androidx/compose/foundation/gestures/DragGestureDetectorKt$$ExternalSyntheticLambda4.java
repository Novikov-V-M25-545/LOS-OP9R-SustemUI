package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerEventKt;
import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DragGestureDetectorKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Function function = this.f$0;
        switch (i) {
            case 0:
                ((Function0) function).invoke();
                break;
            case 1:
                PointerInputChange pointerInputChange = (PointerInputChange) obj;
                ((Function2) function).invoke(pointerInputChange, Offset.m379boximpl(PointerEventKt.positionChangeInternal(pointerInputChange, false)));
                pointerInputChange.consume();
                break;
            default:
                PointerInputChange pointerInputChange2 = (PointerInputChange) obj;
                ((Function2) function).invoke(pointerInputChange2, Float.valueOf(Float.intBitsToFloat((int) (PointerEventKt.positionChangeInternal(pointerInputChange2, false) >> 32))));
                pointerInputChange2.consume();
                break;
        }
        return Unit.INSTANCE;
    }
}
