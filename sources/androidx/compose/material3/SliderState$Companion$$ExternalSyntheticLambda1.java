package androidx.compose.material3;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.ClosedFloatingPointRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SliderState$Companion$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ ClosedFloatingPointRange f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List list = (List) obj;
        return new SliderState(((Float) list.get(0)).floatValue(), ((Integer) list.get(1)).intValue(), null, this.f$1);
    }
}
