package androidx.compose.material3;

import androidx.compose.animation.FlingCalculator$FlingInfo$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.Dp;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CardElevation {
    public float defaultElevation;
    public float disabledElevation;
    public float focusedElevation;
    public float hoveredElevation;
    public float pressedElevation;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof CardElevation)) {
            return false;
        }
        CardElevation cardElevation = (CardElevation) obj;
        return Dp.m740equalsimpl0(this.defaultElevation, cardElevation.defaultElevation) && Dp.m740equalsimpl0(this.pressedElevation, cardElevation.pressedElevation) && Dp.m740equalsimpl0(this.focusedElevation, cardElevation.focusedElevation) && Dp.m740equalsimpl0(this.hoveredElevation, cardElevation.hoveredElevation) && Dp.m740equalsimpl0(this.disabledElevation, cardElevation.disabledElevation);
    }

    public final int hashCode() {
        float f = this.defaultElevation;
        float f2 = Dp.Hairline;
        return Float.hashCode(this.disabledElevation) + FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(FlingCalculator$FlingInfo$$ExternalSyntheticOutline0.m(Float.hashCode(f) * 31, this.pressedElevation, 31), this.focusedElevation, 31), this.hoveredElevation, 31);
    }
}
