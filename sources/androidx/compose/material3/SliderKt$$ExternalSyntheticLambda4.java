package androidx.compose.material3;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.ClosedFloatRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SliderKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ float f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ ClosedFloatRange f$4;
    public /* synthetic */ Function0 f$6;
    public /* synthetic */ SliderColors f$7;
    public /* synthetic */ MutableInteractionSource f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        SliderKt.Slider(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$6, this.f$7, this.f$8, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(385));
        return Unit.INSTANCE;
    }
}
