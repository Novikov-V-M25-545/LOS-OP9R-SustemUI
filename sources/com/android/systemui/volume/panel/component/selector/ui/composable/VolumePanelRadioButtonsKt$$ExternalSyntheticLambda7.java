package com.android.systemui.volume.panel.component.selector.ui.composable;

import androidx.compose.foundation.layout.RowScope;
import androidx.compose.material3.ContentColorKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.graphics.Color;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumePanelRadioButtonsKt$$ExternalSyntheticLambda7 implements Function3 {
    public /* synthetic */ List f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ VolumePanelRadioButtonBarColors f$2;
    public /* synthetic */ VolumePanelRadioButtonBarScopeImpl f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        List list = this.f$0;
        int i = this.f$1;
        VolumePanelRadioButtonBarColors volumePanelRadioButtonBarColors = this.f$2;
        VolumePanelRadioButtonBarScopeImpl volumePanelRadioButtonBarScopeImpl = this.f$3;
        RowScope rowScope = (RowScope) obj;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= composer.changed(rowScope) ? 4 : 2;
        }
        if (composer.shouldExecute((iIntValue & 19) != 18, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.volume.panel.component.selector.ui.composable.VolumePanelRadioButtonBar.<anonymous>.<anonymous>.<anonymous> (VolumePanelRadioButtons.kt:167)");
            }
            if (((Item) ((ArrayList) list).get(i)).icon != VolumePanelRadioButtonsKt.Empty) {
                composer.startReplaceGroup(494950853);
                ProvidedValue providedValueProvides = ContentColorKt.LocalContentColor.provides(Color.m434boximpl(i == volumePanelRadioButtonBarScopeImpl.selectedIndex ? volumePanelRadioButtonBarColors.selectedLabelColor : volumePanelRadioButtonBarColors.labelColor));
                VolumePanelRadioButtonsKt$$ExternalSyntheticLambda9 volumePanelRadioButtonsKt$$ExternalSyntheticLambda9 = new VolumePanelRadioButtonsKt$$ExternalSyntheticLambda9();
                volumePanelRadioButtonsKt$$ExternalSyntheticLambda9.f$0 = list;
                volumePanelRadioButtonsKt$$ExternalSyntheticLambda9.f$1 = i;
                volumePanelRadioButtonsKt$$ExternalSyntheticLambda9.f$2 = rowScope;
                VarHandle.storeStoreFence();
                CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(-322520890, true, volumePanelRadioButtonsKt$$ExternalSyntheticLambda9, composer, 54), composer, 56);
            } else {
                composer.startReplaceGroup(487267937);
            }
            composer.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
