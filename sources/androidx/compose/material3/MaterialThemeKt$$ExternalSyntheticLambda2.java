package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MaterialThemeKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ ColorScheme f$0;
    public /* synthetic */ MotionScheme f$1;
    public /* synthetic */ Shapes f$2;
    public /* synthetic */ Typography f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ColorScheme colorScheme = this.f$0;
        MotionScheme motionScheme = this.f$1;
        Shapes shapes = this.f$2;
        Typography typography = this.f$3;
        Function2 function2 = this.f$4;
        int i = this.f$5;
        int i2 = this.f$6;
        ((Integer) obj2).getClass();
        MaterialThemeKt.MaterialTheme(colorScheme, motionScheme, shapes, typography, function2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
