package androidx.compose.foundation;

import androidx.compose.animation.AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClickableKt$clickable$2 implements Function3 {
    public /* synthetic */ Function0 $onClick;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MutableInteractionSource mutableInteractionSource;
        Composer composer = (Composer) obj2;
        if (AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m((Number) obj3, composer, -756081143)) {
            ComposerKt.traceEventStart("androidx.compose.foundation.clickable.<anonymous> (Clickable.kt:144)");
        }
        IndicationNodeFactory indicationNodeFactory = (IndicationNodeFactory) composer.consume(IndicationKt.LocalIndication);
        if (indicationNodeFactory instanceof IndicationNodeFactory) {
            composer.startReplaceGroup(-1604682242);
            composer.endReplaceGroup();
            mutableInteractionSource = null;
        } else {
            composer.startReplaceGroup(-1604549624);
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composer.updateRememberedValue(objRememberedValue);
            }
            mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            composer.endReplaceGroup();
        }
        Modifier modifierM39clickableO2vRcR0 = ClickableKt.m39clickableO2vRcR0(Modifier.Companion, mutableInteractionSource, indicationNodeFactory, true, null, null, this.$onClick);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        composer.endReplaceGroup();
        return modifierM39clickableO2vRcR0;
    }
}
