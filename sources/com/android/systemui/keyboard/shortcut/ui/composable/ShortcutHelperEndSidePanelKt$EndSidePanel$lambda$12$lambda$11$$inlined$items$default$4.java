package com.android.systemui.keyboard.shortcut.ui.composable;

import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCategoryUi;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4 implements Function4 {
    public /* synthetic */ ShortcutCategoryUi $category$inlined;
    public /* synthetic */ List $items;
    public /* synthetic */ Function1 $onShortcutCustomizationRequested$inlined;
    public /* synthetic */ ShortcutsUiState.Active $uiState$inlined;

    /* JADX WARN: Removed duplicated region for block: B:36:0x008b  */
    @Override // kotlin.jvm.functions.Function4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invoke(java.lang.Object r8, java.lang.Object r9, java.lang.Object r10, java.lang.Object r11) {
        /*
            r7 = this;
            androidx.compose.foundation.lazy.LazyItemScopeImpl r8 = (androidx.compose.foundation.lazy.LazyItemScopeImpl) r8
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r5 = r10
            androidx.compose.runtime.Composer r5 = (androidx.compose.runtime.Composer) r5
            java.lang.Number r11 = (java.lang.Number) r11
            int r10 = r11.intValue()
            kotlin.jvm.functions.Function1 r11 = r7.$onShortcutCustomizationRequested$inlined
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState$Active r0 = r7.$uiState$inlined
            com.android.systemui.keyboard.shortcut.ui.model.ShortcutCategoryUi r1 = r7.$category$inlined
            r2 = r10 & 6
            if (r2 != 0) goto L26
            boolean r8 = r5.changed(r8)
            if (r8 == 0) goto L23
            r8 = 4
            goto L24
        L23:
            r8 = 2
        L24:
            r8 = r8 | r10
            goto L27
        L26:
            r8 = r10
        L27:
            r10 = r10 & 48
            if (r10 != 0) goto L37
            boolean r10 = r5.changed(r9)
            if (r10 == 0) goto L34
            r10 = 32
            goto L36
        L34:
            r10 = 16
        L36:
            r8 = r8 | r10
        L37:
            r10 = r8 & 147(0x93, float:2.06E-43)
            r2 = 146(0x92, float:2.05E-43)
            r3 = 0
            r4 = 1
            if (r10 == r2) goto L41
            r10 = r4
            goto L42
        L41:
            r10 = r3
        L42:
            r8 = r8 & r4
            boolean r8 = r5.shouldExecute(r10, r8)
            if (r8 == 0) goto Lc2
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L54
            java.lang.String r8 = "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r8)
        L54:
            java.util.List r7 = r7.$items
            java.lang.Object r7 = r7.get(r9)
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory r7 = (com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory) r7
            r8 = -996309196(0xffffffffc49d8734, float:-1260.2251)
            r5.startReplaceGroup(r8)
            r8 = r0
            java.lang.String r0 = r8.searchQuery
            boolean r9 = r8.isCustomizationModeEnabled
            if (r9 == 0) goto L73
            com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType r9 = r1.type
            boolean r9 = r9.getIncludeInCustomization()
            if (r9 == 0) goto L73
            r2 = r4
            goto L74
        L73:
            r2 = r3
        L74:
            boolean r9 = r5.changed(r11)
            boolean r10 = r5.changedInstance(r1)
            r9 = r9 | r10
            java.lang.Object r10 = r5.rememberedValue()
            if (r9 != 0) goto L8b
            androidx.compose.runtime.Composer$Companion r9 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r9 = r9.getEmpty()
            if (r10 != r9) goto L9a
        L8b:
            com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperEndSidePanelKt$EndSidePanel$4$1$2$1$1 r10 = new com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperEndSidePanelKt$EndSidePanel$4$1$2$1$1
            r10.<init>()
            r10.$onShortcutCustomizationRequested = r11
            r10.$category = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r5.updateRememberedValue(r10)
        L9a:
            r3 = r10
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            boolean r4 = r8.allowExtendedAppShortcutsCustomization
            r6 = 0
            r1 = r7
            com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperEndSidePanelKt.SubCategoryContainerDualPane(r0, r1, r2, r3, r4, r5, r6)
            androidx.compose.ui.Modifier$Companion r7 = androidx.compose.ui.Modifier.Companion
            r8 = 8
            float r8 = (float) r8
            float r8 = androidx.compose.ui.unit.Dp.m739constructorimpl(r8)
            androidx.compose.ui.Modifier r7 = androidx.compose.foundation.layout.SizeKt.m131height3ABfNKs(r7, r8)
            r8 = 6
            androidx.compose.foundation.layout.SpacerKt.Spacer(r7, r5, r8)
            r5.endReplaceGroup()
            boolean r7 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r7 == 0) goto Lc5
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lc5
        Lc2:
            r5.skipToGroupEnd()
        Lc5:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.composable.ShortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
