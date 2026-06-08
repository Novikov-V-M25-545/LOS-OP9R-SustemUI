package androidx.compose.material3;

import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidMenu_androidKt$$ExternalSyntheticLambda2 implements Function2 {
    public /* synthetic */ Function2 f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ int f$10;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function2 f$3;
    public /* synthetic */ Function2 f$4;
    public /* synthetic */ boolean f$5;
    public /* synthetic */ MenuItemColors f$6;
    public /* synthetic */ PaddingValues f$7;
    public /* synthetic */ int f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function2 function2 = this.f$0;
        Function0 function0 = this.f$1;
        Modifier modifier = this.f$2;
        Function2 function22 = this.f$3;
        Function2 function23 = this.f$4;
        boolean z = this.f$5;
        MenuItemColors menuItemColors = this.f$6;
        PaddingValues paddingValues = this.f$7;
        int i = this.f$9;
        int i2 = this.f$10;
        ((Integer) obj2).getClass();
        AndroidMenu_androidKt.DropdownMenuItem(function2, function0, modifier, function22, function23, z, menuItemColors, paddingValues, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
