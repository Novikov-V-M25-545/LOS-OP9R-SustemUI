package com.android.systemui.volume.panel.component.button.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ToggleButtonComponent$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ToggleButtonComponent f$0;
    public /* synthetic */ VolumePanelComposeScope f$1;
    public /* synthetic */ Modifier f$2;
    public /* synthetic */ int f$3;

    public /* synthetic */ ToggleButtonComponent$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                ToggleButtonComponent toggleButtonComponent = this.f$0;
                VolumePanelComposeScope volumePanelComposeScope = this.f$1;
                Modifier modifier = this.f$2;
                int i = this.f$3;
                ((Integer) obj2).intValue();
                toggleButtonComponent.Content(volumePanelComposeScope, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1));
                break;
            default:
                ToggleButtonComponent toggleButtonComponent2 = this.f$0;
                VolumePanelComposeScope volumePanelComposeScope2 = this.f$1;
                Modifier modifier2 = this.f$2;
                int i2 = this.f$3;
                ((Integer) obj2).intValue();
                toggleButtonComponent2.Content(volumePanelComposeScope2, modifier2, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i2 | 1));
                break;
        }
        return Unit.INSTANCE;
    }
}
