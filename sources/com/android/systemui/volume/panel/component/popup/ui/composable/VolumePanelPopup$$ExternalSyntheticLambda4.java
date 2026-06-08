package com.android.systemui.volume.panel.component.popup.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class VolumePanelPopup$$ExternalSyntheticLambda4 implements Function2 {
    public /* synthetic */ VolumePanelPopup f$0;
    public /* synthetic */ SystemUIDialog f$1;
    public /* synthetic */ Function4 f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        VolumePanelPopup volumePanelPopup = this.f$0;
        SystemUIDialog systemUIDialog = this.f$1;
        Function4 function4 = this.f$2;
        int i = this.f$3;
        ((Integer) obj2).intValue();
        volumePanelPopup.PopupComposable(systemUIDialog, function4, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }
}
