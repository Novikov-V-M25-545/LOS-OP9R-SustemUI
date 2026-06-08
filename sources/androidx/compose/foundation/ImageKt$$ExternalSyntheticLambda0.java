package androidx.compose.foundation;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ImageKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ String f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, this.f$0);
        SemanticsPropertiesKt.m647setRolekuIjeqM(semanticsConfiguration, 5);
        return Unit.INSTANCE;
    }
}
