package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.runtime.State;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.state.ToggleableState;
import com.android.systemui.qs.panels.ui.viewmodel.AccessibilityUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonTileKt$LargeTileContent$3$1$1 implements Function1 {
    public /* synthetic */ Object $animatedBackgroundColor$delegate;
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DrawScope.m498drawRectnJ9OG0$default((DrawScope) obj, ((Color) ((State) this.$animatedBackgroundColor$delegate).getValue()).value, 0L, 0L, 0.0f, null, 0, 126);
                break;
            default:
                SemanticsConfiguration semanticsConfiguration = (SemanticsConfiguration) obj;
                AccessibilityUiState accessibilityUiState = (AccessibilityUiState) this.$animatedBackgroundColor$delegate;
                SemanticsPropertiesKt.setContentDescription(semanticsConfiguration, accessibilityUiState.contentDescription);
                SemanticsPropertiesKt.setStateDescription(semanticsConfiguration, accessibilityUiState.stateDescription);
                ToggleableState toggleableState = accessibilityUiState.toggleableState;
                if (toggleableState != null) {
                    SemanticsPropertiesKt.setToggleableState(semanticsConfiguration, toggleableState);
                }
                SemanticsPropertiesKt.m647setRolekuIjeqM(semanticsConfiguration, 2);
                break;
        }
        return Unit.INSTANCE;
    }
}
