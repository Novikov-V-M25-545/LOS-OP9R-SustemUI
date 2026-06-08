package com.android.systemui.screencapture.sharescreen.largescreen.ui.compose;

import androidx.compose.foundation.lazy.LazyListInterval;
import androidx.compose.foundation.lazy.LazyListIntervalContent;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.screencapture.common.ui.viewmodel.RecentTaskViewModel;
import com.android.systemui.screencapture.sharescreen.largescreen.ui.viewmodel.ShareContentListViewModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ShareContentListKt$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ MutableState f$0;
    public /* synthetic */ RecentTaskViewModel.Factory f$1;
    public /* synthetic */ RecentTaskViewModel f$2;
    public /* synthetic */ ShareContentListViewModel f$3;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        MutableState mutableState = this.f$0;
        RecentTaskViewModel.Factory factory = this.f$1;
        RecentTaskViewModel recentTaskViewModel = this.f$2;
        ShareContentListViewModel shareContentListViewModel = this.f$3;
        LazyListIntervalContent lazyListIntervalContent = (LazyListIntervalContent) obj;
        List list = (List) mutableState.getValue();
        if (list != null) {
            int size = list.size();
            ShareContentListKt$ShareContentList$lambda$7$lambda$6$lambda$5$lambda$4$$inlined$items$default$3 shareContentListKt$ShareContentList$lambda$7$lambda$6$lambda$5$lambda$4$$inlined$items$default$3 = new ShareContentListKt$ShareContentList$lambda$7$lambda$6$lambda$5$lambda$4$$inlined$items$default$3();
            shareContentListKt$ShareContentList$lambda$7$lambda$6$lambda$5$lambda$4$$inlined$items$default$3.$items = list;
            VarHandle.storeStoreFence();
            ShareContentListKt$ShareContentList$lambda$7$lambda$6$lambda$5$lambda$4$$inlined$items$default$4 shareContentListKt$ShareContentList$lambda$7$lambda$6$lambda$5$lambda$4$$inlined$items$default$4 = new ShareContentListKt$ShareContentList$lambda$7$lambda$6$lambda$5$lambda$4$$inlined$items$default$4();
            shareContentListKt$ShareContentList$lambda$7$lambda$6$lambda$5$lambda$4$$inlined$items$default$4.$items = list;
            shareContentListKt$ShareContentList$lambda$7$lambda$6$lambda$5$lambda$4$$inlined$items$default$4.$recentTaskViewModelFactory$inlined = factory;
            shareContentListKt$ShareContentList$lambda$7$lambda$6$lambda$5$lambda$4$$inlined$items$default$4.$selectedRecentTaskViewModel$inlined = recentTaskViewModel;
            shareContentListKt$ShareContentList$lambda$7$lambda$6$lambda$5$lambda$4$$inlined$items$default$4.$viewModel$inlined = shareContentListViewModel;
            VarHandle.storeStoreFence();
            lazyListIntervalContent.intervals.addInterval(size, new LazyListInterval(null, shareContentListKt$ShareContentList$lambda$7$lambda$6$lambda$5$lambda$4$$inlined$items$default$3, ComposableLambdaKt.composableLambdaInstance(802480018, true, shareContentListKt$ShareContentList$lambda$7$lambda$6$lambda$5$lambda$4$$inlined$items$default$4)));
        }
        return Unit.INSTANCE;
    }
}
