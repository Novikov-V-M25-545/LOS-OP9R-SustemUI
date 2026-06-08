package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.ScrollState;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridSnapshotViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridViewModel;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InfiniteGridLayout$$ExternalSyntheticLambda4 implements Function0 {
    public /* synthetic */ InfiniteGridViewModel f$0;
    public /* synthetic */ InfiniteGridSnapshotViewModel f$1;
    public /* synthetic */ CoroutineScope f$2;
    public /* synthetic */ ScrollState f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InfiniteGridViewModel infiniteGridViewModel = this.f$0;
        InfiniteGridSnapshotViewModel infiniteGridSnapshotViewModel = this.f$1;
        CoroutineScope coroutineScope = this.f$2;
        ScrollState scrollState = this.f$3;
        DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass72 anonymousClass72 = infiniteGridViewModel.resetDialogDelegateFactory;
        InfiniteGridLayout$$ExternalSyntheticLambda7 infiniteGridLayout$$ExternalSyntheticLambda7 = new InfiniteGridLayout$$ExternalSyntheticLambda7();
        infiniteGridLayout$$ExternalSyntheticLambda7.f$0 = infiniteGridSnapshotViewModel;
        infiniteGridLayout$$ExternalSyntheticLambda7.f$1 = coroutineScope;
        infiniteGridLayout$$ExternalSyntheticLambda7.f$2 = scrollState;
        VarHandle.storeStoreFence();
        return anonymousClass72.create(infiniteGridLayout$$ExternalSyntheticLambda7);
    }
}
