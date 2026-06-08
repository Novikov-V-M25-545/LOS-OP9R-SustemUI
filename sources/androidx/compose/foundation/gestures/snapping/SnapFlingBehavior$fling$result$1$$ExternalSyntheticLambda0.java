package androidx.compose.foundation.gestures.snapping;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$FloatRef;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SnapFlingBehavior$fling$result$1$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Ref$FloatRef f$0;
    public /* synthetic */ Function1 f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                Ref$FloatRef ref$FloatRef = this.f$0;
                Function1 function1 = this.f$1;
                float fFloatValue = ref$FloatRef.element - ((Float) obj).floatValue();
                ref$FloatRef.element = fFloatValue;
                function1.invoke(Float.valueOf(fFloatValue));
                break;
            default:
                Ref$FloatRef ref$FloatRef2 = this.f$0;
                Function1 function12 = this.f$1;
                float fFloatValue2 = ref$FloatRef2.element - ((Float) obj).floatValue();
                ref$FloatRef2.element = fFloatValue2;
                function12.invoke(Float.valueOf(fFloatValue2));
                break;
        }
        return Unit.INSTANCE;
    }
}
