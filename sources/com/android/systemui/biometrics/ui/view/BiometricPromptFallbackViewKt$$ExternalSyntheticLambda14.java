package com.android.systemui.biometrics.ui.view;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SwitchKt$$ExternalSyntheticOutline0;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BiometricPromptFallbackViewKt$$ExternalSyntheticLambda14 implements Function2 {
    public /* synthetic */ ImageVector f$0;
    public /* synthetic */ String f$1;
    public /* synthetic */ Integer f$2;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ImageVector imageVector = this.f$0;
        String str = this.f$1;
        Integer num = this.f$2;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.biometrics.ui.view.OptionItem.<anonymous> (BiometricPromptFallbackView.kt:267)");
            }
            Modifier.Companion companion = Modifier.Companion;
            float f = 16;
            Modifier modifierM125paddingVpY3zN4 = PaddingKt.m125paddingVpY3zN4(companion, Dp.m739constructorimpl(f), Dp.m739constructorimpl(f));
            Alignment.Companion companion2 = Alignment.Companion;
            companion2.getClass();
            Arrangement arrangement = Arrangement.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), Alignment.Companion.CenterVertically, composer, 48);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM125paddingVpY3zN4);
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            Function0 constructor = companion3.getConstructor();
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion3, composerM326constructorimpl, measurePolicyRowMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
            IconKt.m270Iconww6aTOc(imageVector, (String) null, SizeKt.m139size3ABfNKs(companion, Dp.m739constructorimpl(24)), MaterialTheme.getColorScheme(composer).onSurfaceVariant, composer, 432, 0);
            SpacerKt.Spacer(SizeKt.m144width3ABfNKs(companion, Dp.m739constructorimpl(f)), composer, 6);
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(arrangement.getTop(), companion2.getStart(), composer, 0);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0 constructor2 = companion3.getConstructor();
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
            Function2 function2M2 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion3, composerM326constructorimpl2, measurePolicyColumnMeasurePolicy, composerM326constructorimpl2, currentCompositionLocalMap2);
            if (composerM326constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode2, composerM326constructorimpl2, iHashCode2, function2M2);
            }
            Updater.m327setimpl(composerM326constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
            TextKt.m310TextNvy7gAk(str, null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, MaterialTheme.getTypography(composer).titleMedium, composer, 0, 0, 131070);
            if (num != null) {
                composer.startReplaceGroup(1755641300);
                TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composer, num.intValue()), null, 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, MaterialTheme.getTypography(composer).bodyLarge, composer, 0, 0, 131070);
            } else {
                composer.startReplaceGroup(1743550804);
            }
            composer.endReplaceGroup();
            if (SwitchKt$$ExternalSyntheticOutline0.m(composer)) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
