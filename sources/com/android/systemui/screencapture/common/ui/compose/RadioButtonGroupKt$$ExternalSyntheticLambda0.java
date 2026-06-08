package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RadioButtonGroupKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ RadioButtonGroupItem f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        RadioButtonGroupItem radioButtonGroupItem = this.f$0;
        switch (i) {
            case 0:
                SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
                String str = radioButtonGroupItem.contentDescription;
                if (str == null && (str = radioButtonGroupItem.label) == null) {
                    str = "";
                }
                SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, str);
                break;
            default:
                ((Boolean) obj).booleanValue();
                radioButtonGroupItem.onClick.invoke();
                break;
        }
        return Unit.INSTANCE;
    }
}
