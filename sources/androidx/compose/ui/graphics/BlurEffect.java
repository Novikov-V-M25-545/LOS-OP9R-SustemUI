package androidx.compose.ui.graphics;

import android.graphics.RenderEffect;
import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BlurEffect {
    public int edgeTreatment;
    public RenderEffect internalRenderEffect;
    public float radiusX;
    public float radiusY;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BlurEffect)) {
            return false;
        }
        BlurEffect blurEffect = (BlurEffect) obj;
        return this.radiusX == blurEffect.radiusX && this.radiusY == blurEffect.radiusY && this.edgeTreatment == blurEffect.edgeTreatment;
    }

    public final int hashCode() {
        return Integer.hashCode(this.edgeTreatment) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(this.radiusX) * 31, this.radiusY, 31);
    }

    public final String toString() {
        return "BlurEffect(renderEffect=null, radiusX=" + this.radiusX + ", radiusY=" + this.radiusY + ", edgeTreatment=" + ((Object) TileMode.m462toStringimpl(this.edgeTreatment)) + ')';
    }
}
