package androidx.compose.foundation;

import androidx.compose.animation.AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.InspectableValueKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class IndicationKt {
    public static final DynamicProvidableCompositionLocal LocalIndication = CompositionLocalKt.compositionLocalOf$default(new IndicationKt$$ExternalSyntheticLambda0());

    /* JADX INFO: renamed from: androidx.compose.foundation.IndicationKt$indication$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function3 {
        public /* synthetic */ IndicationNodeFactory $indication;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            Composer composer = (Composer) obj2;
            if (AnimatedVisibilityScope$animateEnterExit$2$$ExternalSyntheticOutline0.m((Number) obj3, composer, -353972293)) {
                ComposerKt.traceEventStart("androidx.compose.foundation.indication.<anonymous> (Indication.kt:176)");
            }
            this.$indication.getClass();
            composer.startReplaceGroup(1257603829);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.Indication.rememberUpdatedInstance (Indication.kt:74)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            boolean zChanged = composer.changed(NoIndicationInstance.INSTANCE);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new IndicationModifier();
                VarHandle.storeStoreFence();
                composer.updateRememberedValue(objRememberedValue);
            }
            IndicationModifier indicationModifier = (IndicationModifier) objRememberedValue;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return indicationModifier;
        }
    }

    public static final Modifier indication(Modifier modifier, InteractionSource interactionSource, IndicationNodeFactory indicationNodeFactory) {
        if (indicationNodeFactory == null) {
            return modifier;
        }
        if (indicationNodeFactory instanceof IndicationNodeFactory) {
            IndicationModifierElement indicationModifierElement = new IndicationModifierElement();
            indicationModifierElement.interactionSource = interactionSource;
            indicationModifierElement.indication = indicationNodeFactory;
            VarHandle.storeStoreFence();
            return modifier.then(indicationModifierElement);
        }
        Function1 function1 = InspectableValueKt.NoInspectorInfo;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$indication = indicationNodeFactory;
        VarHandle.storeStoreFence();
        return ComposedModifierKt.composed(modifier, anonymousClass2);
    }
}
