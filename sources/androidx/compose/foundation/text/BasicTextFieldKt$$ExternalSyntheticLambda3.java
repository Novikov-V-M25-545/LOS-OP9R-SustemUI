package androidx.compose.foundation.text;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.VisualTransformation$Companion$$ExternalSyntheticLambda0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BasicTextFieldKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ String f$0;
    public /* synthetic */ Function1 f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ VisualTransformation$Companion$$ExternalSyntheticLambda0 f$11;
    public /* synthetic */ Function1 f$12;
    public /* synthetic */ MutableInteractionSource f$13;
    public /* synthetic */ SolidColor f$14;
    public /* synthetic */ Function3 f$15;
    public /* synthetic */ int f$16;
    public /* synthetic */ int f$18;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ TextStyle f$5;
    public /* synthetic */ KeyboardOptions f$6;
    public /* synthetic */ KeyboardActions f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        String str = this.f$0;
        Function1 function1 = this.f$1;
        Modifier modifier = this.f$2;
        boolean z = this.f$3;
        TextStyle textStyle = this.f$5;
        KeyboardOptions keyboardOptions = this.f$6;
        KeyboardActions keyboardActions = this.f$7;
        boolean z2 = this.f$8;
        int i = this.f$9;
        int i2 = this.f$10;
        VisualTransformation$Companion$$ExternalSyntheticLambda0 visualTransformation$Companion$$ExternalSyntheticLambda0 = this.f$11;
        Function1 function12 = this.f$12;
        MutableInteractionSource mutableInteractionSource = this.f$13;
        SolidColor solidColor = this.f$14;
        Function3 function3 = this.f$15;
        int i3 = this.f$16;
        int i4 = this.f$18;
        ((Integer) obj2).getClass();
        BasicTextFieldKt.BasicTextField(str, function1, modifier, z, textStyle, keyboardOptions, keyboardActions, z2, i, i2, visualTransformation$Companion$$ExternalSyntheticLambda0, function12, mutableInteractionSource, solidColor, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
        return Unit.INSTANCE;
    }
}
