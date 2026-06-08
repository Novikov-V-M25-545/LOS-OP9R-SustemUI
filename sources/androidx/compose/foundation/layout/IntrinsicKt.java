package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IntrinsicKt {
    public static final Modifier height(Modifier modifier, IntrinsicSize intrinsicSize) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        IntrinsicHeightElement intrinsicHeightElement = new IntrinsicHeightElement();
        intrinsicHeightElement.height = intrinsicSize;
        intrinsicHeightElement.enforceIncoming = true;
        VarHandle.storeStoreFence();
        return modifier.then(intrinsicHeightElement);
    }

    public static final Modifier width(Modifier modifier, IntrinsicSize intrinsicSize) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        IntrinsicWidthElement intrinsicWidthElement = new IntrinsicWidthElement();
        intrinsicWidthElement.width = intrinsicSize;
        intrinsicWidthElement.enforceIncoming = true;
        VarHandle.storeStoreFence();
        return modifier.then(intrinsicWidthElement);
    }
}
