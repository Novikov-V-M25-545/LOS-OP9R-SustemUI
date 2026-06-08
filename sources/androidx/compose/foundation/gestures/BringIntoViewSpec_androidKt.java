package androidx.compose.foundation.gestures;

import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.ComputedProvidableCompositionLocal;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BringIntoViewSpec_androidKt {
    public static final ComputedProvidableCompositionLocal LocalBringIntoViewSpec = CompositionLocalKt.compositionLocalWithComputedDefaultOf(new BringIntoViewSpec_androidKt$$ExternalSyntheticLambda0());
    public static final BringIntoViewSpec_androidKt$PivotBringIntoViewSpec$1 PivotBringIntoViewSpec;

    static {
        BringIntoViewSpec_androidKt$PivotBringIntoViewSpec$1 bringIntoViewSpec_androidKt$PivotBringIntoViewSpec$1 = new BringIntoViewSpec_androidKt$PivotBringIntoViewSpec$1();
        VarHandle.storeStoreFence();
        PivotBringIntoViewSpec = bringIntoViewSpec_androidKt$PivotBringIntoViewSpec$1;
    }
}
