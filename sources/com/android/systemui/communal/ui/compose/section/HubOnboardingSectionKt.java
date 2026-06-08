package com.android.systemui.communal.ui.compose.section;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.outlined.ChargingStationKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.Typography;
import androidx.compose.material3.TypographyKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.graphics.vector.PathBuilder;
import androidx.compose.ui.graphics.vector.VectorKt;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.res.StringResources_androidKt;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.unit.Dp;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class HubOnboardingSectionKt {
    /* JADX WARN: Removed duplicated region for block: B:32:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void HubOnboardingBottomSheet(com.android.systemui.statusbar.phone.SystemUIDialogFactory r8, kotlin.jvm.functions.Function0 r9, androidx.compose.runtime.Composer r10, int r11) {
        /*
            r0 = -1353420450(0xffffffffaf54715e, float:-1.9321564E-10)
            androidx.compose.runtime.Composer r10 = r10.startRestartGroup(r0)
            boolean r0 = r10.changedInstance(r8)
            if (r0 == 0) goto L10
            r0 = 32
            goto L12
        L10:
            r0 = 16
        L12:
            r11 = r11 | r0
            boolean r0 = r10.changedInstance(r9)
            r1 = 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L1d
            r0 = r1
            goto L1f
        L1d:
            r0 = 128(0x80, float:1.8E-43)
        L1f:
            r11 = r11 | r0
            r0 = r11 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            r3 = 0
            r4 = 1
            if (r0 == r2) goto L2a
            r0 = r4
            goto L2b
        L2a:
            r0 = r3
        L2b:
            r2 = r11 & 1
            boolean r0 = r10.shouldExecute(r0, r2)
            if (r0 == 0) goto La4
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L3e
            java.lang.String r0 = "com.android.systemui.communal.ui.compose.section.HubOnboardingBottomSheet (HubOnboardingSection.kt:98)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r0)
        L3e:
            java.lang.Object r0 = r10.rememberedValue()
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r5 = r2.getEmpty()
            if (r0 != r5) goto L52
            r0 = 0
            androidx.compose.runtime.ParcelableSnapshotMutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r0)
            r10.updateRememberedValue(r0)
        L52:
            androidx.compose.runtime.MutableState r0 = (androidx.compose.runtime.MutableState) r0
            java.lang.Object r5 = r10.rememberedValue()
            java.lang.Object r6 = r2.getEmpty()
            if (r5 != r6) goto L67
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            androidx.compose.runtime.ParcelableSnapshotMutableState r5 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf$default(r5)
            r10.updateRememberedValue(r5)
        L67:
            androidx.compose.runtime.MutableState r5 = (androidx.compose.runtime.MutableState) r5
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            boolean r7 = r10.changedInstance(r8)
            r11 = r11 & 896(0x380, float:1.256E-42)
            if (r11 != r1) goto L74
            r3 = r4
        L74:
            r11 = r7 | r3
            java.lang.Object r1 = r10.rememberedValue()
            if (r11 != 0) goto L82
            java.lang.Object r11 = r2.getEmpty()
            if (r1 != r11) goto L95
        L82:
            com.android.systemui.communal.ui.compose.section.HubOnboardingSectionKt$$ExternalSyntheticLambda0 r1 = new com.android.systemui.communal.ui.compose.section.HubOnboardingSectionKt$$ExternalSyntheticLambda0
            r1.<init>()
            r1.f$1 = r8
            r1.f$2 = r0
            r1.f$3 = r9
            r1.f$4 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateRememberedValue(r1)
        L95:
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            androidx.compose.runtime.EffectsKt.DisposableEffect(r6, r1, r10)
            boolean r11 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r11 == 0) goto La7
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto La7
        La4:
            r10.skipToGroupEnd()
        La7:
            androidx.compose.runtime.ScopeUpdateScope r10 = r10.endRestartGroup()
            if (r10 == 0) goto Lbc
            com.android.systemui.communal.ui.compose.section.HubOnboardingSectionKt$$ExternalSyntheticLambda1 r11 = new com.android.systemui.communal.ui.compose.section.HubOnboardingSectionKt$$ExternalSyntheticLambda1
            r11.<init>()
            r11.f$1 = r8
            r11.f$2 = r9
            java.lang.invoke.VarHandle.storeStoreFence()
            r10.updateScope(r11)
        Lbc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.ui.compose.section.HubOnboardingSectionKt.HubOnboardingBottomSheet(com.android.systemui.statusbar.phone.SystemUIDialogFactory, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }

    public static final void HubOnboardingBottomSheetContent(Function0 function0, Composer composer, int i) {
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-242266728);
        if (composerStartRestartGroup.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.communal.ui.compose.section.HubOnboardingBottomSheetContent (HubOnboardingSection.kt:136)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
            }
            ColorScheme colorScheme = (ColorScheme) composerStartRestartGroup.consume(ColorSchemeKt.LocalColorScheme);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            Modifier.Companion companion = Modifier.Companion;
            Modifier modifierM124padding3ABfNKs = PaddingKt.m124padding3ABfNKs(SizeKt.fillMaxWidth$default(companion, 0.0f, 1, null), Dp.m739constructorimpl(48));
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Alignment.Companion companion2 = Alignment.Companion;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, companion2.getCenterHorizontally(), composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM124padding3ABfNKs);
            ComposeUiNode.Companion companion3 = ComposeUiNode.Companion;
            Function0 constructor = companion3.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl = Updater.m326constructorimpl(composerStartRestartGroup);
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion3, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
            ImageVector imageVectorBuild = ChargingStationKt._chargingStation;
            if (imageVectorBuild == null) {
                ImageVector.Builder builder = new ImageVector.Builder("Outlined.ChargingStation", Dp.m739constructorimpl(24.0f), Dp.m739constructorimpl(24.0f), 24.0f, 24.0f, 0L, 0, false, 96);
                EmptyList emptyList = VectorKt.EmptyPath;
                SolidColor solidColor = new SolidColor(Color.Black);
                PathBuilder pathBuilder = new PathBuilder();
                pathBuilder.moveTo(14.5f, 11.0f);
                pathBuilder.lineToRelative(-3.0f, 6.0f);
                pathBuilder.verticalLineToRelative(-4.0f);
                pathBuilder.horizontalLineToRelative(-2.0f);
                pathBuilder.lineToRelative(3.0f, -6.0f);
                pathBuilder.verticalLineToRelative(4.0f);
                pathBuilder.horizontalLineTo(14.5f);
                pathBuilder.close();
                pathBuilder.moveTo(17.0f, 3.0f);
                pathBuilder.horizontalLineTo(7.0f);
                pathBuilder.verticalLineToRelative(1.0f);
                pathBuilder.horizontalLineToRelative(10.0f);
                pathBuilder.verticalLineTo(3.0f);
                pathBuilder.moveTo(17.0f, 20.0f);
                pathBuilder.horizontalLineTo(7.0f);
                pathBuilder.verticalLineToRelative(1.0f);
                pathBuilder.horizontalLineToRelative(10.0f);
                pathBuilder.verticalLineTo(20.0f);
                pathBuilder.moveTo(17.0f, 1.0f);
                pathBuilder.curveToRelative(1.1f, 0.0f, 2.0f, 0.9f, 2.0f, 2.0f);
                pathBuilder.verticalLineToRelative(18.0f);
                pathBuilder.curveToRelative(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
                pathBuilder.horizontalLineTo(7.0f);
                pathBuilder.curveToRelative(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
                pathBuilder.verticalLineTo(3.0f);
                pathBuilder.curveToRelative(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
                pathBuilder.horizontalLineTo(17.0f);
                pathBuilder.lineTo(17.0f, 1.0f);
                pathBuilder.close();
                pathBuilder.moveTo(7.0f, 18.0f);
                pathBuilder.horizontalLineToRelative(10.0f);
                pathBuilder.verticalLineTo(6.0f);
                pathBuilder.horizontalLineTo(7.0f);
                pathBuilder.verticalLineTo(18.0f);
                pathBuilder.lineTo(7.0f, 18.0f);
                pathBuilder.close();
                builder.m514addPathoIyEayM(pathBuilder._nodes, 0, "", solidColor, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f);
                imageVectorBuild = builder.build();
                ChargingStationKt._chargingStation = imageVectorBuild;
            }
            float f = 32;
            IconKt.m270Iconww6aTOc(imageVectorBuild, (String) null, SizeKt.m139size3ABfNKs(companion, Dp.m739constructorimpl(f)), 0L, composerStartRestartGroup, 432, 8);
            SpacerKt.Spacer(SizeKt.m131height3ABfNKs(companion, Dp.m739constructorimpl(16)), composerStartRestartGroup, 6);
            String strStringResource = StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.hub_onboarding_bottom_sheet_title);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextKt.m310TextNvy7gAk(strStringResource, null, 0L, 0L, null, 0L, TextAlign.m712boximpl(3), 0L, 0, false, 0, 0, typography.headlineMedium, composerStartRestartGroup, 0, 0, 130046);
            SpacerKt.Spacer(SizeKt.m131height3ABfNKs(companion, Dp.m739constructorimpl(f)), composerStartRestartGroup, 6);
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.hub_onboarding_bg, composerStartRestartGroup, 0), null, null, null, null, 0.0f, null, composerStartRestartGroup, 48, 124);
            SpacerKt.Spacer(SizeKt.m131height3ABfNKs(companion, Dp.m739constructorimpl(f)), composerStartRestartGroup, 6);
            composer2 = composerStartRestartGroup;
            TextKt.m310TextNvy7gAk(StringResources_androidKt.stringResource(composerStartRestartGroup, R.string.hub_onboarding_bottom_sheet_text), SizeKt.m144width3ABfNKs(companion, Dp.m739constructorimpl(300)), 0L, 0L, null, 0L, TextAlign.m712boximpl(3), 0L, 0, false, 0, 0, null, composer2, 48, 0, 261116);
            SpacerKt.Spacer(SizeKt.m131height3ABfNKs(companion, Dp.m739constructorimpl(f)), composer2, 6);
            Alignment.Horizontal end = companion2.getEnd();
            HorizontalAlignElement horizontalAlignElement = new HorizontalAlignElement();
            horizontalAlignElement.horizontal = end;
            VarHandle.storeStoreFence();
            float f2 = ButtonDefaults.SmallStartPadding;
            ButtonKt.Button(function0, horizontalAlignElement, false, null, ButtonDefaults.m249buttonColorsro_MJ88(colorScheme.primary, colorScheme.onPrimary, composer2, 12), null, null, null, ComposableSingletons$HubOnboardingSectionKt.f22lambda$450580366, composer2, 805306374, 492);
            composer2.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            HubOnboardingSectionKt$$ExternalSyntheticLambda4 hubOnboardingSectionKt$$ExternalSyntheticLambda4 = new HubOnboardingSectionKt$$ExternalSyntheticLambda4();
            hubOnboardingSectionKt$$ExternalSyntheticLambda4.f$0 = function0;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(hubOnboardingSectionKt$$ExternalSyntheticLambda4);
        }
    }
}
