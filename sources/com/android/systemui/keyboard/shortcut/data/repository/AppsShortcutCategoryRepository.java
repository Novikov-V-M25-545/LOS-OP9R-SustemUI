package com.android.systemui.keyboard.shortcut.data.repository;

import android.content.Context;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AppsShortcutCategoryRepository implements ShortcutCategoriesRepository {
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 categories;

    public AppsShortcutCategoryRepository(UserVisibleAppsRepository userVisibleAppsRepository, Context context, ShortcutHelperStateRepository shortcutHelperStateRepository) {
        ReadonlyStateFlow readonlyStateFlow = shortcutHelperStateRepository.state;
        userVisibleAppsRepository.getClass();
        this.categories = FlowKt.flowCombine(readonlyStateFlow, FlowConflatedKt.conflatedCallbackFlow(new UserVisibleAppsRepository$userVisibleApps$1(userVisibleAppsRepository, null)), new AppsShortcutCategoryRepository$categories$1(context, this, null));
    }

    @Override // com.android.systemui.keyboard.shortcut.data.repository.ShortcutCategoriesRepository
    public final Flow getCategories() {
        return this.categories;
    }
}
