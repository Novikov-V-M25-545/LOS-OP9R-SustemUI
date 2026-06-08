package com.android.systemui.shared.rotation;

import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.FixedIntInsets$$ExternalSyntheticOutline0;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class FloatingRotationButtonPositionCalculator {
    public int defaultMargin;
    public boolean floatingRotationButtonPositionLeft;
    public int taskbarMarginBottom;
    public int taskbarMarginLeft;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Position {
        public int gravity;
        public int translationX;
        public int translationY;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Position)) {
                return false;
            }
            Position position = (Position) obj;
            return this.gravity == position.gravity && this.translationX == position.translationX && this.translationY == position.translationY;
        }

        public final int hashCode() {
            return Integer.hashCode(this.translationY) + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.translationX, Integer.hashCode(this.gravity) * 31, 31);
        }

        public final String toString() {
            int i = this.gravity;
            int i2 = this.translationX;
            return FixedIntInsets$$ExternalSyntheticOutline0.m(MutableObjectList$$ExternalSyntheticOutline0.m(i, i2, "Position(gravity=", ", translationX=", ", translationY="), this.translationY, ")");
        }
    }

    public final Position calculatePosition(int i, boolean z, boolean z2) {
        int i2 = this.defaultMargin;
        boolean z3 = (i == 0 || i == 1) && z && !z2;
        int i3 = 83;
        if (this.floatingRotationButtonPositionLeft) {
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Invalid rotation "));
                        }
                        i3 = 51;
                    }
                    i3 = 53;
                }
                i3 = 85;
            }
        } else if (i == 0) {
            i3 = 85;
        } else if (i == 1) {
            i3 = 53;
        } else if (i == 2) {
            i3 = 51;
        } else if (i != 3) {
            throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "Invalid rotation "));
        }
        int i4 = z3 ? this.taskbarMarginLeft : i2;
        if (z3) {
            i2 = this.taskbarMarginBottom;
        }
        if ((i3 & 5) == 5) {
            i4 = -i4;
        }
        if ((i3 & 80) == 80) {
            i2 = -i2;
        }
        Position position = new Position();
        position.gravity = i3;
        position.translationX = i4;
        position.translationY = i2;
        VarHandle.storeStoreFence();
        return position;
    }
}
