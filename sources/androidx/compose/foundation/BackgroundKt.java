package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class BackgroundKt {
    public static final Modifier background(Modifier modifier, Brush brush, Shape shape, float f) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new BackgroundElement(0L, brush, f, shape, 1));
    }

    /* JADX INFO: renamed from: background-bw27NRU, reason: not valid java name */
    public static final Modifier m32backgroundbw27NRU(Modifier modifier, long j, Shape shape) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new BackgroundElement(j, null, 1.0f, shape, 2));
    }
}
