package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.animation.Expandable;
import com.android.systemui.haptics.msdl.qs.TileHapticsViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda7 implements Function3 {
    public /* synthetic */ Function3 f$0;
    public /* synthetic */ TileHapticsViewModel f$1;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Function3 function3 = this.f$0;
        TileHapticsViewModel tileHapticsViewModel = this.f$1;
        Expandable expandableCreateStateAwareExpandable = (Expandable) obj;
        Composer composer = (Composer) obj2;
        ((Integer) obj3).getClass();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("com.android.systemui.qs.panels.ui.compose.infinitegrid.TileExpandable.<anonymous> (Tile.kt:362)");
        }
        if (tileHapticsViewModel != null) {
            expandableCreateStateAwareExpandable = tileHapticsViewModel.createStateAwareExpandable(expandableCreateStateAwareExpandable);
        }
        function3.invoke(expandableCreateStateAwareExpandable, composer, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
