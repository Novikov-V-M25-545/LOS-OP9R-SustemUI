package androidx.compose.material3;

import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.VisualTransformation$Companion$$ExternalSyntheticLambda0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OutlinedTextFieldKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ Function2 f$10;
    public /* synthetic */ boolean f$13;
    public /* synthetic */ VisualTransformation$Companion$$ExternalSyntheticLambda0 f$14;
    public /* synthetic */ KeyboardOptions f$15;
    public /* synthetic */ KeyboardActions f$16;
    public /* synthetic */ boolean f$17;
    public /* synthetic */ int f$18;
    public /* synthetic */ int f$19;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Shape f$21;
    public /* synthetic */ TextFieldColors f$22;
    public /* synthetic */ int f$23;
    public /* synthetic */ int f$24;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ TextStyle f$5;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ Function2 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function1 function1 = this.f$1;
        Modifier modifier = this.f$2;
        boolean z = this.f$3;
        TextStyle textStyle = this.f$5;
        Function2 function2 = this.f$7;
        Function2 function22 = this.f$9;
        Function2 function23 = this.f$10;
        boolean z2 = this.f$13;
        VisualTransformation$Companion$$ExternalSyntheticLambda0 visualTransformation$Companion$$ExternalSyntheticLambda0 = this.f$14;
        KeyboardOptions keyboardOptions = this.f$15;
        KeyboardActions keyboardActions = this.f$16;
        boolean z3 = this.f$17;
        int i = this.f$18;
        int i2 = this.f$19;
        Shape shape = this.f$21;
        TextFieldColors textFieldColors = this.f$22;
        int i3 = this.f$23;
        int i4 = this.f$24;
        ((Integer) obj2).getClass();
        OutlinedTextFieldKt.OutlinedTextField(function1, modifier, z, textStyle, function2, function22, function23, z2, visualTransformation$Companion$$ExternalSyntheticLambda0, keyboardOptions, keyboardActions, z3, i, i2, shape, textFieldColors, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), RecomposeScopeImplKt.updateChangedFlags(i4));
        return Unit.INSTANCE;
    }
}
