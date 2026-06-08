package androidx.compose.material3;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.unit.Density;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SurfaceKt$Surface$1 implements Function2 {
    public /* synthetic */ float $absoluteElevation;
    public /* synthetic */ BorderStroke $border;
    public /* synthetic */ long $color;
    public /* synthetic */ Function2 $content;
    public /* synthetic */ Modifier $modifier;
    public /* synthetic */ float $shadowElevation;
    public /* synthetic */ Shape $shape;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        int iIntValue = ((Number) obj2).intValue();
        boolean zShouldExecute = composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1);
        Unit unit = Unit.INSTANCE;
        if (!zShouldExecute) {
            composer.skipToGroupEnd();
            return unit;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.material3.Surface.<anonymous> (Surface.kt:110)");
        }
        Modifier modifierM302access$surfaceXOJAsU = SurfaceKt.m302access$surfaceXOJAsU(this.$modifier, this.$shape, SurfaceKt.m303access$surfaceColorAtElevationCLU3JFs(this.$color, this.$absoluteElevation, composer), this.$border, ((Density) composer.consume(CompositionLocalsKt.getLocalDensity())).mo58toPx0680j_4(this.$shadowElevation));
        Object objRememberedValue = composer.rememberedValue();
        Composer.Companion companion = Composer.Companion;
        if (objRememberedValue == companion.getEmpty()) {
            objRememberedValue = new SurfaceKt$Surface$1$$ExternalSyntheticLambda0();
            composer.updateRememberedValue(objRememberedValue);
        }
        Modifier modifierSemantics = SemanticsModifierKt.semantics(modifierM302access$surfaceXOJAsU, false, (Function1) objRememberedValue);
        Object objRememberedValue2 = composer.rememberedValue();
        if (objRememberedValue2 == companion.getEmpty()) {
            objRememberedValue2 = SurfaceKt$Surface$1$3$1.INSTANCE;
            composer.updateRememberedValue(objRememberedValue2);
        }
        Modifier modifierPointerInput = SuspendingPointerInputFilterKt.pointerInput(modifierSemantics, unit, (PointerInputEventHandler) objRememberedValue2);
        Function2 function2 = this.$content;
        Alignment.Companion.getClass();
        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, true);
        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer);
        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierPointerInput);
        ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
        Function0 constructor = companion2.getConstructor();
        if (composer.getApplier() == null) {
            ComposablesKt.invalidApplier();
            throw null;
        }
        composer.startReusableNode();
        if (composer.getInserting()) {
            composer.createNode(constructor);
        } else {
            composer.useNode();
        }
        Composer composerM326constructorimpl = Updater.m326constructorimpl(composer);
        Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
        if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
            AnimatedContentKt$$ExternalSyntheticOutline0.m(currentCompositeKeyHash, composerM326constructorimpl, currentCompositeKeyHash, function2M);
        }
        if (AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2$$ExternalSyntheticOutline0.m(function2, composer, FlowLayoutKt$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, modifierMaterializeModifier, 0))) {
            ComposerKt.traceEventEnd();
        }
        return unit;
    }
}
