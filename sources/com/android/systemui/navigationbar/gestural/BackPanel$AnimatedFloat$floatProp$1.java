package com.android.systemui.navigationbar.gestural;

import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.android.systemui.navigationbar.gestural.BackPanel;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BackPanel$AnimatedFloat$floatProp$1 extends FloatPropertyCompat {
    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public final float getValue(Object obj) {
        return ((BackPanel.AnimatedFloat) obj).pos;
    }

    @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
    public final void setValue(Object obj, float f) {
        BackPanel.AnimatedFloat animatedFloat = (BackPanel.AnimatedFloat) obj;
        if (animatedFloat.pos == f) {
            return;
        }
        animatedFloat.pos = f;
        BackPanel.this.invalidate();
    }
}
