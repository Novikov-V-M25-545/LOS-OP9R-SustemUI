package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class FlowLayoutKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Arrangement.Horizontal f$1;
    public /* synthetic */ Arrangement.Vertical f$2;
    public /* synthetic */ Alignment.Vertical f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;
    public /* synthetic */ Function3 f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        Arrangement.Horizontal horizontal = this.f$1;
        Arrangement.Vertical vertical = this.f$2;
        Alignment.Vertical vertical2 = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        Function3 function3 = this.f$6;
        int i3 = this.f$7;
        ((Integer) obj2).getClass();
        FlowLayoutKt.FlowRow(modifier, horizontal, vertical, vertical2, i, i2, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i3 | 1));
        return Unit.INSTANCE;
    }
}
