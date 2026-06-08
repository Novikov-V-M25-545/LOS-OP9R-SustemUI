package com.android.systemui.volume.panel.component.selector.ui.composable;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumePanelRadioButtonsKt$$ExternalSyntheticLambda9 implements Function2 {
    public /* synthetic */ List f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ RowScope f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        List list = this.f$0;
        int i = this.f$1;
        RowScope rowScope = this.f$2;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.volume.panel.component.selector.ui.composable.VolumePanelRadioButtonBar.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VolumePanelRadioButtons.kt:171)");
            }
            ((ComposableLambdaImpl) ((Item) ((ArrayList) list).get(i)).label).invoke((Object) rowScope, (Object) composer, (Object) 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
