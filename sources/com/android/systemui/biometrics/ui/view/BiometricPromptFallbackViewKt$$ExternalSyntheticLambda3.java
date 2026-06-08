package com.android.systemui.biometrics.ui.view;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsProperties_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BiometricPromptFallbackViewKt$$ExternalSyntheticLambda3 implements Function1 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        Unit unit = Unit.INSTANCE;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        switch (i) {
            case 0:
                KProperty[] kPropertyArr = SemanticsPropertiesKt.$$delegatedProperties;
                semanticsConfiguration.set(SemanticsProperties.Heading, unit);
                SemanticsPropertiesKt.m646setLiveRegionhR3wRGc(semanticsConfiguration, 0);
                break;
            default:
                SemanticsProperties_androidKt.setTestTagsAsResourceId(semanticsConfiguration);
                break;
        }
        return unit;
    }
}
