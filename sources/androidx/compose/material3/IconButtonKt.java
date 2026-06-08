package androidx.compose.material3;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.InteractionSourceKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.ChildParentSemanticsKt;
import androidx.compose.material3.tokens.SmallIconButtonTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.semantics.SemanticsModifierKt;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class IconButtonKt {

    /* JADX INFO: renamed from: androidx.compose.material3.IconButtonKt$SurfaceIconButton$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Function2 {
        public /* synthetic */ Function2 $content;

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Composer composer = (Composer) obj;
            int iIntValue = ((Number) obj2).intValue();
            if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("androidx.compose.material3.SurfaceIconButton.<anonymous> (IconButton.kt:1194)");
                }
                Modifier modifierM140size6HolHcs = SizeKt.m140size6HolHcs(Modifier.Companion, IconButtonDefaults.m267smallContainerSizeNwlBFI$default());
                Alignment.Companion.getClass();
                Function2 function2 = this.$content;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
                int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer);
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM140size6HolHcs);
                ComposeUiNode.Companion companion = ComposeUiNode.Companion;
                Function0 constructor = companion.getConstructor();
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
                Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
                if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                    AnimatedContentKt$$ExternalSyntheticOutline0.m(currentCompositeKeyHash, composerM326constructorimpl, currentCompositeKeyHash, function2M);
                }
                if (AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2$$ExternalSyntheticOutline0.m(function2, composer, FlowLayoutKt$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, modifierMaterializeModifier, 0))) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composer.skipToGroupEnd();
            }
            return Unit.INSTANCE;
        }
    }

    public static final void FilledIconButton(int i, int i2, IconButtonColors iconButtonColors, Composer composer, Modifier modifier, Shape shape, Function0 function0, Function2 function2, boolean z) {
        int i3;
        Modifier modifier2;
        Shape shape2;
        boolean z2;
        Shape value;
        Modifier modifier3;
        int i4;
        Shape shape3;
        Composer composerStartRestartGroup = composer.startRestartGroup(947208840);
        int i5 = (composerStartRestartGroup.changedInstance(function0) ? 4 : 2) | i;
        int i6 = i2 & 2;
        if (i6 != 0) {
            i3 = i5 | 48;
        } else {
            i3 = i5 | (composerStartRestartGroup.changed(modifier) ? 32 : 16);
        }
        int i7 = i3 | 384 | (((i2 & 8) == 0 && composerStartRestartGroup.changed(shape)) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR) | (composerStartRestartGroup.changed(iconButtonColors) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES) | 196608;
        if (composerStartRestartGroup.shouldExecute((599187 & i7) != 599186, i7 & 1)) {
            composerStartRestartGroup.startDefaults();
            if ((i & 1) == 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                Modifier modifier4 = i6 != 0 ? Modifier.Companion : modifier;
                if ((i2 & 8) != 0) {
                    IconButtonDefaults iconButtonDefaults = IconButtonDefaults.INSTANCE;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart("androidx.compose.material3.IconButtonDefaults.<get-filledShape> (IconButtonDefaults.kt:859)");
                    }
                    value = ShapesKt.getValue(SmallIconButtonTokens.ContainerShapeRound, composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    i7 &= -7169;
                } else {
                    value = shape;
                }
                modifier3 = modifier4;
                i4 = 196608;
                z2 = true;
                shape3 = value;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 8) != 0) {
                    i7 &= -7169;
                }
                modifier3 = modifier;
                z2 = z;
                i4 = 196608;
                shape3 = shape;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.FilledIconButton (IconButton.kt:514)");
            }
            SurfaceIconButton(i4 | (i7 & 14) | (i7 & 112) | 384 | (i7 & 7168) | (i7 & 57344) | 14155776, iconButtonColors, composerStartRestartGroup, modifier3, shape3, function0, function2, z2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier2 = modifier3;
            shape2 = shape3;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            modifier2 = modifier;
            shape2 = shape;
            z2 = z;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            IconButtonKt$$ExternalSyntheticLambda0 iconButtonKt$$ExternalSyntheticLambda0 = new IconButtonKt$$ExternalSyntheticLambda0(0);
            iconButtonKt$$ExternalSyntheticLambda0.f$0 = function0;
            iconButtonKt$$ExternalSyntheticLambda0.f$1 = modifier2;
            iconButtonKt$$ExternalSyntheticLambda0.f$2 = z2;
            iconButtonKt$$ExternalSyntheticLambda0.f$3 = shape2;
            iconButtonKt$$ExternalSyntheticLambda0.f$4 = iconButtonColors;
            iconButtonKt$$ExternalSyntheticLambda0.f$6 = function2;
            iconButtonKt$$ExternalSyntheticLambda0.f$8 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(iconButtonKt$$ExternalSyntheticLambda0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void IconButton(int r13, int r14, androidx.compose.material3.IconButtonColors r15, androidx.compose.runtime.Composer r16, androidx.compose.ui.Modifier r17, androidx.compose.ui.graphics.Shape r18, kotlin.jvm.functions.Function0 r19, kotlin.jvm.functions.Function2 r20, boolean r21) {
        /*
            Method dump skipped, instruction units count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.IconButtonKt.IconButton(int, int, androidx.compose.material3.IconButtonColors, androidx.compose.runtime.Composer, androidx.compose.ui.Modifier, androidx.compose.ui.graphics.Shape, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, boolean):void");
    }

    public static final void IconButtonImpl(int i, IconButtonColors iconButtonColors, Composer composer, Modifier modifier, Shape shape, Function0 function0, Function2 function2, boolean z) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1134296466);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(shape) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(iconButtonColors) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed((Object) null) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
        }
        int i3 = i2;
        if (composerStartRestartGroup.shouldExecute((i3 & 599187) != 599186, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.IconButtonImpl (IconButton.kt:242)");
            }
            composerStartRestartGroup.startReplaceGroup(977031597);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = InteractionSourceKt.MutableInteractionSource();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableInteractionSource mutableInteractionSource = (MutableInteractionSource) objRememberedValue;
            composerStartRestartGroup.endReplaceGroup();
            HorizontalAlignmentLine horizontalAlignmentLine = InteractiveComponentSizeKt.MinimumInteractiveTopAlignmentLine;
            Modifier modifierChildSemantics$default = ChildParentSemanticsKt.childSemantics$default(ClickableKt.m40clickableO2vRcR0$default(BackgroundKt.m32backgroundbw27NRU(ClipKt.clip(SizeKt.m140size6HolHcs(modifier.then(MinimumInteractiveModifier.INSTANCE), IconButtonDefaults.m267smallContainerSizeNwlBFI$default()), shape), z ? iconButtonColors.containerColor : iconButtonColors.disabledContainerColor, shape), mutableInteractionSource, RippleKt.m283rippleH2RKhps$default(0.0f, false, 7), z, null, Role.m643boximpl(0), function0, 8));
            Alignment.Companion.getClass();
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.Center, false);
            int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composerStartRestartGroup);
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierChildSemantics$default);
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
            Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion, composerM326constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
            if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(currentCompositeKeyHash))) {
                AnimatedContentKt$$ExternalSyntheticOutline0.m(currentCompositeKeyHash, composerM326constructorimpl, currentCompositeKeyHash, function2M);
            }
            Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion.getSetModifier());
            CompositionLocalKt.CompositionLocalProvider(ContentColorKt.LocalContentColor.provides(Color.m434boximpl(z ? iconButtonColors.contentColor : iconButtonColors.disabledContentColor)), function2, composerStartRestartGroup, ((i3 >> 15) & 112) | 8);
            composerStartRestartGroup.endNode();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            IconButtonKt$$ExternalSyntheticLambda0 iconButtonKt$$ExternalSyntheticLambda0 = new IconButtonKt$$ExternalSyntheticLambda0(2);
            iconButtonKt$$ExternalSyntheticLambda0.f$1 = modifier;
            iconButtonKt$$ExternalSyntheticLambda0.f$0 = function0;
            iconButtonKt$$ExternalSyntheticLambda0.f$2 = z;
            iconButtonKt$$ExternalSyntheticLambda0.f$3 = shape;
            iconButtonKt$$ExternalSyntheticLambda0.f$4 = iconButtonColors;
            iconButtonKt$$ExternalSyntheticLambda0.f$6 = function2;
            iconButtonKt$$ExternalSyntheticLambda0.f$8 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(iconButtonKt$$ExternalSyntheticLambda0);
        }
    }

    public static final void SurfaceIconButton(int i, IconButtonColors iconButtonColors, Composer composer, Modifier modifier, Shape shape, Function0 function0, Function2 function2, boolean z) {
        int i2;
        int i3;
        Function0 function02 = function0;
        Composer composerStartRestartGroup = composer.startRestartGroup(-171935091);
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changedInstance(function02) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? LineageHardwareManager.FEATURE_SUNLIGHT_ENHANCEMENT : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changed(shape) ? LineageHardwareManager.FEATURE_TOUCH_HOVERING : LineageHardwareManager.FEATURE_VIBRATOR;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changed(iconButtonColors) ? LineageHardwareManager.FEATURE_READING_ENHANCEMENT : LineageHardwareManager.FEATURE_DISPLAY_MODES;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changed((Object) null) ? LineageHardwareManager.FEATURE_COLOR_BALANCE : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= composerStartRestartGroup.changed((Object) null) ? 1048576 : LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 8388608 : 4194304;
        }
        if (composerStartRestartGroup.shouldExecute((4793491 & i2) != 4793490, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.SurfaceIconButton (IconButton.kt:1184)");
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.Companion.getEmpty()) {
                objRememberedValue = new IconButtonKt$$ExternalSyntheticLambda1();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            Modifier modifierSemantics = SemanticsModifierKt.semantics(modifier, false, (Function1) objRememberedValue);
            long j = z ? iconButtonColors.containerColor : iconButtonColors.disabledContainerColor;
            long j2 = z ? iconButtonColors.contentColor : iconButtonColors.disabledContentColor;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.$content = function2;
            VarHandle.storeStoreFence();
            int i4 = i2 << 9;
            i3 = 1;
            function02 = function0;
            SurfaceKt.m301Surfaceo_FOJdg(function02, modifierSemantics, z, shape, j, j2, 0.0f, null, null, ComposableLambdaKt.rememberComposableLambda(669231714, true, anonymousClass2, composerStartRestartGroup, 54), composerStartRestartGroup, (i2 & 8078) | (234881024 & i4) | (i4 & 1879048192), 192);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            i3 = 1;
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            IconButtonKt$$ExternalSyntheticLambda0 iconButtonKt$$ExternalSyntheticLambda0 = new IconButtonKt$$ExternalSyntheticLambda0(i3);
            iconButtonKt$$ExternalSyntheticLambda0.f$0 = function02;
            iconButtonKt$$ExternalSyntheticLambda0.f$1 = modifier;
            iconButtonKt$$ExternalSyntheticLambda0.f$2 = z;
            iconButtonKt$$ExternalSyntheticLambda0.f$3 = shape;
            iconButtonKt$$ExternalSyntheticLambda0.f$4 = iconButtonColors;
            iconButtonKt$$ExternalSyntheticLambda0.f$6 = function2;
            iconButtonKt$$ExternalSyntheticLambda0.f$8 = i;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(iconButtonKt$$ExternalSyntheticLambda0);
        }
    }
}
