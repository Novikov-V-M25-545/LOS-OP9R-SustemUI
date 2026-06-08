package androidx.compose.ui.graphics.colorspace;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Adaptation$Companion$Bradford$1 {
    public static final Adaptation$Companion$Bradford$1 Bradford;
    public float[] transform;

    static {
        Adaptation$Companion$Bradford$1 adaptation$Companion$Bradford$1 = new Adaptation$Companion$Bradford$1();
        adaptation$Companion$Bradford$1.transform = new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f};
        VarHandle.storeStoreFence();
        Bradford = adaptation$Companion$Bradford$1;
    }

    public final String toString() {
        return "Bradford";
    }
}
