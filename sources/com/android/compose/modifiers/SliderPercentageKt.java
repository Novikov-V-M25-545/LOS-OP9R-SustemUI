package com.android.compose.modifiers;

import androidx.compose.ui.Modifier;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SliderPercentageKt {
    public static final Modifier sliderPercentage(Modifier modifier, Function0 function0) {
        SliderPercentageElement sliderPercentageElement = new SliderPercentageElement();
        sliderPercentageElement.percentage = function0;
        VarHandle.storeStoreFence();
        return modifier.then(sliderPercentageElement);
    }
}
