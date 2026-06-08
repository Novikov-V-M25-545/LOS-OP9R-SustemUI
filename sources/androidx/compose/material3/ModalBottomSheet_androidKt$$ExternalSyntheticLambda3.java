package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ModalBottomSheet_androidKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ long f$1;
    public /* synthetic */ ModalBottomSheetProperties f$2;
    public /* synthetic */ Animatable f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        long j = this.f$1;
        ModalBottomSheetProperties modalBottomSheetProperties = this.f$2;
        Animatable animatable = this.f$3;
        Function2 function2 = this.f$4;
        int i = this.f$5;
        ((Integer) obj2).intValue();
        ModalBottomSheet_androidKt.m276ModalBottomSheetDialogsW7UJKQ(function0, j, modalBottomSheetProperties, animatable, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
