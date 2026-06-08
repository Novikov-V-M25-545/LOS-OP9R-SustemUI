package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.material3.internal.TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class OutlinedTextFieldKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 f$10;
    public /* synthetic */ Function1 f$11;
    public /* synthetic */ Function2 f$12;
    public /* synthetic */ Function2 f$13;
    public /* synthetic */ PaddingValues f$14;
    public /* synthetic */ int f$15;
    public /* synthetic */ int f$16;
    public /* synthetic */ Function3 f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ Function2 f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function2 f$7;
    public /* synthetic */ boolean f$8;
    public /* synthetic */ TextFieldLabelPosition$Attached f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        Function2 function2 = this.f$1;
        Function3 function3 = this.f$2;
        Function2 function22 = this.f$3;
        Function2 function23 = this.f$4;
        Function2 function24 = this.f$5;
        Function2 function25 = this.f$6;
        Function2 function26 = this.f$7;
        boolean z = this.f$8;
        TextFieldLabelPosition$Attached textFieldLabelPosition$Attached = this.f$9;
        TextFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0 = this.f$10;
        Function1 function1 = this.f$11;
        Function2 function27 = this.f$12;
        Function2 function28 = this.f$13;
        PaddingValues paddingValues = this.f$14;
        int i = this.f$15;
        int i2 = this.f$16;
        ((Integer) obj2).getClass();
        OutlinedTextFieldKt.OutlinedTextFieldLayout(modifier, function2, function3, function22, function23, function24, function25, function26, z, textFieldLabelPosition$Attached, textFieldImplKt$sam$androidx_compose_material3_internal_FloatProducer$0, function1, function27, function28, paddingValues, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }
}
