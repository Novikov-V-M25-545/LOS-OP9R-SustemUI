package androidx.compose.material.ripple;

import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class RippleContainer extends ViewGroup {
    public int MaxRippleHosts;
    public int nextHostIndex;
    public RippleHostMap rippleHostMap;
    public List rippleHosts;
    public List unusedRippleHosts;

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
