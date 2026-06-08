package com.android.compose.modifiers;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class PaddingKt {
    public static final PaddingKt$$ExternalSyntheticLambda0 PaddingUnspecified = new PaddingKt$$ExternalSyntheticLambda0();

    public static Modifier padding$default(Modifier modifier, Function1 function1, Function1 function12, int i) {
        int i2 = i & 8;
        PaddingKt$$ExternalSyntheticLambda0 paddingKt$$ExternalSyntheticLambda0 = PaddingUnspecified;
        if (i2 != 0) {
            function12 = paddingKt$$ExternalSyntheticLambda0;
        }
        Function1 function13 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new PaddingModifier(paddingKt$$ExternalSyntheticLambda0, function1, paddingKt$$ExternalSyntheticLambda0, function12));
    }

    public static Modifier padding$default$1(Modifier modifier, Function1 function1, Function1 function12, int i) {
        int i2 = i & 1;
        PaddingKt$$ExternalSyntheticLambda0 paddingKt$$ExternalSyntheticLambda0 = PaddingUnspecified;
        if (i2 != 0) {
            function1 = paddingKt$$ExternalSyntheticLambda0;
        }
        if ((i & 2) != 0) {
            function12 = paddingKt$$ExternalSyntheticLambda0;
        }
        Function1 function13 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new PaddingModifier(function1, function12, function1, function12));
    }
}
