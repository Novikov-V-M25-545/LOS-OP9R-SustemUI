package com.android.systemui.communal.ui.compose;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsProperties_androidKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda8 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        String str = this.f$0;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        switch (i) {
            case 0:
                SemanticsProperties_androidKt.setTestTagsAsResourceId(semanticsConfiguration);
                SemanticsPropertiesKt.setPaneTitle(semanticsConfiguration, str);
                return Unit.INSTANCE;
            default:
                SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, str);
                SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.Heading;
                Unit unit = Unit.INSTANCE;
                semanticsConfiguration.set(semanticsPropertyKey, unit);
                return unit;
        }
    }
}
