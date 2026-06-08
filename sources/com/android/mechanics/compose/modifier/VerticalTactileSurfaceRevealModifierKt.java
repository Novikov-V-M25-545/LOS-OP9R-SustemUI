package com.android.mechanics.compose.modifier;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.mechanics.effects.RevealOnThreshold;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class VerticalTactileSurfaceRevealModifierKt {
    public static final RevealOnThreshold DefaultRevealOnThreshold;

    static {
        float f = RevealOnThreshold.Defaults.MinSize;
        float f2 = RevealOnThreshold.Defaults.CornerMaxSize;
        RevealOnThreshold revealOnThreshold = new RevealOnThreshold();
        revealOnThreshold.minSize = f;
        revealOnThreshold.cornerMaxSize = f2;
        float f3 = 0;
        if (Float.compare(f, Dp.m739constructorimpl(f3)) < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (Float.compare(f2, Dp.m739constructorimpl(f3)) < 0) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        VarHandle.storeStoreFence();
        DefaultRevealOnThreshold = revealOnThreshold;
    }

    public static Modifier verticalTactileSurfaceReveal$default(Modifier.Companion companion, float f, String str) {
        VerticalTactileSurfaceRevealElement verticalTactileSurfaceRevealElement = new VerticalTactileSurfaceRevealElement();
        verticalTactileSurfaceRevealElement.deltaY = f;
        verticalTactileSurfaceRevealElement.revealOnThreshold = DefaultRevealOnThreshold;
        verticalTactileSurfaceRevealElement.label = str;
        VarHandle.storeStoreFence();
        companion.getClass();
        return verticalTactileSurfaceRevealElement;
    }
}
