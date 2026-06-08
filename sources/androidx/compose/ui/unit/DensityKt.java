package androidx.compose.ui.unit;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class DensityKt {
    public static final DensityImpl Density(float f, float f2) {
        DensityImpl densityImpl = new DensityImpl();
        densityImpl.density = f;
        densityImpl.fontScale = f2;
        VarHandle.storeStoreFence();
        return densityImpl;
    }
}
