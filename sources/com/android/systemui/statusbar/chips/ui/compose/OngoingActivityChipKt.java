package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PrimitiveResources_androidKt;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class OngoingActivityChipKt {
    /* JADX INFO: renamed from: ChipBody-942rkJo, reason: not valid java name */
    public static final void m2570ChipBody942rkJo(OngoingActivityChipModel.Active active, NotificationIconContainerViewBinder.IconViewStore iconViewStore, float f, Modifier modifier, Composer composer, int i) {
        NotificationIconContainerViewBinder.IconViewStore iconViewStore2;
        float fM739constructorimpl;
        OngoingActivityChipModel.ChipIcon chipIcon = active.icon;
        Composer composerStartRestartGroup = composer.startRestartGroup(-973474601);
        int i2 = (composerStartRestartGroup.changedInstance(active) ? 4 : 2) | i | (composerStartRestartGroup.changed(iconViewStore) ? 32 : 16) | (composerStartRestartGroup.changed(f) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128) | 3072;
        if (composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            modifier = Modifier.Companion;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("com.android.systemui.statusbar.chips.ui.compose.ChipBody (OngoingActivityChip.kt:168)");
            }
            Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
            Alignment.Companion.getClass();
            Modifier modifierM145widthInVpY3zN4$default = SizeKt.m145widthInVpY3zN4$default(SizeKt.m133heightInVpY3zN4$default(modifier, PrimitiveResources_androidKt.dimensionResource(R.dimen.ongoing_appops_chip_height, composerStartRestartGroup, 0), 0.0f, 2, null), f, 0.0f, 2);
            if (chipIcon == null || !chipIcon.hasEmbeddedPadding) {
                composerStartRestartGroup.startReplaceGroup(-1161502225);
                composerStartRestartGroup.endReplaceGroup();
                fM739constructorimpl = Dp.m739constructorimpl(6);
            } else {
                composerStartRestartGroup.startReplaceGroup(-1161707042);
                fM739constructorimpl = PrimitiveResources_androidKt.dimensionResource(R.dimen.ongoing_activity_chip_side_padding_for_embedded_padding_icon, composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            }
            Modifier modifierM126paddingVpY3zN4$default = PaddingKt.m126paddingVpY3zN4$default(modifierM145widthInVpY3zN4$default, fM739constructorimpl, 0.0f, 2, null);
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(center, Alignment.Companion.CenterVertically, composerStartRestartGroup, 54);
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM126paddingVpY3zN4$default);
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyRowMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
            if (chipIcon == null) {
                composerStartRestartGroup.startReplaceGroup(-2014467004);
                composerStartRestartGroup.endReplaceGroup();
                iconViewStore2 = iconViewStore;
            } else {
                composerStartRestartGroup.startReplaceGroup(-2014467003);
                iconViewStore2 = iconViewStore;
                ChipIcon(chipIcon, iconViewStore2, active.colors, null, composerStartRestartGroup, i2 & 112);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (active.content instanceof OngoingActivityChipModel.Content.IconOnly) {
                composerStartRestartGroup.startReplaceGroup(-2022750513);
            } else {
                composerStartRestartGroup.startReplaceGroup(-2014247461);
                ChipContentKt.ChipContent(active.content, active.icon, active.colors, SysuiTestTagKt.sysuiResTag(modifier, "ongoing_activity_chip_content"), composerStartRestartGroup, 3072);
                composerStartRestartGroup = composerStartRestartGroup;
            }
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.startReplaceGroup(-2013959968);
            composerStartRestartGroup.endReplaceGroup();
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            iconViewStore2 = iconViewStore;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            OngoingActivityChipKt$$ExternalSyntheticLambda6 ongoingActivityChipKt$$ExternalSyntheticLambda6 = new OngoingActivityChipKt$$ExternalSyntheticLambda6();
            ongoingActivityChipKt$$ExternalSyntheticLambda6.f$0 = active;
            ongoingActivityChipKt$$ExternalSyntheticLambda6.f$1 = iconViewStore2;
            ongoingActivityChipKt$$ExternalSyntheticLambda6.f$2 = f;
            ongoingActivityChipKt$$ExternalSyntheticLambda6.f$3 = modifier;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(ongoingActivityChipKt$$ExternalSyntheticLambda6);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void ChipIcon(com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.ChipIcon r9, com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder.IconViewStore r10, com.android.systemui.statusbar.chips.ui.model.ColorsModel r11, androidx.compose.ui.Modifier r12, androidx.compose.runtime.Composer r13, int r14) {
        /*
            Method dump skipped, instruction units count: 434
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.ui.compose.OngoingActivityChipKt.ChipIcon(com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$ChipIcon, com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$IconViewStore, com.android.systemui.statusbar.chips.ui.model.ColorsModel, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void OngoingActivityChip(com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel.Active r28, com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder.IconViewStore r29, androidx.compose.ui.Modifier r30, androidx.compose.runtime.Composer r31, int r32) {
        /*
            Method dump skipped, instruction units count: 737
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.ui.compose.OngoingActivityChipKt.OngoingActivityChip(com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel$Active, com.android.systemui.statusbar.notification.icon.ui.viewbinder.NotificationIconContainerViewBinder$IconViewStore, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void StatusBarIcon(com.android.systemui.statusbar.chips.ui.model.ColorsModel r10, java.lang.String r11, androidx.compose.ui.Modifier r12, kotlin.jvm.functions.Function0 r13, androidx.compose.runtime.Composer r14, int r15) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.chips.ui.compose.OngoingActivityChipKt.StatusBarIcon(com.android.systemui.statusbar.chips.ui.model.ColorsModel, java.lang.String, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int):void");
    }
}
