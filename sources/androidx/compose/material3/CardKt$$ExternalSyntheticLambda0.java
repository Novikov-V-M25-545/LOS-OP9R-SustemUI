package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CardKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Shape f$1;
    public /* synthetic */ CardColors f$2;
    public /* synthetic */ CardElevation f$3;
    public /* synthetic */ Function3 f$5;
    public /* synthetic */ int f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        Shape shape = this.f$1;
        CardColors cardColors = this.f$2;
        CardElevation cardElevation = this.f$3;
        Function3 function3 = this.f$5;
        int i = this.f$6;
        int i2 = this.f$7;
        ((Integer) obj2).getClass();
        CardKt.Card(modifier, shape, cardColors, cardElevation, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
