package com.android.systemui.keyboard.shortcut.data.repository;

import com.android.systemui.keyboard.shortcut.data.model.InternalKeyboardShortcutGroup;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class DefaultShortcutCategoriesRepository$$ExternalSyntheticLambda5 implements Function1 {
    public /* synthetic */ DefaultShortcutCategoriesRepository f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str;
        InternalKeyboardShortcutGroup internalKeyboardShortcutGroup = (InternalKeyboardShortcutGroup) CollectionsKt.firstOrNull((List) obj);
        if (internalKeyboardShortcutGroup == null || (str = internalKeyboardShortcutGroup.packageName) == null) {
            return null;
        }
        ShortcutCategoryType.CurrentApp currentApp = new ShortcutCategoryType.CurrentApp();
        currentApp.packageName = str;
        VarHandle.storeStoreFence();
        return currentApp;
    }
}
