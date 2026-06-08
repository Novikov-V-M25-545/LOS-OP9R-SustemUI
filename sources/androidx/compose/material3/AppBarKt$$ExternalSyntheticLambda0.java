package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.TextStyle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AppBarKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Function2 f$1;
    public /* synthetic */ TopAppBarColors f$10;
    public /* synthetic */ int f$12;
    public /* synthetic */ int f$13;
    public /* synthetic */ TextStyle f$2;
    public /* synthetic */ TextStyle f$4;
    public /* synthetic */ Alignment.Horizontal f$5;
    public /* synthetic */ Function2 f$6;
    public /* synthetic */ Function3 f$7;
    public /* synthetic */ float f$8;
    public /* synthetic */ WindowInsets f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Modifier modifier = this.f$0;
        Function2 function2 = this.f$1;
        TextStyle textStyle = this.f$2;
        TextStyle textStyle2 = this.f$4;
        Alignment.Horizontal horizontal = this.f$5;
        Function2 function22 = this.f$6;
        Function3 function3 = this.f$7;
        float f = this.f$8;
        WindowInsets windowInsets = this.f$9;
        TopAppBarColors topAppBarColors = this.f$10;
        int i = this.f$12;
        int i2 = this.f$13;
        ((Integer) obj2).getClass();
        AppBarKt.m244SingleRowTopAppBarwn8IZOc(modifier, function2, textStyle, textStyle2, horizontal, function22, function3, f, windowInsets, topAppBarColors, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2));
        return Unit.INSTANCE;
    }
}
