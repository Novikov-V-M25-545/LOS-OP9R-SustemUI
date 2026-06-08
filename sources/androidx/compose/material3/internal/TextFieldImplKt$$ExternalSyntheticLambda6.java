package androidx.compose.material3.internal;

import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextFieldLabelPosition$Attached;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TextFieldImplKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ TextFieldType f$0;
    public /* synthetic */ CharSequence f$1;
    public /* synthetic */ boolean f$11;
    public /* synthetic */ boolean f$12;
    public /* synthetic */ boolean f$13;
    public /* synthetic */ InteractionSource f$14;
    public /* synthetic */ PaddingValues f$15;
    public /* synthetic */ TextFieldColors f$16;
    public /* synthetic */ Function2 f$17;
    public /* synthetic */ int f$18;
    public /* synthetic */ int f$19;
    public /* synthetic */ Function2 f$2;
    public /* synthetic */ TextFieldLabelPosition$Attached f$3;
    public /* synthetic */ Function3 f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ Function2 f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        TextFieldType textFieldType = this.f$0;
        CharSequence charSequence = this.f$1;
        Function2 function2 = this.f$2;
        TextFieldLabelPosition$Attached textFieldLabelPosition$Attached = this.f$3;
        Function3 function3 = this.f$4;
        Function2 function22 = this.f$5;
        Function2 function23 = this.f$6;
        Function2 function24 = this.f$7;
        Function2 function25 = this.f$8;
        boolean z = this.f$11;
        boolean z2 = this.f$12;
        boolean z3 = this.f$13;
        InteractionSource interactionSource = this.f$14;
        PaddingValues paddingValues = this.f$15;
        TextFieldColors textFieldColors = this.f$16;
        Function2 function26 = this.f$17;
        int i = this.f$18;
        int i2 = this.f$19;
        ((Integer) obj2).getClass();
        TextFieldImplKt.CommonDecorationBox(textFieldType, charSequence, function2, textFieldLabelPosition$Attached, function3, function22, function23, function24, function25, z, z2, z3, interactionSource, paddingValues, textFieldColors, function26, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }
}
