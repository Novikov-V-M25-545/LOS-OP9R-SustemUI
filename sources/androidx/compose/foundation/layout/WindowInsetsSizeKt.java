package androidx.compose.foundation.layout;

import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class WindowInsetsSizeKt {
    public static final WindowInsetsSizeKt$$ExternalSyntheticLambda0 bottomCalc = new WindowInsetsSizeKt$$ExternalSyntheticLambda0();

    public static final Modifier windowInsetsBottomHeight(Modifier modifier, WindowInsets windowInsets) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        DerivedHeightModifier derivedHeightModifier = new DerivedHeightModifier();
        derivedHeightModifier.insets = windowInsets;
        derivedHeightModifier.unconsumedInsets$delegate = SnapshotStateKt.mutableStateOf$default(windowInsets);
        VarHandle.storeStoreFence();
        return modifier.then(derivedHeightModifier);
    }
}
