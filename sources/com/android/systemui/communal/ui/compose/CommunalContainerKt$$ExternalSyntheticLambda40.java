package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.communal.ui.compose.section.AmbientStatusBarSection;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import com.android.systemui.communal.util.CommunalColorsImpl;
import com.android.systemui.scene.shared.model.SceneDataSourceDelegator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalContainerKt$$ExternalSyntheticLambda40 implements Function2 {
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ CommunalViewModel f$1;
    public /* synthetic */ SceneDataSourceDelegator f$2;
    public /* synthetic */ CommunalColorsImpl f$3;
    public /* synthetic */ CommunalContent f$4;
    public /* synthetic */ AmbientStatusBarSection f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        CommunalContainerKt.CommunalContainer(this.f$0, this.f$1, this.f$2, this.f$3, this.f$4, this.f$5, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
