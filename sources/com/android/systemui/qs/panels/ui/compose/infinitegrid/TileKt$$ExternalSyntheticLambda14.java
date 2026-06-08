package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.state.ToggleableState;
import com.android.systemui.qs.panels.ui.viewmodel.AccessibilityUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileKt$$ExternalSyntheticLambda14 implements Function1 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ AccessibilityUiState f$2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ToggleableState toggleableState;
        boolean z = this.f$0;
        boolean z2 = this.f$1;
        AccessibilityUiState accessibilityUiState = this.f$2;
        SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
        int i = (z && z2) ? 2 : accessibilityUiState.accessibilityRole;
        if (i == 2 && (toggleableState = accessibilityUiState.toggleableState) != null) {
            SemanticsPropertiesKt.setToggleableState(semanticsConfiguration, toggleableState);
        }
        SemanticsPropertiesKt.m647setRolekuIjeqM(semanticsConfiguration, i);
        SemanticsPropertiesKt.setStateDescription(semanticsConfiguration, accessibilityUiState.stateDescription);
        return Unit.INSTANCE;
    }
}
