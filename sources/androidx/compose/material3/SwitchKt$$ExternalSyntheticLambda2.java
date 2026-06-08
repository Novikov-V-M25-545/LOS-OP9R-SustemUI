package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SwitchKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ SwitchColors f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ InteractionSource f$5;
    public /* synthetic */ Shape f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        SwitchColors switchColors = this.f$3;
        Function2 function2 = this.f$4;
        InteractionSource interactionSource = this.f$5;
        Shape shape = this.f$6;
        int i = this.f$7;
        ((Integer) obj2).intValue();
        SwitchKt.SwitchImpl(modifier, z, z2, switchColors, function2, interactionSource, shape, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
