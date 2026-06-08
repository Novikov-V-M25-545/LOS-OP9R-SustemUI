package androidx.compose.material3;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldDefaults$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ TextFieldDefaults f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ Function2 f$11;
    public /* synthetic */ Shape f$15;
    public /* synthetic */ TextFieldColors f$16;
    public /* synthetic */ PaddingValuesImpl f$17;
    public /* synthetic */ Function2 f$18;
    public /* synthetic */ int f$19;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ InteractionSource f$6;
    public /* synthetic */ Function2 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextFieldDefaults textFieldDefaults = this.f$0;
        String str = this.f$1;
        Function2 function2 = this.f$2;
        boolean z = this.f$3;
        InteractionSource interactionSource = this.f$6;
        Function2 function22 = this.f$9;
        Function2 function23 = this.f$10;
        Function2 function24 = this.f$11;
        Shape shape = this.f$15;
        TextFieldColors textFieldColors = this.f$16;
        PaddingValuesImpl paddingValuesImpl = this.f$17;
        Function2 function25 = this.f$18;
        int i = this.f$19;
        ((Integer) obj2).getClass();
        textFieldDefaults.DecorationBox(str, function2, z, interactionSource, function22, function23, function24, shape, textFieldColors, paddingValuesImpl, function25, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
