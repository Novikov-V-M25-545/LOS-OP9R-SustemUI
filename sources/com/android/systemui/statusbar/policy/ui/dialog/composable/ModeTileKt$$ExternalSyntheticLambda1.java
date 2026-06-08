package com.android.systemui.statusbar.policy.ui.dialog.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModeTileViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ModeTileKt$$ExternalSyntheticLambda1 implements Function2 {
    public /* synthetic */ ModeTileViewModel f$0;
    public /* synthetic */ Modifier f$1;
    public /* synthetic */ ModeTileType f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ int f$4;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ModeTileViewModel modeTileViewModel = this.f$0;
        Modifier modifier = this.f$1;
        ModeTileType modeTileType = this.f$2;
        int i = this.f$3;
        int i2 = this.f$4;
        ((Integer) obj2).getClass();
        ModeTileKt.ModeTile(modeTileViewModel, modifier, modeTileType, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
