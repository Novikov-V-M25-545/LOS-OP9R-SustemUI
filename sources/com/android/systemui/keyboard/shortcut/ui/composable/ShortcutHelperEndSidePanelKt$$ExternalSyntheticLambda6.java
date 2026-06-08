package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.collection.MutableIntList;
import androidx.compose.foundation.lazy.LazyListInterval;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.foundation.lazy.LazyListIntervalContent$stickyHeader$1;
import androidx.compose.foundation.lazy.layout.MutableIntervalList;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCategoryUi;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda6 implements Function1 {
    public /* synthetic */ ShortcutCategoryUi f$0;
    public /* synthetic */ ShortcutsUiState.Active f$1;
    public /* synthetic */ Function1 f$2;
    public /* synthetic */ Function1 f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ShortcutCategoryUi shortcutCategoryUi = this.f$0;
        ShortcutsUiState.Active active = this.f$1;
        Function1 function1 = this.f$2;
        Function1 function12 = this.f$3;
        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj;
        ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda8 shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda8 = new ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda8();
        shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda8.f$0 = shortcutCategoryUi;
        shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda8.f$1 = active;
        VarHandle.storeStoreFence();
        ComposableLambda composableLambdaComposableLambdaInstance = ComposableLambdaKt.composableLambdaInstance(1813712573, true, shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda8);
        MutableIntervalList mutableIntervalList = lazyListIntervalContent.intervals;
        MutableIntList mutableIntList = lazyListIntervalContent._headerIndexes;
        if (mutableIntList == null) {
            mutableIntList = new MutableIntList();
            lazyListIntervalContent._headerIndexes = mutableIntList;
        }
        mutableIntList.add(mutableIntervalList.size);
        int i = mutableIntervalList.size;
        LazyListIntervalContent$stickyHeader$1 lazyListIntervalContent$stickyHeader$1 = new LazyListIntervalContent$stickyHeader$1();
        lazyListIntervalContent$stickyHeader$1.$content = composableLambdaComposableLambdaInstance;
        lazyListIntervalContent$stickyHeader$1.$headerIndex = i;
        VarHandle.storeStoreFence();
        lazyListIntervalContent.item(ComposableLambdaKt.composableLambdaInstance(-1588696110, true, lazyListIntervalContent$stickyHeader$1));
        List list = shortcutCategoryUi.subCategories;
        int size = list.size();
        ShortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$3 shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$3 = new ShortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$3();
        shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$3.$items = list;
        VarHandle.storeStoreFence();
        ShortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4 shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4 = new ShortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4();
        shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4.$items = list;
        shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4.$uiState$inlined = active;
        shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4.$category$inlined = shortcutCategoryUi;
        shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4.$onShortcutCustomizationRequested$inlined = function1;
        VarHandle.storeStoreFence();
        lazyListIntervalContent.intervals.addInterval(size, new LazyListInterval(null, shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$3, ComposableLambdaKt.composableLambdaInstance(802480018, true, shortcutHelperEndSidePanelKt$EndSidePanel$lambda$12$lambda$11$$inlined$items$default$4)));
        if (Intrinsics.areEqual(shortcutCategoryUi.type, ShortcutCategoryType.AppCategories.INSTANCE) && !active.isCustomizationModeEnabled && active.allowExtendedAppShortcutsCustomization) {
            ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda9 shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda9 = new ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda9();
            shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda9.f$0 = function12;
            VarHandle.storeStoreFence();
            lazyListIntervalContent.item(ComposableLambdaKt.composableLambdaInstance(-593284338, true, shortcutHelperEndSidePanelKt$$ExternalSyntheticLambda9));
        }
        return Unit.INSTANCE;
    }
}
