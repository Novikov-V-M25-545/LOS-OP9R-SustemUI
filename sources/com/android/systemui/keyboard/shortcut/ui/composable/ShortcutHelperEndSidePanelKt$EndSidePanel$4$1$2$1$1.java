package com.android.systemui.keyboard.shortcut.ui.composable;

import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCategoryUi;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperEndSidePanelKt$EndSidePanel$4$1$2$1$1 implements Function1 {
    public /* synthetic */ ShortcutCategoryUi $category;
    public /* synthetic */ Function1 $onShortcutCustomizationRequested;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ShortcutCustomizationRequestInfo shortcutCustomizationRequestInfo = (ShortcutCustomizationRequestInfo) obj;
        Function1 function1 = this.$onShortcutCustomizationRequested;
        ShortcutCategoryType shortcutCategoryType = this.$category.type;
        if (shortcutCustomizationRequestInfo instanceof ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Add) {
            function1.invoke(ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Add.copy$default((ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Add) shortcutCustomizationRequestInfo, shortcutCategoryType, null, 61));
        } else if (shortcutCustomizationRequestInfo instanceof ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Delete) {
            function1.invoke(ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Delete.copy$default((ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Delete) shortcutCustomizationRequestInfo, shortcutCategoryType, null, 125));
        } else {
            if (!Intrinsics.areEqual(shortcutCustomizationRequestInfo, ShortcutCustomizationRequestInfo.Reset.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            function1.invoke(shortcutCustomizationRequestInfo);
        }
        return Unit.INSTANCE;
    }
}
