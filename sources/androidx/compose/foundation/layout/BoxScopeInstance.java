package androidx.compose.foundation.layout;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BoxScopeInstance implements BoxScope {
    public static final BoxScopeInstance INSTANCE = new BoxScopeInstance();

    @Override // androidx.compose.foundation.layout.BoxScope
    public final Modifier align(Modifier modifier, Alignment alignment) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new BoxChildDataElement(alignment, false));
    }

    public final Modifier matchParentSize(Modifier modifier) {
        Alignment.Companion.getClass();
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new BoxChildDataElement(Alignment.Companion.Center, true));
    }
}
