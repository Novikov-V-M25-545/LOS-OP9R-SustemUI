package com.android.compose.modifiers;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SizeKt {
    public static final PaddingKt$$ExternalSyntheticLambda0 SizeUnspecified = new PaddingKt$$ExternalSyntheticLambda0();

    public static final Modifier height(Modifier modifier, Function1 function1) {
        Function1 function12 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new SizeModifier(null, function1, null, function1, 5));
    }

    public static final Modifier width(Modifier modifier, Function1 function1) {
        Function1 function12 = InspectableValueKt.NoInspectorInfo;
        return modifier.then(new SizeModifier(function1, null, function1, null, 10));
    }
}
