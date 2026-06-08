package androidx.compose.animation;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.unit.IntSize;
import androidx.constraintlayout.widget.ConstraintSet;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AnimationModifierKt {
    public static final long InvalidSize;

    static {
        long j = ConstraintSet.Layout.UNSET_GONE_MARGIN;
        InvalidSize = (j & 4294967295L) | (j << 32);
    }

    public static Modifier animateContentSize$default(Modifier modifier) {
        long j = 1;
        SpringSpec springSpecSpring$default = AnimationSpecKt.spring$default(0.0f, 400.0f, IntSize.m760boximpl((j & 4294967295L) | (j << 32)), 1);
        Modifier modifierClipToBounds = ClipKt.clipToBounds(modifier);
        Alignment.Companion.getClass();
        SizeAnimationModifierElement sizeAnimationModifierElement = new SizeAnimationModifierElement();
        sizeAnimationModifierElement.animationSpec = springSpecSpring$default;
        sizeAnimationModifierElement.alignment = Alignment.Companion.TopStart;
        VarHandle.storeStoreFence();
        return modifierClipToBounds.then(sizeAnimationModifierElement);
    }
}
