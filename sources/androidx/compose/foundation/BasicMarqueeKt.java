package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BasicMarqueeKt {
    /* JADX INFO: renamed from: basicMarquee-1Mj1MLw$default, reason: not valid java name */
    public static Modifier m33basicMarquee1Mj1MLw$default(Modifier modifier, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            MarqueeSpacing$Companion$$ExternalSyntheticLambda0 marqueeSpacing$Companion$$ExternalSyntheticLambda0 = MarqueeDefaults.Spacing;
            i = 3;
        }
        MarqueeSpacing$Companion$$ExternalSyntheticLambda0 marqueeSpacing$Companion$$ExternalSyntheticLambda02 = MarqueeDefaults.Spacing;
        if ((i3 & 8) != 0) {
            i2 = 1200;
        }
        MarqueeSpacing$Companion$$ExternalSyntheticLambda0 marqueeSpacing$Companion$$ExternalSyntheticLambda03 = MarqueeDefaults.Spacing;
        float f = MarqueeDefaults.Velocity;
        MarqueeModifierElement marqueeModifierElement = new MarqueeModifierElement();
        marqueeModifierElement.iterations = i;
        marqueeModifierElement.delayMillis = 1200;
        marqueeModifierElement.initialDelayMillis = i2;
        marqueeModifierElement.spacing = marqueeSpacing$Companion$$ExternalSyntheticLambda03;
        marqueeModifierElement.velocity = f;
        VarHandle.storeStoreFence();
        return modifier.then(marqueeModifierElement);
    }
}
