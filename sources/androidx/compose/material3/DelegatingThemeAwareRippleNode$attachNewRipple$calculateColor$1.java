package androidx.compose.material3;

import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class DelegatingThemeAwareRippleNode$attachNewRipple$calculateColor$1 implements ColorProducer {
    public /* synthetic */ DelegatingThemeAwareRippleNode this$0;

    @Override // androidx.compose.ui.graphics.ColorProducer
    /* JADX INFO: renamed from: invoke-0d7_KjU, reason: not valid java name */
    public final long mo260invoke0d7_KjU() {
        DelegatingThemeAwareRippleNode delegatingThemeAwareRippleNode = this.this$0;
        long jMo260invoke0d7_KjU = delegatingThemeAwareRippleNode.color.mo260invoke0d7_KjU();
        if (jMo260invoke0d7_KjU != 16) {
            return jMo260invoke0d7_KjU;
        }
        RippleConfiguration rippleConfiguration = (RippleConfiguration) CompositionLocalConsumerModifierNodeKt.currentValueOf(delegatingThemeAwareRippleNode, RippleKt.LocalRippleConfiguration);
        if (rippleConfiguration != null) {
            long j = rippleConfiguration.color;
            if (j != 16) {
                return j;
            }
        }
        return ((Color) CompositionLocalConsumerModifierNodeKt.currentValueOf(delegatingThemeAwareRippleNode, ContentColorKt.LocalContentColor)).value;
    }
}
