package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DragGestureDetectorKt$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                float f = DragGestureDetectorKt.mouseToTouchSlopRatio;
                return Boolean.TRUE;
            default:
                float f2 = DragGestureDetectorKt.mouseToTouchSlopRatio;
                return Unit.INSTANCE;
        }
    }
}
