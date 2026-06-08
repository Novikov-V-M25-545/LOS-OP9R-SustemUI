package com.android.systemui.communal.ui.compose;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class CommunalHubKt$$ExternalSyntheticLambda47 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Function3 f$0;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        Function3 function3 = this.f$0;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (i) {
            case 0:
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.ToolbarButton.<anonymous>.<anonymous> (CommunalHub.kt:1358)");
                    }
                    Arrangement arrangement = Arrangement.INSTANCE;
                    float f = ButtonDefaults.IconSpacing;
                    Alignment.Horizontal centerHorizontally = Alignment.Companion.getCenterHorizontally();
                    arrangement.getClass();
                    Arrangement.SpacedAligned spacedAlignedM97spacedByD5KLDUw = Arrangement.m97spacedByD5KLDUw(f, centerHorizontally);
                    Modifier.Companion companion = Modifier.Companion;
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spacedAlignedM97spacedByD5KLDUw, Alignment.Companion.CenterVertically, composer, 48);
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
                    Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyRowMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
                    if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                        AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
                    }
                    Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                    function3.invoke(RowScopeInstance.INSTANCE, composer, 6);
                    composer.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
            default:
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.ToolbarButton.<anonymous>.<anonymous> (CommunalHub.kt:1335)");
                    }
                    Arrangement arrangement2 = Arrangement.INSTANCE;
                    float f2 = ButtonDefaults.IconSpacing;
                    Alignment.Horizontal centerHorizontally2 = Alignment.Companion.getCenterHorizontally();
                    arrangement2.getClass();
                    Arrangement.SpacedAligned spacedAlignedM97spacedByD5KLDUw2 = Arrangement.m97spacedByD5KLDUw(f2, centerHorizontally2);
                    Modifier.Companion companion3 = Modifier.Companion;
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spacedAlignedM97spacedByD5KLDUw2, Alignment.Companion.CenterVertically, composer, 48);
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion3);
                    ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
                    Function0 constructor2 = companion4.getConstructor();
                    if (composer.getApplier() == null) {
                        ComposablesKt.invalidApplier();
                        throw null;
                    }
                    composer.startReusableNode();
                    if (composer.getInserting()) {
                        composer.createNode(constructor2);
                    } else {
                        composer.useNode();
                    }
                    Composer composerM326constructorimpl2 = Updater.m326constructorimpl(composer);
                    Function2 function2M2 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion4, composerM326constructorimpl2, measurePolicyRowMeasurePolicy2, composerM326constructorimpl2, currentCompositionLocalMap2);
                    if (composerM326constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                        AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode2, composerM326constructorimpl2, iHashCode2, function2M2);
                    }
                    Updater.m327setimpl(composerM326constructorimpl2, modifierMaterializeModifier2, companion4.getSetModifier());
                    function3.invoke(RowScopeInstance.INSTANCE, composer, 6);
                    composer.endNode();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                return Unit.INSTANCE;
        }
    }
}
