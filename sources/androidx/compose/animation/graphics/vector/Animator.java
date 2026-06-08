package androidx.compose.animation.graphics.vector;

import androidx.collection.MutableScatterMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Animator {
    /* JADX WARN: Code restructure failed: missing block: B:100:0x01c8, code lost:
    
        throw new java.lang.IllegalStateException("Unknown propertyName: ".concat(r16));
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Configure(androidx.compose.animation.core.Transition r21, androidx.compose.animation.graphics.vector.StateVectorConfig r22, int r23, androidx.compose.runtime.Composer r24, int r25) {
        /*
            Method dump skipped, instruction units count: 610
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.animation.graphics.vector.Animator.Configure(androidx.compose.animation.core.Transition, androidx.compose.animation.graphics.vector.StateVectorConfig, int, androidx.compose.runtime.Composer, int):void");
    }

    public abstract void collectPropertyValues(MutableScatterMap mutableScatterMap, int i, int i2);

    public abstract int getTotalDuration();
}
