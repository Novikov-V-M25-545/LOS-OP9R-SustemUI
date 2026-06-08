package androidx.compose.material3;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.foundation.IndicationNodeFactory;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.node.DelegatableNode;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.ULong;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RippleNodeFactory implements IndicationNodeFactory {
    public final boolean bounded;
    public final long color;
    public final float radius;

    public RippleNodeFactory(float f, long j, boolean z) {
        this.bounded = z;
        this.radius = f;
        this.color = j;
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public final DelegatableNode create(InteractionSource interactionSource) {
        RippleNodeFactory$create$colorProducer$1 rippleNodeFactory$create$colorProducer$1 = new RippleNodeFactory$create$colorProducer$1();
        rippleNodeFactory$create$colorProducer$1.this$0 = this;
        VarHandle.storeStoreFence();
        DelegatingThemeAwareRippleNode delegatingThemeAwareRippleNode = new DelegatingThemeAwareRippleNode();
        delegatingThemeAwareRippleNode.interactionSource = interactionSource;
        delegatingThemeAwareRippleNode.bounded = this.bounded;
        delegatingThemeAwareRippleNode.radius = this.radius;
        delegatingThemeAwareRippleNode.color = rippleNodeFactory$create$colorProducer$1;
        VarHandle.storeStoreFence();
        return delegatingThemeAwareRippleNode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RippleNodeFactory)) {
            return false;
        }
        RippleNodeFactory rippleNodeFactory = (RippleNodeFactory) obj;
        if (this.bounded != rippleNodeFactory.bounded || !Dp.m740equalsimpl0(this.radius, rippleNodeFactory.radius)) {
            return false;
        }
        long j = rippleNodeFactory.color;
        int i = Color.$r8$clinit;
        return ULong.m2651equalsimpl0(this.color, j);
    }

    @Override // androidx.compose.foundation.IndicationNodeFactory
    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.bounded) * 31;
        float f = Dp.Hairline;
        int iM = FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(iHashCode, this.radius, 961);
        int i = Color.$r8$clinit;
        return Long.hashCode(this.color) + iM;
    }
}
