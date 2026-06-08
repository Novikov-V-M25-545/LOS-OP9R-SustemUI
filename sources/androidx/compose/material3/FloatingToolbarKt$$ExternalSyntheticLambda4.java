package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FloatingToolbarKt$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ Function3 f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ int f$12;
    public /* synthetic */ FloatingToolbarColors f$2;
    public /* synthetic */ PaddingValues f$3;
    public /* synthetic */ Shape f$5;
    public /* synthetic */ Function3 f$6;
    public /* synthetic */ float f$8;
    public /* synthetic */ float f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$1;
        FloatingToolbarColors floatingToolbarColors = this.f$2;
        PaddingValues paddingValues = this.f$3;
        Shape shape = this.f$5;
        Function3 function3 = this.f$6;
        float f = this.f$8;
        float f2 = this.f$9;
        Function3 function32 = this.f$10;
        int i = this.f$11;
        int i2 = this.f$12;
        ((Integer) obj2).getClass();
        FloatingToolbarKt.m262HorizontalFloatingToolbarLJWHXA8(modifier, floatingToolbarColors, paddingValues, shape, function3, f, f2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }
}
