package com.android.systemui.shared.shadow;

import android.graphics.Canvas;
import android.graphics.Color;
import android.widget.TextView;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.CubicBezierEasing$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class DoubleShadowTextHelper {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ShadowInfo {
        public final float alpha;
        public final float blur;
        public final float offsetX;
        public final float offsetY;

        public ShadowInfo(float f, float f2, float f3, float f4) {
            this.blur = f;
            this.offsetX = f2;
            this.offsetY = f3;
            this.alpha = f4;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShadowInfo)) {
                return false;
            }
            ShadowInfo shadowInfo = (ShadowInfo) obj;
            return Float.compare(this.blur, shadowInfo.blur) == 0 && Float.compare(this.offsetX, shadowInfo.offsetX) == 0 && Float.compare(this.offsetY, shadowInfo.offsetY) == 0 && Float.compare(this.alpha, shadowInfo.alpha) == 0;
        }

        public final int hashCode() {
            return Float.hashCode(this.alpha) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(this.blur) * 31, this.offsetX, 31), this.offsetY, 31);
        }

        public final String toString() {
            StringBuilder sbM = CubicBezierEasing$$ExternalSyntheticOutline0.m("ShadowInfo(blur=", this.blur, ", offsetX=", this.offsetX, ", offsetY=");
            sbM.append(this.offsetY);
            sbM.append(", alpha=");
            sbM.append(this.alpha);
            sbM.append(")");
            return sbM.toString();
        }
    }

    public static void applyShadows(ShadowInfo shadowInfo, ShadowInfo shadowInfo2, TextView textView, Canvas canvas, Function0 function0) {
        textView.getPaint().setShadowLayer(shadowInfo2.blur, shadowInfo2.offsetX, shadowInfo2.offsetY, Color.argb(shadowInfo2.alpha, 0.0f, 0.0f, 0.0f));
        function0.invoke();
        canvas.save();
        canvas.clipRect(textView.getScrollX(), textView.getExtendedPaddingTop() + textView.getScrollY(), textView.getWidth() + textView.getScrollX(), textView.getHeight() + textView.getScrollY());
        textView.getPaint().setShadowLayer(shadowInfo.blur, shadowInfo.offsetX, shadowInfo.offsetY, Color.argb(shadowInfo.alpha, 0.0f, 0.0f, 0.0f));
        function0.invoke();
        canvas.restore();
    }
}
