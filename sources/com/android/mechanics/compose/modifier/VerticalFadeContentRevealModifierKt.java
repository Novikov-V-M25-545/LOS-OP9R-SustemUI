package com.android.mechanics.compose.modifier;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class VerticalFadeContentRevealModifierKt {
    public static final Modifier verticalFadeContentReveal(Modifier.Companion companion, float f, String str) {
        FadeContentRevealElement fadeContentRevealElement = new FadeContentRevealElement();
        fadeContentRevealElement.deltaY = f;
        fadeContentRevealElement.label = str;
        VarHandle.storeStoreFence();
        companion.getClass();
        return fadeContentRevealElement;
    }
}
