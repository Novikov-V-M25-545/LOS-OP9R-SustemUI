package com.android.systemui.statusbar.phone;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.UnionInsets;
import androidx.compose.foundation.layout.WindowInsetsHolder;
import androidx.compose.material3.TooltipKt$$ExternalSyntheticOutline0;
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
import androidx.compose.ui.unit.Density;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SystemUIDialogFactoryExtKt$$ExternalSyntheticLambda5 implements Function2 {
    public /* synthetic */ boolean f$0;
    public /* synthetic */ Function3 f$1;
    public /* synthetic */ SystemUIDialog f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean z = this.f$0;
        Function3 function3 = this.f$1;
        SystemUIDialog systemUIDialog = this.f$2;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.statusbar.phone.createBottomSheet.<anonymous>.<anonymous>.<anonymous> (SystemUIDialogFactoryExt.kt:193)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Density density = (Density) TooltipKt$$ExternalSyntheticOutline0.m(composer, -808974038);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.foundation.layout.<get-safeDrawing> (WindowInsets.android.kt:205)");
            }
            WindowInsetsHolder.Companion companion2 = WindowInsetsHolder.Companion;
            UnionInsets unionInsets = WindowInsetsHolder.Companion.current(composer).safeDrawing;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            float fMo55toDpu2uoSUM = density.mo55toDpu2uoSUM(unionInsets.getBottom(density));
            composer.endReplaceGroup();
            Modifier modifierM128paddingqDBjuR0$default = PaddingKt.m128paddingqDBjuR0$default(companion, 0.0f, 0.0f, 0.0f, fMo55toDpu2uoSUM, 7, null);
            Alignment.Companion companion3 = Alignment.Companion;
            companion3.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM128paddingqDBjuR0$default);
            ComposeUiNode.Companion companion4 = ComposeUiNode.Companion;
            Function0 constructor = companion4.getConstructor();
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion4, composerM326constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion4.getSetModifier());
            if (z) {
                composer.startReplaceGroup(-459657577);
                Modifier modifierWrapContentWidth$default = SizeKt.wrapContentWidth$default(companion, companion3.getCenterHorizontally(), false, 2, null);
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), companion3.getCenterHorizontally(), composer, 48);
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierWrapContentWidth$default);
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
                Function2 function2M2 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion4, composerM326constructorimpl2, measurePolicyColumnMeasurePolicy, composerM326constructorimpl2, currentCompositionLocalMap2);
                if (composerM326constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                    AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode2, composerM326constructorimpl2, iHashCode2, function2M2);
                }
                Updater.m327setimpl(composerM326constructorimpl2, modifierMaterializeModifier2, companion4.getSetModifier());
                SystemUIDialogFactoryExtKt.DragHandle(systemUIDialog, composer, 0);
                function3.invoke(systemUIDialog, composer, 0);
                composer.endNode();
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-459267907);
                function3.invoke(systemUIDialog, composer, 0);
                composer.endReplaceGroup();
            }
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
