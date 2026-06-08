package com.android.systemui.qs.footer.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class FooterActionsKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Object obj2 = this.f$0;
        switch (i) {
            case 0:
                SemanticsPropertiesKt.setContentDescription((SemanticsConfiguration) obj, (String) obj2);
                break;
            case 1:
                SemanticsPropertiesKt.setContentDescription((SemanticsConfiguration) obj, (String) obj2);
                break;
            default:
                ((ReusableGraphicsLayerScope) obj).setAlpha(((Number) ((MutableState) obj2).getValue()).floatValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
