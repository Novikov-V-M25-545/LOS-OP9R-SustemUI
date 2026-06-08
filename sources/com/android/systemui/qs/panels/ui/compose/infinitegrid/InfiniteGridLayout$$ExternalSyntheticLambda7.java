package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.ScrollState;
import com.android.systemui.qs.panels.ui.viewmodel.InfiniteGridSnapshotViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class InfiniteGridLayout$$ExternalSyntheticLambda7 implements Function0 {
    public /* synthetic */ InfiniteGridSnapshotViewModel f$0;
    public /* synthetic */ CoroutineScope f$1;
    public /* synthetic */ ScrollState f$2;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        InfiniteGridSnapshotViewModel infiniteGridSnapshotViewModel = this.f$0;
        CoroutineScope coroutineScope = this.f$1;
        ScrollState scrollState = this.f$2;
        infiniteGridSnapshotViewModel.snapshots.clear();
        BuildersKt.launch$default(coroutineScope, null, null, new InfiniteGridLayout$EditTileGrid$dialogDelegate$1$1$1$1(scrollState, null), 3);
        return Unit.INSTANCE;
    }
}
