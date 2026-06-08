package com.android.systemui.keyboard.shortcut.ui.composable;

import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutSubCategory;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda3 implements Function1 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ ShortcutSubCategory f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1 = this.f$0;
        ShortcutSubCategory shortcutSubCategory = this.f$1;
        ShortcutCustomizationRequestInfo shortcutCustomizationRequestInfo = (ShortcutCustomizationRequestInfo) obj;
        if (shortcutCustomizationRequestInfo instanceof ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Add) {
            function1.invoke(ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Add.copy$default((ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Add) shortcutCustomizationRequestInfo, null, shortcutSubCategory.label, 59));
        } else if (shortcutCustomizationRequestInfo instanceof ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Delete) {
            function1.invoke(ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Delete.copy$default((ShortcutCustomizationRequestInfo.SingleShortcutCustomization.Delete) shortcutCustomizationRequestInfo, null, shortcutSubCategory.label, 123));
        } else {
            if (!Intrinsics.areEqual(shortcutCustomizationRequestInfo, ShortcutCustomizationRequestInfo.Reset.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            function1.invoke(shortcutCustomizationRequestInfo);
        }
        return Unit.INSTANCE;
    }
}
