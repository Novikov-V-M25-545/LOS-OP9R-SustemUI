package com.android.systemui.volume.panel.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.volume.panel.ui.layout.ComponentsLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class HorizontalVolumePanelContentKt$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ VolumePanelComposeScope f$0;
    public /* synthetic */ ComponentsLayout f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        VolumePanelComposeScope volumePanelComposeScope = this.f$0;
        ComponentsLayout componentsLayout = this.f$1;
        Modifier modifier = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).getClass();
        HorizontalVolumePanelContentKt.HorizontalVolumePanelContent(volumePanelComposeScope, componentsLayout, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
