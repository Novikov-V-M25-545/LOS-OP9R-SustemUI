package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.communal.shared.model.CommunalBackgroundType;
import com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.communal.util.CommunalColorsImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda45 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ CommunalBackgroundType f$1;
    public /* synthetic */ CommunalColorsImpl f$2;
    public /* synthetic */ CommunalContent f$3;
    public /* synthetic */ AmbientStatusBarSection f$4;
    public /* synthetic */ CommunalViewModel f$5;
    public /* synthetic */ Modifier f$6;
    public /* synthetic */ int f$7;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        CommunalBackgroundType communalBackgroundType = this.f$1;
        CommunalColorsImpl communalColorsImpl = this.f$2;
        CommunalContent communalContent = this.f$3;
        AmbientStatusBarSection ambientStatusBarSection = this.f$4;
        CommunalViewModel communalViewModel = this.f$5;
        Modifier modifier = this.f$6;
        int i = this.f$7;
        ((Integer) obj2).getClass();
        CommunalContainerKt.CommunalScene(contentScope, communalBackgroundType, communalColorsImpl, communalContent, ambientStatusBarSection, communalViewModel, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
