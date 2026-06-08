package androidx.compose.material3;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.FlowLayoutKt$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.text.contextmenu.internal.AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2$$ExternalSyntheticOutline0;
import androidx.compose.material3.tokens.ListTokens;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DynamicProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MenuKt$DropdownMenuItemContent$1$1 implements Function2 {
    public /* synthetic */ MenuItemColors $colors;
    public /* synthetic */ boolean $enabled;
    public /* synthetic */ Function2 $leadingIcon;
    public /* synthetic */ Function2 $text;
    public /* synthetic */ Function2 $trailingIcon;

    /* JADX INFO: renamed from: androidx.compose.material3.MenuKt$DropdownMenuItemContent$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Function2 {
        public /* synthetic */ Function2 $leadingIcon;
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            switch (this.$r8$classId) {
                case 0:
                    Composer composer = (Composer) obj;
                    int iIntValue = ((Number) obj2).intValue();
                    if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart("androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:454)");
                        }
                        Modifier modifierM130defaultMinSizeVpY3zN4$default = SizeKt.m130defaultMinSizeVpY3zN4$default(Modifier.Companion, ListTokens.ListItemLeadingIconSize, 0.0f, 2);
                        Function2 function2 = this.$leadingIcon;
                        Alignment.Companion.getClass();
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                        int currentCompositeKeyHash = ComposablesKt.getCurrentCompositeKeyHash(composer);
                        CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM130defaultMinSizeVpY3zN4$default);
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
                default:
                    Composer composer2 = (Composer) obj;
                    int iIntValue2 = ((Number) obj2).intValue();
                    if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart("androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous>.<anonymous> (Menu.kt:484)");
                        }
                        Modifier modifierM130defaultMinSizeVpY3zN4$default2 = SizeKt.m130defaultMinSizeVpY3zN4$default(Modifier.Companion, ListTokens.ListItemTrailingIconSize, 0.0f, 2);
                        Function2 function22 = this.$leadingIcon;
                        Alignment.Companion.getClass();
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.Companion.TopStart, false);
                        int currentCompositeKeyHash2 = ComposablesKt.getCurrentCompositeKeyHash(composer2);
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM130defaultMinSizeVpY3zN4$default2);
                        ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
                        Function0 constructor2 = companion2.getConstructor();
                        if (composer2.getApplier() == null) {
                            ComposablesKt.invalidApplier();
                            throw null;
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM326constructorimpl2 = Updater.m326constructorimpl(composer2);
                        Function2 function2M2 = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, composerM326constructorimpl2, currentCompositionLocalMap2);
                        if (composerM326constructorimpl2.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl2.rememberedValue(), Integer.valueOf(currentCompositeKeyHash2))) {
                            AnimatedContentKt$$ExternalSyntheticOutline0.m(currentCompositeKeyHash2, composerM326constructorimpl2, currentCompositeKeyHash2, function2M2);
                        }
                        if (AndroidTextContextMenuToolbarProvider_androidKt$ProvidePlatformTextContextMenuToolbar$2$$ExternalSyntheticOutline0.m(function22, composer2, FlowLayoutKt$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl2, modifierMaterializeModifier2, 0))) {
                            ComposerKt.traceEventEnd();
                        }
                    } else {
                        composer2.skipToGroupEnd();
                    }
                    return Unit.INSTANCE;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Composer composer = (Composer) obj;
        int iIntValue = ((Number) obj2).intValue();
        Function2 function2 = this.$trailingIcon;
        boolean z = this.$enabled;
        MenuItemColors menuItemColors = this.$colors;
        Function2 function22 = this.$leadingIcon;
        int i = 0;
        int i2 = 1;
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart("androidx.compose.material3.DropdownMenuItemContent.<anonymous>.<anonymous> (Menu.kt:450)");
            }
            if (function22 != null) {
                composer.startReplaceGroup(-864613220);
                ProvidedValue providedValueProvides = ContentColorKt.LocalContentColor.provides(Color.m434boximpl(z ? menuItemColors.leadingIconColor : menuItemColors.disabledLeadingIconColor));
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
                anonymousClass1.$leadingIcon = function22;
                VarHandle.storeStoreFence();
                CompositionLocalKt.CompositionLocalProvider(providedValueProvides, ComposableLambdaKt.rememberComposableLambda(1241781204, true, anonymousClass1, composer, 54), composer, 56);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-864293207);
                composer.endReplaceGroup();
            }
            DynamicProvidableCompositionLocal dynamicProvidableCompositionLocal = ContentColorKt.LocalContentColor;
            ProvidedValue providedValueProvides2 = dynamicProvidableCompositionLocal.provides(Color.m434boximpl(z ? menuItemColors.textColor : menuItemColors.disabledTextColor));
            Function2 function23 = this.$text;
            MenuKt$DropdownMenuContent$2 menuKt$DropdownMenuContent$2 = new MenuKt$DropdownMenuContent$2(i2);
            menuKt$DropdownMenuContent$2.$modifier = function22;
            menuKt$DropdownMenuContent$2.$scrollState = function2;
            menuKt$DropdownMenuContent$2.$content = function23;
            VarHandle.storeStoreFence();
            CompositionLocalKt.CompositionLocalProvider(providedValueProvides2, ComposableLambdaKt.rememberComposableLambda(-893579015, true, menuKt$DropdownMenuContent$2, composer, 54), composer, 56);
            if (function2 != null) {
                composer.startReplaceGroup(-863394951);
                ProvidedValue providedValueProvides3 = dynamicProvidableCompositionLocal.provides(Color.m434boximpl(z ? menuItemColors.trailingIconColor : menuItemColors.disabledTrailingIconColor));
                AnonymousClass1 anonymousClass12 = new AnonymousClass1(i2);
                anonymousClass12.$leadingIcon = function2;
                VarHandle.storeStoreFence();
                CompositionLocalKt.CompositionLocalProvider(providedValueProvides3, ComposableLambdaKt.rememberComposableLambda(-782441013, true, anonymousClass12, composer, 54), composer, 56);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-863072055);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
