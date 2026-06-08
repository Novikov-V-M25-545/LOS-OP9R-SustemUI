package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ToggleButtonKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function3 f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ ToggleButtonShapes f$4;
    public /* synthetic */ ToggleButtonColors f$5;
    public /* synthetic */ ButtonElevation f$6;
    public /* synthetic */ PaddingValues f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        Function1 function1 = this.f$1;
        Modifier modifier = this.f$2;
        boolean z2 = this.f$3;
        ToggleButtonShapes toggleButtonShapes = this.f$4;
        ToggleButtonColors toggleButtonColors = this.f$5;
        ButtonElevation buttonElevation = this.f$6;
        PaddingValues paddingValues = this.f$8;
        Function3 function3 = this.f$10;
        int i = this.f$11;
        ((Integer) obj2).getClass();
        ToggleButtonKt.ToggleButton(z, function1, modifier, z2, toggleButtonShapes, toggleButtonColors, buttonElevation, paddingValues, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
