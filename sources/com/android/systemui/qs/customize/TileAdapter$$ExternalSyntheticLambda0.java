package com.android.systemui.qs.customize;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TileAdapter$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ TileAdapter f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        TileAdapter tileAdapter = this.f$0;
        int i = this.f$1;
        RecyclerView recyclerView = tileAdapter.mRecyclerView;
        if (recyclerView != null) {
            recyclerView.smoothScrollToPosition(i);
        }
    }
}
