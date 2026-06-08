package com.android.systemui.notifications.ui.composable.row;

import android.graphics.drawable.Drawable;
import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.GraphicsLayerModifierKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.ContentScope;
import com.android.compose.ui.graphics.painter.DrawablePainterKt;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BundleHeaderKt {
    public static final void Background(Drawable drawable, Modifier modifier, Composer composer, int i) {
        Modifier modifier2;
        Composer composerStartRestartGroup = composer.startRestartGroup(2088588540);
        int i2 = (composerStartRestartGroup.changedInstance(drawable) ? 4 : 2) | i | (composerStartRestartGroup.changed(modifier) ? 32 : 16);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.notifications.ui.composable.row.Background (BundleHeader.kt:168)");
            }
            if (drawable != null) {
                composerStartRestartGroup.startReplaceGroup(-49896212);
                Painter painterRememberDrawablePainter = DrawablePainterKt.rememberDrawablePainter(drawable, composerStartRestartGroup);
                ContentScale.Companion.getClass();
                modifier2 = modifier;
                ImageKt.Image(painterRememberDrawablePainter, null, modifier2, null, ContentScale.Companion.Crop, 0.0f, null, composerStartRestartGroup, ((i2 << 3) & 896) | 24624, 104);
            } else {
                modifier2 = modifier;
                composerStartRestartGroup.startReplaceGroup(-57504666);
            }
            composerStartRestartGroup.endReplaceGroup();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            modifier2 = modifier;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BundleHeaderKt$$ExternalSyntheticLambda4 bundleHeaderKt$$ExternalSyntheticLambda4 = new BundleHeaderKt$$ExternalSyntheticLambda4(2);
            bundleHeaderKt$$ExternalSyntheticLambda4.f$0 = drawable;
            bundleHeaderKt$$ExternalSyntheticLambda4.f$1 = modifier2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bundleHeaderKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void BundleHeader(com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel r16, androidx.compose.ui.Modifier r17, androidx.compose.runtime.Composer r18, int r19) {
        /*
            Method dump skipped, instruction units count: 438
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.row.BundleHeaderKt.BundleHeader(com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x025e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void BundleHeaderContent(com.android.compose.animation.scene.ContentScope r33, com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel r34, boolean r35, androidx.compose.ui.Modifier r36, androidx.compose.runtime.Composer r37, int r38) {
        /*
            Method dump skipped, instruction units count: 693
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.row.BundleHeaderKt.BundleHeaderContent(com.android.compose.animation.scene.ContentScope, com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderViewModel, boolean, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    public static final void BundlePreviewIcons(ContentScope contentScope, List list, Modifier modifier, Composer composer, int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1862217727);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(contentScope) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.notifications.ui.composable.row.BundlePreviewIcons (BundleHeader.kt:242)");
            }
            if (list.isEmpty()) {
                throw new IllegalStateException("Check failed.");
            }
            float fM739constructorimpl = Dp.m739constructorimpl(24);
            float fM739constructorimpl2 = Dp.m739constructorimpl((float) 1.25d);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new BundleHeaderKt$$ExternalSyntheticLambda0(8);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierGraphicsLayer = GraphicsLayerModifierKt.graphicsLayer(modifier, (Function1) objRememberedValue);
            BundleHeaderKt$$ExternalSyntheticLambda19 bundleHeaderKt$$ExternalSyntheticLambda19 = new BundleHeaderKt$$ExternalSyntheticLambda19();
            bundleHeaderKt$$ExternalSyntheticLambda19.f$0 = list;
            bundleHeaderKt$$ExternalSyntheticLambda19.f$1 = contentScope;
            bundleHeaderKt$$ExternalSyntheticLambda19.f$2 = fM739constructorimpl;
            bundleHeaderKt$$ExternalSyntheticLambda19.f$3 = fM739constructorimpl2;
            VarHandle.storeStoreFence();
            HalfOverlappingReversedRow(modifierGraphicsLayer, ComposableLambdaKt.rememberComposableLambda(-1908287841, true, bundleHeaderKt$$ExternalSyntheticLambda19, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BundleHeaderKt$$ExternalSyntheticLambda20 bundleHeaderKt$$ExternalSyntheticLambda20 = new BundleHeaderKt$$ExternalSyntheticLambda20();
            bundleHeaderKt$$ExternalSyntheticLambda20.f$0 = contentScope;
            bundleHeaderKt$$ExternalSyntheticLambda20.f$1 = list;
            bundleHeaderKt$$ExternalSyntheticLambda20.f$2 = modifier;
            bundleHeaderKt$$ExternalSyntheticLambda20.f$3 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bundleHeaderKt$$ExternalSyntheticLambda20);
        }
    }

    public static final void HalfOverlappingReversedRow(Modifier modifier, Function2 function2, Composer composer, int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(133304471);
        int i2 = i | (composerStartRestartGroup.changed(modifier) ? 4 : 2);
        if (composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.notifications.ui.composable.row.HalfOverlappingReversedRow (BundleHeader.kt:315)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = BundleHeaderKt$HalfOverlappingReversedRow$1$1.INSTANCE;
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MeasurePolicy measurePolicy = (MeasurePolicy) objRememberedValue;
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifier);
            ComposeUiNode.Companion companion = ComposeUiNode.Companion;
            Function0 constructor = companion.getConstructor();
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            if (AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2$$ExternalSyntheticOutline0.m(function2, composerStartRestartGroup, FlowLayoutKt$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, modifierMaterializeModifier, 6))) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            BundleHeaderKt$$ExternalSyntheticLambda4 bundleHeaderKt$$ExternalSyntheticLambda4 = new BundleHeaderKt$$ExternalSyntheticLambda4(1);
            bundleHeaderKt$$ExternalSyntheticLambda4.f$1 = modifier;
            bundleHeaderKt$$ExternalSyntheticLambda4.f$0 = function2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(bundleHeaderKt$$ExternalSyntheticLambda4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    /* JADX INFO: renamed from: PreviewIcon-6a0pyJM, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m2339PreviewIcon6a0pyJM(android.graphics.drawable.Drawable r11, androidx.compose.ui.Modifier r12, float r13, androidx.compose.runtime.Composer r14, int r15) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.notifications.ui.composable.row.BundleHeaderKt.m2339PreviewIcon6a0pyJM(android.graphics.drawable.Drawable, androidx.compose.ui.Modifier, float, androidx.compose.runtime.Composer, int):void");
    }
}
