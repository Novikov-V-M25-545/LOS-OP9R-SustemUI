package androidx.compose.material3.internal;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.OutlineKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldImplKt$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ TextFieldImplKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        switch (i) {
            case 0:
                Shape shape = (Shape) this.f$0;
                ColorProducer colorProducer = (ColorProducer) this.f$1;
                CacheDrawScope cacheDrawScope = (CacheDrawScope) obj;
                Outline outlineMo45createOutlinePq9zytI = shape.mo45createOutlinePq9zytI(cacheDrawScope.cacheParams.mo347getSizeNHjbRc(), cacheDrawScope.cacheParams.getLayoutDirection(), cacheDrawScope);
                TextFieldImplKt$$ExternalSyntheticLambda2 textFieldImplKt$$ExternalSyntheticLambda2 = new TextFieldImplKt$$ExternalSyntheticLambda2(2);
                textFieldImplKt$$ExternalSyntheticLambda2.f$0 = outlineMo45createOutlinePq9zytI;
                textFieldImplKt$$ExternalSyntheticLambda2.f$1 = colorProducer;
                VarHandle.storeStoreFence();
                break;
            case 1:
                State state = (State) this.f$0;
                MutableState mutableState = (MutableState) this.f$1;
                Size size = (Size) obj;
                float fFloatValue = ((Number) state.getValue()).floatValue();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (size.packedValue >> 32)) * fFloatValue;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (size.packedValue & 4294967295L)) * fFloatValue;
                if (Float.intBitsToFloat((int) (((Size) mutableState.getValue()).packedValue >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((Size) mutableState.getValue()).packedValue & 4294967295L)) != fIntBitsToFloat2) {
                    mutableState.setValue(Size.m398boximpl((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)));
                }
                break;
            default:
                OutlineKt.m457drawOutlinewDX37Ww$default((DrawScope) obj, (Outline) this.f$0, ((ColorProducer) this.f$1).mo260invoke0d7_KjU(), 0.0f, 60);
                break;
        }
        return unit;
    }
}
