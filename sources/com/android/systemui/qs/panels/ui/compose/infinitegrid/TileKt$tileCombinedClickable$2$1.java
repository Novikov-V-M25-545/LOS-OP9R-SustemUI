package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import com.android.systemui.qs.panels.ui.viewmodel.AccessibilityUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class TileKt$tileCombinedClickable$2$1 implements Function1 {
    public /* synthetic */ AccessibilityUiState $accessibilityUiState;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SemanticsPropertiesKt.setContentDescription((SemanticsConfiguration) obj, this.$accessibilityUiState.contentDescription);
        return Unit.INSTANCE;
    }
}
