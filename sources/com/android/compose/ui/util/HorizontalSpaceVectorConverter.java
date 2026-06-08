package com.android.compose.ui.util;

import androidx.compose.ui.unit.Velocity;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class HorizontalSpaceVectorConverter implements SpaceVectorConverter {
    public static final HorizontalSpaceVectorConverter INSTANCE = new HorizontalSpaceVectorConverter();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof HorizontalSpaceVectorConverter);
    }

    public final int hashCode() {
        return 844560757;
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* JADX INFO: renamed from: toFloat-TH1AsA0$1 */
    public final float mo825toFloatTH1AsA0$1(long j) {
        return Velocity.m777getXimpl(j);
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* JADX INFO: renamed from: toFloat-k-4lQ0M$1 */
    public final float mo826toFloatk4lQ0M$1(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* JADX INFO: renamed from: toIntOffset-Bjo55l4 */
    public final long mo827toIntOffsetBjo55l4(int i) {
        return (((long) i) << 32) | (((long) 0) & 4294967295L);
    }

    @Override // com.android.compose.ui.util.SpaceVectorConverter
    /* JADX INFO: renamed from: toOffset-tuRUvjQ$1 */
    public final long mo828toOffsettuRUvjQ$1(float f) {
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
    }

    public final String toString() {
        return "HorizontalSpaceVectorConverter";
    }
}
