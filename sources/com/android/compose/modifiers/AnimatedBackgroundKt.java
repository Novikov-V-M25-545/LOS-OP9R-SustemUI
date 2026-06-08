package com.android.compose.modifiers;

import androidx.compose.material3.DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.platform.InspectableValueKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class AnimatedBackgroundKt {
    public static final DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3 DefaultAlpha = new DefaultSingleRowTopAppBarOverride$$ExternalSyntheticLambda3();

    public static final Modifier animatedBackground(Modifier modifier, Function0 function0, Function0 function02, Shape shape) {
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        BackgroundElement backgroundElement = new BackgroundElement();
        backgroundElement.color = function0;
        backgroundElement.alpha = function02;
        backgroundElement.shape = shape;
        VarHandle.storeStoreFence();
        return modifier.then(backgroundElement);
    }
}
