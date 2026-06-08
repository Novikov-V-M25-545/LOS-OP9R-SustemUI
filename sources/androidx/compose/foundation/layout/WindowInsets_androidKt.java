package androidx.compose.foundation.layout;

import androidx.core.graphics.Insets;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class WindowInsets_androidKt {
    public static final InsetsValues toInsetsValues(Insets insets) {
        int i = insets.left;
        int i2 = insets.top;
        int i3 = insets.right;
        int i4 = insets.bottom;
        InsetsValues insetsValues = new InsetsValues();
        insetsValues.left = i;
        insetsValues.top = i2;
        insetsValues.right = i3;
        insetsValues.bottom = i4;
        VarHandle.storeStoreFence();
        return insetsValues;
    }
}
