package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.animation.AnimatedContentKt$$ExternalSyntheticOutline0;
import androidx.compose.animation.CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material3.ColorScheme;
import androidx.compose.material3.ColorSchemeKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShortcutSubCategory f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ String f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ Function1 f$4;

    public /* synthetic */ ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9, types: [com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v2, types: [androidx.compose.runtime.Composer] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Unit unit;
        List list;
        float f;
        int i;
        Shortcut shortcut;
        float f2;
        Object obj3;
        int i2 = this.$r8$classId;
        Unit unit2 = Unit.INSTANCE;
        switch (i2) {
            case 0:
                ShortcutSubCategory shortcutSubCategory = this.f$0;
                boolean z = this.f$1;
                String str = this.f$2;
                boolean z2 = this.f$3;
                Function1 function1 = this.f$4;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    composer.skipToGroupEnd();
                    return unit2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart("com.android.systemui.keyboard.shortcut.ui.composable.SubCategoryContainerDualPane.<anonymous> (ShortcutHelperEndSidePanel.kt:192)");
                }
                Modifier.Companion companion = Modifier.Companion;
                Modifier modifierM124padding3ABfNKs = PaddingKt.m124padding3ABfNKs(companion, Dp.m739constructorimpl(16));
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.Companion.getStart(), composer, 0);
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM124padding3ABfNKs);
                ComposeUiNode.Companion companion2 = ComposeUiNode.Companion;
                Function0 constructor = companion2.getConstructor();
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
                Function2 function2M = CrossfadeKt$Crossfade$5$1$$ExternalSyntheticOutline0.m(companion2, composerM326constructorimpl, measurePolicyColumnMeasurePolicy, composerM326constructorimpl, currentCompositionLocalMap);
                if (composerM326constructorimpl.getInserting() || !Intrinsics.areEqual(composerM326constructorimpl.rememberedValue(), Integer.valueOf(iHashCode))) {
                    AnimatedContentKt$$ExternalSyntheticOutline0.m(iHashCode, composerM326constructorimpl, iHashCode, function2M);
                }
                Updater.m327setimpl(composerM326constructorimpl, modifierMaterializeModifier, companion2.getSetModifier());
                float f3 = 8;
                ShortcutHelperSharedComponentsKt.SubCategoryTitle(shortcutSubCategory.label, PaddingKt.m124padding3ABfNKs(companion, Dp.m739constructorimpl(f3)), composer, 48, 0);
                SpacerKt.Spacer(SizeKt.m131height3ABfNKs(companion, Dp.m739constructorimpl(f3)), composer, 6);
                composer.startReplaceGroup(-1240066748);
                List list2 = shortcutSubCategory.shortcuts;
                int size = list2.size();
                int i3 = 0;
                ?? r13 = composer;
                while (i3 < size) {
                    Shortcut shortcut2 = (Shortcut) list2.get(i3);
                    if (i3 > 0) {
                        r13.startReplaceGroup(-117457662);
                        unit = unit2;
                        Modifier modifierM126paddingVpY3zN4$default = PaddingKt.m126paddingVpY3zN4$default(Modifier.Companion, Dp.m739constructorimpl(f3), 0.0f, 2, null);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart("androidx.compose.material3.MaterialTheme.<get-colorScheme> (MaterialTheme.kt:122)");
                        }
                        ColorScheme colorScheme = (ColorScheme) r13.consume(ColorSchemeKt.LocalColorScheme);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        list = list2;
                        i = i3;
                        f = f3;
                        shortcut = shortcut2;
                        f2 = 0.0f;
                        obj3 = null;
                        DividerKt.m261HorizontalDivider9IZ8Weo(modifierM126paddingVpY3zN4$default, 0.0f, colorScheme.surfaceContainerHigh, r13, 6, 2);
                    } else {
                        unit = unit2;
                        list = list2;
                        f = f3;
                        i = i3;
                        shortcut = shortcut2;
                        f2 = 0.0f;
                        obj3 = null;
                        r13.startReplaceGroup(-125455414);
                    }
                    r13.endReplaceGroup();
                    Modifier modifierM126paddingVpY3zN4$default2 = PaddingKt.m126paddingVpY3zN4$default(Modifier.Companion, f2, Dp.m739constructorimpl(f), 1, obj3);
                    boolean z3 = z && shortcut.isCustomizable;
                    boolean zChanged = r13.changed(function1) | r13.changedInstance(shortcutSubCategory);
                    ?? RememberedValue = r13.rememberedValue();
                    if (zChanged || RememberedValue == Composer.Companion.getEmpty()) {
                        RememberedValue = new ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda3();
                        RememberedValue.f$0 = function1;
                        RememberedValue.f$1 = shortcutSubCategory;
                        VarHandle.storeStoreFence();
                        r13.updateRememberedValue(RememberedValue);
                    }
                    Function1 function12 = (Function1) RememberedValue;
                    ?? r11 = r13;
                    ShortcutHelperSharedComponentsKt.Shortcut(modifierM126paddingVpY3zN4$default2, str, shortcut, z2, z3, function12, r11, 6, 0);
                    r13 = r11;
                    i3 = i + 1;
                    f3 = f;
                    size = size;
                    unit2 = unit;
                    list2 = list;
                }
                Unit unit3 = unit2;
                if (!AnimatedContentKt$$ExternalSyntheticOutline0.m(r13)) {
                    return unit3;
                }
                ComposerKt.traceEventEnd();
                return unit3;
            default:
                ((Integer) obj2).getClass();
                ShortcutHelperEndSidePanelKt.SubCategoryContainerDualPane(this.f$2, this.f$0, this.f$1, this.f$4, this.f$3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                return unit2;
        }
    }
}
