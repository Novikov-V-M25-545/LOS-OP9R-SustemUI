package androidx.compose.foundation;

import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MarqueeDefaults {
    public static final MarqueeSpacing$Companion$$ExternalSyntheticLambda0 Spacing;
    public static final float Velocity;

    static {
        MarqueeSpacing$Companion$$ExternalSyntheticLambda0 marqueeSpacing$Companion$$ExternalSyntheticLambda0 = new MarqueeSpacing$Companion$$ExternalSyntheticLambda0();
        VarHandle.storeStoreFence();
        Spacing = marqueeSpacing$Companion$$ExternalSyntheticLambda0;
        Velocity = Dp.m739constructorimpl(30);
    }
}
