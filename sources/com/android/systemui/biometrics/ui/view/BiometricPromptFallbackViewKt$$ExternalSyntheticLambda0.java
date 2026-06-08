package com.android.systemui.biometrics.ui.view;

import android.content.Context;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SwitchKt$$ExternalSyntheticOutline0;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.tokens.FilledIconButtonTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.biometrics.shared.model.FallbackOptionModel;
import com.android.systemui.biometrics.ui.binder.Spaghetti;
import com.android.systemui.biometrics.ui.viewmodel.PromptFallbackViewModel;
import com.android.systemui.biometrics.ui.viewmodel.PromptViewModel;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BiometricPromptFallbackViewKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ ScrollState f$0;
    public /* synthetic */ PromptViewModel f$1;
    public /* synthetic */ MutableState f$10;
    public /* synthetic */ MutableState f$11;
    public /* synthetic */ MutableState f$12;
    public /* synthetic */ Spaghetti.Callback f$2;
    public /* synthetic */ Context f$3;
    public /* synthetic */ MutableState f$4;
    public /* synthetic */ MutableState f$5;
    public /* synthetic */ MutableState f$6;
    public /* synthetic */ MutableState f$7;
    public /* synthetic */ PromptFallbackViewModel f$8;
    public /* synthetic */ MutableState f$9;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object obj3;
        MutableState mutableState;
        boolean z;
        MutableState mutableState2;
        ScrollState scrollState = this.f$0;
        PromptViewModel promptViewModel = this.f$1;
        Spaghetti.Callback callback = this.f$2;
        Context context = this.f$3;
        MutableState mutableState3 = this.f$4;
        MutableState mutableState4 = this.f$5;
        MutableState mutableState5 = this.f$6;
        MutableState mutableState6 = this.f$7;
        PromptFallbackViewModel promptFallbackViewModel = this.f$8;
        MutableState mutableState7 = this.f$9;
        MutableState mutableState8 = this.f$10;
        MutableState mutableState9 = this.f$11;
        MutableState mutableState10 = this.f$12;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.biometrics.ui.view.BiometricPromptFallbackView.<anonymous> (BiometricPromptFallbackView.kt:97)");
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierM125paddingVpY3zN4 = PaddingKt.m125paddingVpY3zN4(companion, Dp.m739constructorimpl(24), Dp.m739constructorimpl(12));
            Arrangement arrangement = Arrangement.INSTANCE;
            Arrangement.Vertical top = arrangement.getTop();
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(top, companion2.getStart(), composer, 0);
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion3, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(PaddingKt.m126paddingVpY3zN4$default(companion, 0.0f, Dp.m739constructorimpl(8), 1, null), 0.0f, 1, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(arrangement.getStart(), Alignment.Companion.CenterVertically, composer, 48);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
            Function2 function2M2 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion3, composerM326constructorimpl2, measurePolicyRowMeasurePolicy, composerM326constructorimpl2, currentCompositionLocalMap2);
            if (composerM326constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode2, composerM326constructorimpl2, iHashCode2, function2M2);
            }
            Updater.m327setimpl(composerM326constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
            boolean zChangedInstance = composer.changedInstance(promptViewModel) | composer.changedInstance(callback);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.Companion.getEmpty()) {
                BiometricPromptFallbackViewKt$$ExternalSyntheticLambda2 biometricPromptFallbackViewKt$$ExternalSyntheticLambda2 = new BiometricPromptFallbackViewKt$$ExternalSyntheticLambda2(0);
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda2.f$0 = promptViewModel;
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda2.f$1 = callback;
                VarHandle.storeStoreFence();
                composer.updateRememberedValue(biometricPromptFallbackViewKt$$ExternalSyntheticLambda2);
                obj3 = biometricPromptFallbackViewKt$$ExternalSyntheticLambda2;
            } else {
                obj3 = objRememberedValue;
            }
            Function0 function0 = (Function0) obj3;
            IconButtonDefaults iconButtonDefaults = IconButtonDefaults.INSTANCE;
            long j = MaterialTheme.getColorScheme(composer).surfaceContainerHighest;
            long j2 = MaterialTheme.getColorScheme(composer).onSurfaceVariant;
            if ((12 & 1) != 0) {
                j = Color.Unspecified;
            }
            long j3 = j;
            long j4 = Color.Unspecified;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.IconButtonDefaults.filledIconButtonColors (IconButtonDefaults.kt:323)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composer.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            IconButtonColors iconButtonColors = colorScheme.defaultFilledIconButtonColorsCached;
            if (iconButtonColors == null) {
                long jFromToken = ColorSchemeKt.fromToken(colorScheme, FilledIconButtonTokens.ContainerColor);
                long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, FilledIconButtonTokens.Color);
                mutableState = mutableState4;
                long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, FilledIconButtonTokens.DisabledContainerColor);
                long jColor = ColorKt.Color(Color.m441getRedimpl(jFromToken3), Color.m440getGreenimpl(jFromToken3), Color.m438getBlueimpl(jFromToken3), FilledIconButtonTokens.DisabledContainerOpacity, Color.m439getColorSpaceimpl(jFromToken3));
                long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, FilledIconButtonTokens.DisabledColor);
                iconButtonColors = new IconButtonColors(jFromToken, jFromToken2, jColor, ColorKt.Color(Color.m441getRedimpl(jFromToken4), Color.m440getGreenimpl(jFromToken4), Color.m438getBlueimpl(jFromToken4), FilledIconButtonTokens.DisabledOpacity, Color.m439getColorSpaceimpl(jFromToken4)));
                colorScheme.defaultFilledIconButtonColorsCached = iconButtonColors;
            } else {
                mutableState = mutableState4;
            }
            IconButtonColors iconButtonColorsM264copyjRlVdoo = iconButtonColors.m264copyjRlVdoo(j3, j2, j4, j4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            IconButtonKt.FilledIconButton(1572864, 46, iconButtonColorsM264copyjRlVdoo, composer, null, null, function0, ComposableSingletons$BiometricPromptFallbackViewKt.lambda$1726352266, false);
            String strStringResource = StringResources_androidKt.stringResource(composer, R.string.biometric_dialog_fallback_title);
            long j5 = MaterialTheme.getColorScheme(composer).onSurface;
            TextStyle textStyle = MaterialTheme.getTypography(composer).titleLargeEmphasized;
            float f = 16;
            Modifier modifierM128paddingqDBjuR0$default = PaddingKt.m128paddingqDBjuR0$default(companion, Dp.m739constructorimpl(f), 0.0f, 0.0f, 0.0f, 14, null);
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.Companion.getEmpty()) {
                z = false;
                objRememberedValue2 = new BiometricPromptFallbackViewKt$$ExternalSyntheticLambda3(0);
                composer.updateRememberedValue(objRememberedValue2);
            } else {
                z = false;
            }
            TextKt.m310TextNvy7gAk(strStringResource, SemanticsModifierKt.semantics(modifierM128paddingqDBjuR0$default, z, (Function1) objRememberedValue2), j5, 0L, null, 0L, null, 0L, 0, false, 0, 0, textStyle, composer, 0, 0, 131064);
            composer.endNode();
            SpacerKt.Spacer(SizeKt.m131height3ABfNKs(companion, Dp.m739constructorimpl(f)), composer, 6);
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), scrollState, false, 14);
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.m96spacedBy0680j_4(Dp.m739constructorimpl(2)), companion2.getStart(), composer, 6);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierVerticalScroll$default);
            Function0 constructor3 = companion3.getConstructor();
            if (composer.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM326constructorimpl3 = Updater.m326constructorimpl(composer);
            Function2 function2M3 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion3, composerM326constructorimpl3, measurePolicyColumnMeasurePolicy2, composerM326constructorimpl3, currentCompositionLocalMap3);
            if (composerM326constructorimpl3.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl3.rememberedValue(), Integer.valueOf(iHashCode3))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode3, composerM326constructorimpl3, iHashCode3, function2M3);
            }
            Updater.m327setimpl(composerM326constructorimpl3, modifierMaterializeModifier3, companion3.getSetModifier());
            ArrayList arrayList = new ArrayList();
            if (((Boolean) mutableState3.getValue()).booleanValue()) {
                composer.startReplaceGroup(1115280515);
                BiometricPromptFallbackViewKt$$ExternalSyntheticLambda4 biometricPromptFallbackViewKt$$ExternalSyntheticLambda4 = new BiometricPromptFallbackViewKt$$ExternalSyntheticLambda4();
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda4.f$0 = promptViewModel;
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda4.f$1 = callback;
                mutableState2 = mutableState;
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda4.f$2 = mutableState2;
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda4.f$3 = mutableState5;
                VarHandle.storeStoreFence();
                arrayList.add(ComposableLambdaKt.rememberComposableLambda(1004012779, true, biometricPromptFallbackViewKt$$ExternalSyntheticLambda4, composer, 54));
            } else {
                mutableState2 = mutableState;
                composer.startReplaceGroup(207404106);
            }
            composer.endReplaceGroup();
            if (((Boolean) mutableState6.getValue()).booleanValue()) {
                composer.startReplaceGroup(1115302775);
                BiometricPromptFallbackViewKt$$ExternalSyntheticLambda5 biometricPromptFallbackViewKt$$ExternalSyntheticLambda5 = new BiometricPromptFallbackViewKt$$ExternalSyntheticLambda5();
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda5.f$0 = promptFallbackViewModel;
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda5.f$1 = context;
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda5.f$2 = callback;
                VarHandle.storeStoreFence();
                arrayList.add(ComposableLambdaKt.rememberComposableLambda(-64046316, true, biometricPromptFallbackViewKt$$ExternalSyntheticLambda5, composer, 54));
            } else {
                composer.startReplaceGroup(207404106);
            }
            composer.endReplaceGroup();
            composer.startReplaceGroup(1115322641);
            int i = 0;
            for (FallbackOptionModel fallbackOptionModel : (List) mutableState7.getValue()) {
                BiometricPromptFallbackViewKt$$ExternalSyntheticLambda6 biometricPromptFallbackViewKt$$ExternalSyntheticLambda6 = new BiometricPromptFallbackViewKt$$ExternalSyntheticLambda6();
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda6.f$0 = fallbackOptionModel;
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda6.f$1 = callback;
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda6.f$2 = i;
                VarHandle.storeStoreFence();
                arrayList.add(ComposableLambdaKt.rememberComposableLambda(1591963961, true, biometricPromptFallbackViewKt$$ExternalSyntheticLambda6, composer, 54));
                i++;
            }
            composer.endReplaceGroup();
            if (((Boolean) mutableState6.getValue()).booleanValue()) {
                composer.startReplaceGroup(1115340458);
                BiometricPromptFallbackViewKt$$ExternalSyntheticLambda7 biometricPromptFallbackViewKt$$ExternalSyntheticLambda7 = new BiometricPromptFallbackViewKt$$ExternalSyntheticLambda7();
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda7.f$0 = promptViewModel;
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda7.f$1 = callback;
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda7.f$2 = mutableState2;
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda7.f$3 = mutableState5;
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda7.f$4 = mutableState8;
                biometricPromptFallbackViewKt$$ExternalSyntheticLambda7.f$5 = mutableState9;
                VarHandle.storeStoreFence();
                arrayList.add(ComposableLambdaKt.rememberComposableLambda(942634931, true, biometricPromptFallbackViewKt$$ExternalSyntheticLambda7, composer, 54));
            } else {
                composer.startReplaceGroup(207404106);
            }
            composer.endReplaceGroup();
            int size = arrayList.size();
            composer.startReplaceGroup(1115364068);
            int size2 = arrayList.size();
            int i2 = 0;
            int i3 = 0;
            while (i2 < size2) {
                Object obj4 = arrayList.get(i2);
                i2++;
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                ((Function4) obj4).invoke(Integer.valueOf(i3), Integer.valueOf(size), composer, 0);
                i3 = i4;
            }
            composer.endReplaceGroup();
            if (((Boolean) mutableState6.getValue()).booleanValue() && ((Boolean) mutableState10.getValue()).booleanValue()) {
                composer.startReplaceGroup(216685692);
                BiometricPromptFallbackViewKt.IdentityCheckFooter(callback, context, composer, 0);
            } else {
                composer.startReplaceGroup(207404106);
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
