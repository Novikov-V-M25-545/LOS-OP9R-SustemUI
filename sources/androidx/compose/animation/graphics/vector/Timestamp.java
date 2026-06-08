package androidx.compose.animation.graphics.vector;

import androidx.compose.animation.core.RepeatMode;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Timestamp {
    public final int durationMillis;
    public final PropertyValuesHolder1D holder;
    public final int repeatCount;
    public final RepeatMode repeatMode;
    public final int timeMillis;

    public Timestamp(int i, int i2, int i3, RepeatMode repeatMode, PropertyValuesHolder1D propertyValuesHolder1D) {
        this.timeMillis = i;
        this.durationMillis = i2;
        this.repeatCount = i3;
        this.repeatMode = repeatMode;
        this.holder = propertyValuesHolder1D;
    }
}
