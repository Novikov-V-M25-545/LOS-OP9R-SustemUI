package androidx.compose.material3;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.SizeKt;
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
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.Dp;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class MenuKt {
    public static final float MenuListItemContainerHeight;
    public static final float MenuVerticalMargin;
    public static final float DropdownMenuItemHorizontalPadding = Dp.m739constructorimpl(12);
    public static final float DropdownMenuVerticalPadding = Dp.m739constructorimpl(8);
    public static final float DropdownMenuItemDefaultMinWidth = Dp.m739constructorimpl(112);
    public static final float DropdownMenuItemDefaultMaxWidth = Dp.m739constructorimpl(280);

    static {
        float f = 48;
        MenuVerticalMargin = Dp.m739constructorimpl(f);
        MenuListItemContainerHeight = Dp.m739constructorimpl(f);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x021b  */
    /* JADX INFO: renamed from: DropdownMenuContent-Qj0Zi0g, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void m271DropdownMenuContentQj0Zi0g(androidx.compose.ui.Modifier r25, androidx.compose.animation.core.MutableTransitionState r26, androidx.compose.runtime.MutableState r27, androidx.compose.foundation.ScrollState r28, androidx.compose.ui.graphics.Shape r29, long r30, float r32, float r33, kotlin.jvm.functions.Function3 r34, androidx.compose.runtime.Composer r35, int r36) {
        /*
            Method dump skipped, instruction units count: 686
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.MenuKt.m271DropdownMenuContentQj0Zi0g(androidx.compose.ui.Modifier, androidx.compose.animation.core.MutableTransitionState, androidx.compose.runtime.MutableState, androidx.compose.foundation.ScrollState, androidx.compose.ui.graphics.Shape, long, float, float, kotlin.jvm.functions.Function3, androidx.compose.runtime.Composer, int):void");
    }

    public static final void DropdownMenuItemContent(Function2 function2, Function0 function0, Modifier modifier, Function2 function22, Function2 function23, boolean z, MenuItemColors menuItemColors, PaddingValues paddingValues, Composer composer, int i) {
        int i2;
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1325192924);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function22) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function23) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(menuItemColors) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changed(paddingValues) ? 8388608 : 4194304;
        }
        int i4 = i2;
        if ((100663296 & i) == 0) {
            i3 = (composerStartRestartGroup.changed((Object) null) ? 67108864 : 33554432) | i4;
        } else {
            i3 = i4;
        }
        if (composerStartRestartGroup.shouldExecute((38347923 & i3) != 38347922, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.DropdownMenuItemContent (Menu.kt:428)");
            }
            Modifier modifierPadding = PaddingKt.padding(SizeKt.m143sizeInqDBjuR0$default(SizeKt.fillMaxWidth$default(ClickableKt.m40clickableO2vRcR0$default(modifier, null, RippleKt.m283rippleH2RKhps$default(0.0f, true, 6), z, null, null, function0, 24), 0.0f, 1, null), DropdownMenuItemDefaultMinWidth, MenuListItemContainerHeight, DropdownMenuItemDefaultMaxWidth, 0.0f, 8), paddingValues);
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.Companion.CenterVertically, composerStartRestartGroup, 48);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierPadding);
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
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(currentCompositeKeyHash, composerM326constructorimpl, currentCompositeKeyHash, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-typography> (MaterialTheme.kt:130)");
            }
            Typography typography = (Typography) composerStartRestartGroup.consume(TypographyKt.LocalTypography);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            TextStyle textStyle = typography.labelLarge;
            MenuKt$DropdownMenuItemContent$1$1 menuKt$DropdownMenuItemContent$1$1 = new MenuKt$DropdownMenuItemContent$1$1();
            menuKt$DropdownMenuItemContent$1$1.$leadingIcon = function22;
            menuKt$DropdownMenuItemContent$1$1.$colors = menuItemColors;
            menuKt$DropdownMenuItemContent$1$1.$enabled = z;
            menuKt$DropdownMenuItemContent$1$1.$trailingIcon = function23;
            menuKt$DropdownMenuItemContent$1$1.$text = function2;
            VarHandle.storeStoreFence();
            TextKt.ProvideTextStyle(textStyle, ComposableLambdaKt.rememberComposableLambda(865999929, true, menuKt$DropdownMenuItemContent$1$1, composerStartRestartGroup, 54), composerStartRestartGroup, 48);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            MenuKt$$ExternalSyntheticLambda2 menuKt$$ExternalSyntheticLambda2 = new MenuKt$$ExternalSyntheticLambda2();
            menuKt$$ExternalSyntheticLambda2.f$0 = function2;
            menuKt$$ExternalSyntheticLambda2.f$1 = function0;
            menuKt$$ExternalSyntheticLambda2.f$2 = modifier;
            menuKt$$ExternalSyntheticLambda2.f$3 = function22;
            menuKt$$ExternalSyntheticLambda2.f$4 = function23;
            menuKt$$ExternalSyntheticLambda2.f$5 = z;
            menuKt$$ExternalSyntheticLambda2.f$6 = menuItemColors;
            menuKt$$ExternalSyntheticLambda2.f$7 = paddingValues;
            menuKt$$ExternalSyntheticLambda2.f$9 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(menuKt$$ExternalSyntheticLambda2);
        }
    }
}
