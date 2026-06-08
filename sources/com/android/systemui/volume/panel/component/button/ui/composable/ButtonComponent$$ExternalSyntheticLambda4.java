package com.android.systemui.volume.panel.component.button.ui.composable;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.android.systemui.volume.panel.component.button.ui.viewmodel.ButtonViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ButtonComponent$$ExternalSyntheticLambda4 implements Function1 {
    public /* synthetic */ ButtonViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ButtonViewModel buttonViewModel = this.f$0;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        SemanticsPropertiesKt.m647setRolekuIjeqM(semanticsConfiguration, 0);
        SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, buttonViewModel.label);
        String str = buttonViewModel.stateDescription;
        if (str != null) {
            SemanticsPropertiesKt.setStateDescription(semanticsConfiguration, str);
        }
        return Unit.INSTANCE;
    }
}
