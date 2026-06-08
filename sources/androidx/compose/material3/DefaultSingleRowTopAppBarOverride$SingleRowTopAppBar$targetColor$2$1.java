package androidx.compose.material3;

import androidx.compose.animation.core.EasingKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DefaultSingleRowTopAppBarOverride$SingleRowTopAppBar$targetColor$2$1 implements Function0 {
    public /* synthetic */ SingleRowTopAppBarOverrideScope $this_SingleRowTopAppBar;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TopAppBarColors topAppBarColors = this.$this_SingleRowTopAppBar.colors;
        return Color.m434boximpl(ColorKt.m444lerpjxsXWHM(EasingKt.FastOutLinearInEasing.transform(0.0f), topAppBarColors.containerColor, topAppBarColors.scrolledContainerColor));
    }
}
