package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.text.TextPointerIcon_androidKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.StylusHoverIconModifierElement;
import androidx.compose.ui.internal.InlineClassHelperKt;
import androidx.compose.ui.node.DpTouchBoundsExpansion;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class StylusHandwritingKt {
    public static final DpTouchBoundsExpansion HandwritingBoundsExpansion;

    static {
        float fM739constructorimpl = Dp.m739constructorimpl(40);
        float fM739constructorimpl2 = Dp.m739constructorimpl(10);
        DpTouchBoundsExpansion dpTouchBoundsExpansion = new DpTouchBoundsExpansion();
        dpTouchBoundsExpansion.start = fM739constructorimpl2;
        dpTouchBoundsExpansion.top = fM739constructorimpl;
        dpTouchBoundsExpansion.end = fM739constructorimpl2;
        dpTouchBoundsExpansion.bottom = fM739constructorimpl;
        if (fM739constructorimpl2 < 0.0f) {
            InlineClassHelperKt.throwIllegalArgumentException("Left must be non-negative");
        }
        if (fM739constructorimpl < 0.0f) {
            InlineClassHelperKt.throwIllegalArgumentException("Top must be non-negative");
        }
        if (fM739constructorimpl2 < 0.0f) {
            InlineClassHelperKt.throwIllegalArgumentException("Right must be non-negative");
        }
        if (fM739constructorimpl < 0.0f) {
            InlineClassHelperKt.throwIllegalArgumentException("Bottom must be non-negative");
        }
        VarHandle.storeStoreFence();
        HandwritingBoundsExpansion = dpTouchBoundsExpansion;
    }

    public static final Modifier stylusHandwriting(Modifier modifier, boolean z, boolean z2, Function0 function0) {
        if (!z) {
            return modifier;
        }
        if (z2) {
            StylusHoverIconModifierElement stylusHoverIconModifierElement = new StylusHoverIconModifierElement();
            stylusHoverIconModifierElement.icon = TextPointerIcon_androidKt.handwritingPointerIcon;
            stylusHoverIconModifierElement.touchBoundsExpansion = HandwritingBoundsExpansion;
            VarHandle.storeStoreFence();
            modifier = modifier.then(stylusHoverIconModifierElement);
        }
        StylusHandwritingElement stylusHandwritingElement = new StylusHandwritingElement();
        stylusHandwritingElement.onHandwritingSlopExceeded = function0;
        VarHandle.storeStoreFence();
        return modifier.then(stylusHandwritingElement);
    }
}
