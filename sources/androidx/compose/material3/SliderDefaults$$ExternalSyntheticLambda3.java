package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SliderDefaults$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ SliderDefaults f$0;
    public /* synthetic */ SliderState f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ SliderColors f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ Function3 f$6;
    public /* synthetic */ float f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        SliderDefaults sliderDefaults = this.f$0;
        SliderState sliderState = this.f$1;
        Modifier modifier = this.f$2;
        boolean z = this.f$3;
        SliderColors sliderColors = this.f$4;
        Function2 function2 = this.f$5;
        Function3 function3 = this.f$6;
        float f = this.f$7;
        float f2 = this.f$8;
        int i = this.f$9;
        int i2 = this.f$10;
        ((Integer) obj2).getClass();
        sliderDefaults.m297Track4EFweAY(sliderState, modifier, z, sliderColors, function2, function3, f, f2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
