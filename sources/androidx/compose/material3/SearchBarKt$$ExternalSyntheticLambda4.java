package androidx.compose.material3;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SearchBarKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ Animatable f$0;
    public /* synthetic */ MutableFloatState f$1;
    public /* synthetic */ WindowInsets f$10;
    public /* synthetic */ Function3 f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ MutableState f$2;
    public /* synthetic */ MutableState f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ Shape f$6;
    public /* synthetic */ SearchBarColors f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ float f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Animatable animatable = this.f$0;
        MutableFloatState mutableFloatState = this.f$1;
        MutableState mutableState = this.f$2;
        MutableState mutableState2 = this.f$3;
        Modifier modifier = this.f$4;
        Function2 function2 = this.f$5;
        Shape shape = this.f$6;
        SearchBarColors searchBarColors = this.f$7;
        float f = this.f$8;
        float f2 = this.f$9;
        WindowInsets windowInsets = this.f$10;
        Function3 function3 = this.f$11;
        int i = this.f$12;
        int i2 = this.f$13;
        ((Integer) obj2).getClass();
        SearchBarKt.m288SearchBarImplj1jLAyQ(animatable, mutableFloatState, mutableState, mutableState2, modifier, function2, shape, searchBarColors, f, f2, windowInsets, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }
}
