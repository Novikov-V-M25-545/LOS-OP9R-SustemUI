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
public final /* synthetic */ class IconButtonKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ IconButtonColors f$3;
    public /* synthetic */ Shape f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ int f$7;
    public /* synthetic */ int f$8;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        Modifier modifier = this.f$1;
        boolean z = this.f$2;
        IconButtonColors iconButtonColors = this.f$3;
        Shape shape = this.f$5;
        Function2 function2 = this.f$6;
        int i = this.f$7;
        ((Integer) obj2).getClass();
        IconButtonKt.IconButton(RecomposeScopeImplKt.updateChangedFlags(i | 1), this.f$8, iconButtonColors, (Composer) obj, modifier, shape, function0, function2, z);
        return Unit.INSTANCE;
    }
}
