package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import com.android.systemui.haptics.msdl.qs.TileHapticsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda8 implements Function2 {
    public /* synthetic */ Function0 f$0;
    public /* synthetic */ Shape f$1;
    public /* synthetic */ Function0 f$2;
    public /* synthetic */ TileHapticsViewModel f$3;
    public /* synthetic */ Modifier f$4;
    public /* synthetic */ Function3 f$5;
    public /* synthetic */ int f$6;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Function0 function0 = this.f$0;
        Shape shape = this.f$1;
        Function0 function02 = this.f$2;
        TileHapticsViewModel tileHapticsViewModel = this.f$3;
        Modifier modifier = this.f$4;
        Function3 function3 = this.f$5;
        int i = this.f$6;
        ((Integer) obj2).getClass();
        TileKt.TileExpandable(function0, shape, function02, tileHapticsViewModel, modifier, function3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
