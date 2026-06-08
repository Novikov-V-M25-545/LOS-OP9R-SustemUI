package com.android.systemui.keyboard.shortcut.domain.interactor;

import android.content.Context;
import com.android.systemui.keyboard.shortcut.data.repository.ShortcutCategoriesRepository;
import dagger.Lazy;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ShortcutHelperCategoriesInteractor {
    public final Context context;
    public final FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 shortcutCategories;

    public ShortcutHelperCategoriesInteractor(Context context, ShortcutCategoriesRepository shortcutCategoriesRepository, ShortcutCategoriesRepository shortcutCategoriesRepository2, Lazy lazy, ShortcutHelperCustomizationModeInteractor shortcutHelperCustomizationModeInteractor) {
        this.context = context;
        this.shortcutCategories = FlowKt.combine(shortcutCategoriesRepository.getCategories(), shortcutCategoriesRepository2.getCategories(), ((ShortcutCategoriesRepository) lazy.get()).getCategories(), shortcutHelperCustomizationModeInteractor.isCustomizationModeEnabled, new ShortcutHelperCategoriesInteractor$shortcutCategories$1(this, null));
    }
}
