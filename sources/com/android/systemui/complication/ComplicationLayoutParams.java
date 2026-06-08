package com.android.systemui.complication;

import android.view.ViewGroup;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ComplicationLayoutParams extends ViewGroup.LayoutParams {
    public static final Map INVALID_DIRECTIONS;
    public static final int[] INVALID_POSITIONS = {3, 12};
    public final int mConstraint;
    public final int mDirection;
    public final int mDirectionalSpacing;
    public final int mPosition;
    public final int mWeight;

    static {
        HashMap map = new HashMap();
        INVALID_DIRECTIONS = map;
        map.put(2, 2);
        map.put(1, 1);
        map.put(4, 4);
        map.put(8, 8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComplicationLayoutParams(int i, int i2) {
        super(0, -2);
        int[] iArr = INVALID_POSITIONS;
        for (int i3 = 0; i3 < 2; i3++) {
            int i4 = iArr[i3];
            if ((6 & i4) == i4) {
                throw new IllegalArgumentException("invalid position:6");
            }
        }
        this.mPosition = 6;
        for (int i5 = 1; i5 <= 8; i5 <<= 1) {
            if ((6 & i5) == i5) {
                Map map = INVALID_DIRECTIONS;
                if (map.containsKey(Integer.valueOf(i5)) && (((Integer) map.get(Integer.valueOf(i5))).intValue() & i) != 0) {
                    throw new IllegalArgumentException(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "invalid direction:"));
                }
            }
        }
        this.mDirection = i;
        this.mWeight = i2;
        this.mDirectionalSpacing = -1;
        this.mConstraint = -1;
    }

    public static void iteratePositions(Consumer consumer, int i) {
        for (int i2 = 1; i2 <= 8; i2 <<= 1) {
            if ((i & i2) == i2) {
                consumer.accept(Integer.valueOf(i2));
            }
        }
    }
}
