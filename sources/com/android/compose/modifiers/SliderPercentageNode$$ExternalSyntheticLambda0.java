package com.android.compose.modifiers;

import android.content.res.Configuration;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.SemanticsModifierNodeKt;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Locale;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class SliderPercentageNode$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ SliderPercentageNode f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        SliderPercentageNode sliderPercentageNode = this.f$0;
        Locale locale = sliderPercentageNode.locale;
        Locale locale2 = ((Configuration) CompositionLocalConsumerModifierNodeKt.currentValueOf(sliderPercentageNode, AndroidCompositionLocals_androidKt.LocalConfiguration)).getLocales().get(0);
        sliderPercentageNode.locale = locale2;
        if (!Intrinsics.areEqual(locale2, locale)) {
            SemanticsModifierNodeKt.invalidateSemantics(sliderPercentageNode);
        }
        return Unit.INSTANCE;
    }
}
