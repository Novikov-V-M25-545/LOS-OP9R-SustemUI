package com.android.systemui.qs.panels.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.qs.panels.ui.viewmodel.TileGridViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileGridKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ContentScope f$0;
    public /* synthetic */ TileGridViewModel f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ Function0 f$3;
    public /* synthetic */ int f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ContentScope contentScope = this.f$0;
        TileGridViewModel tileGridViewModel = this.f$1;
        Modifier modifier = this.f$2;
        Function0 function0 = this.f$3;
        int i = this.f$5;
        int i2 = this.f$6;
        ((Integer) obj2).getClass();
        TileGridKt.TileGrid(contentScope, tileGridViewModel, modifier, function0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
