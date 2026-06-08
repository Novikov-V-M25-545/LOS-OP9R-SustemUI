package com.android.systemui.volume.panel.component.selector.ui.composable;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumePanelRadioButtonsKt$$ExternalSyntheticLambda2 implements Function1 {
    public /* synthetic */ Item f$0;
    public /* synthetic */ boolean f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Item item = this.f$0;
        boolean z = this.f$1;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        String str = item.contentDescription;
        if (str != null) {
            SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, str);
        }
        SemanticsPropertiesKt.m647setRolekuIjeqM(semanticsConfiguration, 2);
        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.Selected;
        KProperty kProperty = SemanticsPropertiesKt.$$delegatedProperties[21];
        semanticsConfiguration.set(semanticsPropertyKey, Boolean.valueOf(z));
        return Unit.INSTANCE;
    }
}
