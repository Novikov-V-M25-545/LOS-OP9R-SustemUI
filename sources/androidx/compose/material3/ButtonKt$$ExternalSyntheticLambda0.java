package androidx.compose.material3;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ButtonKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ int f$11;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Shape f$3;
    public /* synthetic */ ButtonColors f$4;
    public /* synthetic */ BorderStroke f$6;
    public /* synthetic */ PaddingValues f$7;
    public /* synthetic */ Function3 f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = this.f$0;
                Modifier modifier = this.f$1;
                boolean z = this.f$2;
                Shape shape = this.f$3;
                ButtonColors buttonColors = this.f$4;
                BorderStroke borderStroke = this.f$6;
                PaddingValues paddingValues = this.f$7;
                Function3 function3 = this.f$9;
                int i = this.f$10;
                int i2 = this.f$11;
                ((Integer) obj2).getClass();
                ButtonKt.TextButton(function0, modifier, z, shape, buttonColors, borderStroke, paddingValues, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
                break;
            default:
                Function0 function02 = this.f$0;
                Modifier modifier2 = this.f$1;
                boolean z2 = this.f$2;
                Shape shape2 = this.f$3;
                ButtonColors buttonColors2 = this.f$4;
                BorderStroke borderStroke2 = this.f$6;
                PaddingValues paddingValues2 = this.f$7;
                Function3 function32 = this.f$9;
                int i3 = this.f$10;
                int i4 = this.f$11;
                ((Integer) obj2).getClass();
                ButtonKt.OutlinedButton(function02, modifier2, z2, shape2, buttonColors2, borderStroke2, paddingValues2, function32, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1), i4);
                break;
        }
        return Unit.INSTANCE;
    }
}
