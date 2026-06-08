package com.android.systemui.screencapture.record.smallscreen.ui.compose;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SnackbarData;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.bouncer.ui.composable.ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.screencapture.common.ui.compose.LoadIconKt;
import com.android.systemui.screencapture.common.ui.compose.LoadingIconKt;
import com.android.systemui.screencapture.common.ui.viewmodel.DrawableLoaderViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class PostRecordSnackbarKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    public static final void PostRecordSnackbar(DrawableLoaderViewModel drawableLoaderViewModel, SnackbarData snackbarData, Modifier modifier, Composer composer, int i) {
        int i2;
        ?? r1;
        Modifier modifier2;
        Modifier.Companion companion;
        boolean z;
        SnackbarVisualsWithIcon snackbarVisualsWithIcon;
        int i3;
        boolean z2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1018917272);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(drawableLoaderViewModel) : composerStartRestartGroup.changedInstance(drawableLoaderViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(snackbarData) ? 32 : 16;
        }
        int i4 = i2 | 384;
        if (composerStartRestartGroup.shouldExecute((i4 & 147) != 146, i4 & 1)) {
            Modifier.Companion companion2 = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.screencapture.record.smallscreen.ui.compose.PostRecordSnackbar (PostRecordSnackbar.kt:55)");
            }
            SnackbarVisualsWithIcon snackbarVisualsWithIcon2 = ((SnackbarHostState.SnackbarDataImpl) snackbarData).visuals;
            if (snackbarVisualsWithIcon2 == null) {
                snackbarVisualsWithIcon2 = null;
            }
            if (snackbarVisualsWithIcon2 == null) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    PostRecordSnackbarKt$$ExternalSyntheticLambda0 postRecordSnackbarKt$$ExternalSyntheticLambda0 = new PostRecordSnackbarKt$$ExternalSyntheticLambda0(0);
                    postRecordSnackbarKt$$ExternalSyntheticLambda0.f$0 = drawableLoaderViewModel;
                    postRecordSnackbarKt$$ExternalSyntheticLambda0.f$1 = snackbarData;
                    postRecordSnackbarKt$$ExternalSyntheticLambda0.f$2 = companion2;
                    postRecordSnackbarKt$$ExternalSyntheticLambda0.f$3 = i;
                    VarHandle.storeStoreFence();
                    scopeUpdateScopeEndRestartGroup.updateScope(postRecordSnackbarKt$$ExternalSyntheticLambda0);
                    return;
                }
                return;
            }
            Arrangement.SpacedAligned spacedAlignedM = ComposableSingletons$PinInputDisplayKt$$ExternalSyntheticOutline0.m(10, Arrangement.INSTANCE);
            Alignment.Companion.getClass();
            Modifier modifierM131height3ABfNKs = SizeKt.m131height3ABfNKs(PaddingKt.m128paddingqDBjuR0$default(BackgroundKt.m32backgroundbw27NRU(companion2, MaterialTheme.getColorScheme(composerStartRestartGroup).inverseSurface, RoundedCornerShapeKt.RoundedCornerShape(50)), Dp.m739constructorimpl(12), 0.0f, Dp.m739constructorimpl(20), 0.0f, 10, null), Dp.m739constructorimpl(48));
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spacedAlignedM, Alignment.Companion.CenterVertically, composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM131height3ABfNKs);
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion3, composerM326constructorimpl, measurePolicyRowMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion3.getSetModifier());
            Modifier modifierM139size3ABfNKs = SizeKt.m139size3ABfNKs(BackgroundKt.m32backgroundbw27NRU(companion2, MaterialTheme.getColorScheme(composerStartRestartGroup).inverseOnSurface, RoundedCornerShapeKt.CircleShape), Dp.m739constructorimpl(24));
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM139size3ABfNKs);
            Function0 constructor2 = companion3.getConstructor();
            if (composerStartRestartGroup.getApplier() == null) {
                ComposablesKt.invalidApplier();
                throw null;
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM326constructorimpl2 = Updater.m326constructorimpl(composerStartRestartGroup);
            Function2 function2M2 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion3, composerM326constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl2, currentCompositionLocalMap2);
            if (composerM326constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl2.rememberedValue(), Integer.valueOf(iHashCode2))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode2, composerM326constructorimpl2, iHashCode2, function2M2);
            }
            Updater.m327setimpl(composerM326constructorimpl2, modifierMaterializeModifier2, companion3.getSetModifier());
            LoadingIconKt.m2543LoadingIconFNF3uiM((Icon.Loaded) LoadIconKt.loadIcon(drawableLoaderViewModel, snackbarVisualsWithIcon2.iconRes, null, composerStartRestartGroup, (i4 & 14) | 384).getValue(), SizeKt.m139size3ABfNKs(companion2, Dp.m739constructorimpl(16)), MaterialTheme.getColorScheme(composerStartRestartGroup).inverseSurface, composerStartRestartGroup, 0, 0);
            composerStartRestartGroup.endNode();
            TextKt.m310TextNvy7gAk(snackbarVisualsWithIcon2.message, null, MaterialTheme.getColorScheme(composerStartRestartGroup).inverseOnSurface, 0L, null, 0L, null, 0L, 0, false, 0, 0, MaterialTheme.getTypography(composerStartRestartGroup).bodyMedium, composerStartRestartGroup, 0, 0, 131066);
            composerStartRestartGroup = composerStartRestartGroup;
            if (snackbarVisualsWithIcon2.actionLabel != null) {
                composerStartRestartGroup.startReplaceGroup(-266494364);
                boolean z3 = (i4 & 112) == 32;
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z3 || objRememberedValue == Composer.Companion.getEmpty()) {
                    snackbarVisualsWithIcon = snackbarVisualsWithIcon2;
                    i3 = 54;
                    companion = companion2;
                    z2 = true;
                    objRememberedValue = new PostRecordSnackbarKt$PostRecordSnackbar$1$2$1(0, snackbarData, SnackbarData.class, "performAction", "performAction()V", 0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    companion = companion2;
                    i3 = 54;
                    snackbarVisualsWithIcon = snackbarVisualsWithIcon2;
                    z2 = true;
                }
                PostRecordSnackbarKt$$ExternalSyntheticLambda1 postRecordSnackbarKt$$ExternalSyntheticLambda1 = new PostRecordSnackbarKt$$ExternalSyntheticLambda1();
                postRecordSnackbarKt$$ExternalSyntheticLambda1.f$0 = snackbarVisualsWithIcon;
                VarHandle.storeStoreFence();
                z = z2;
                ButtonKt.TextButton((Function0) ((FunctionReference) objRememberedValue), null, false, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-99702236, z2, postRecordSnackbarKt$$ExternalSyntheticLambda1, composerStartRestartGroup, i3), composerStartRestartGroup, 805306368, 510);
                composerStartRestartGroup = composerStartRestartGroup;
            } else {
                companion = companion2;
                z = true;
                composerStartRestartGroup.startReplaceGroup(-270029418);
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = companion;
            r1 = z;
        } else {
            r1 = 1;
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup2 = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup2 != null) {
            PostRecordSnackbarKt$$ExternalSyntheticLambda0 postRecordSnackbarKt$$ExternalSyntheticLambda02 = new PostRecordSnackbarKt$$ExternalSyntheticLambda0(r1);
            postRecordSnackbarKt$$ExternalSyntheticLambda02.f$0 = drawableLoaderViewModel;
            postRecordSnackbarKt$$ExternalSyntheticLambda02.f$1 = snackbarData;
            postRecordSnackbarKt$$ExternalSyntheticLambda02.f$2 = modifier2;
            postRecordSnackbarKt$$ExternalSyntheticLambda02.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup2.updateScope(postRecordSnackbarKt$$ExternalSyntheticLambda02);
        }
    }
}
