package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class IconButtonKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Shape f$3;
    public /* synthetic */ IconButtonColors f$4;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Function0 function0 = this.f$0;
                Modifier modifier = this.f$1;
                boolean z = this.f$2;
                Shape shape = this.f$3;
                IconButtonColors iconButtonColors = this.f$4;
                Function2 function2 = this.f$6;
                ((Integer) obj2).getClass();
                IconButtonKt.FilledIconButton(RecomposeScopeImplKt.updateChangedFlags(1572865), this.f$8, iconButtonColors, (Composer) obj, modifier, shape, function0, function2, z);
                break;
            case 1:
                Function0 function02 = this.f$0;
                Modifier modifier2 = this.f$1;
                boolean z2 = this.f$2;
                Shape shape2 = this.f$3;
                IconButtonColors iconButtonColors2 = this.f$4;
                Function2 function22 = this.f$6;
                int i = this.f$8;
                ((Integer) obj2).getClass();
                IconButtonKt.SurfaceIconButton(RecomposeScopeImplKt.updateChangedFlags(i | 1), iconButtonColors2, (Composer) obj, modifier2, shape2, function02, function22, z2);
                break;
            default:
                Modifier modifier3 = this.f$1;
                Function0 function03 = this.f$0;
                boolean z3 = this.f$2;
                Shape shape3 = this.f$3;
                IconButtonColors iconButtonColors3 = this.f$4;
                Function2 function23 = this.f$6;
                int i2 = this.f$8;
                ((Integer) obj2).getClass();
                IconButtonKt.IconButtonImpl(RecomposeScopeImplKt.updateChangedFlags(i2 | 1), iconButtonColors3, (Composer) obj, modifier3, shape3, function03, function23, z3);
                break;
        }
        return Unit.INSTANCE;
    }
}
