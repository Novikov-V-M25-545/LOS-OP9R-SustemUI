package com.android.systemui.controls.management;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsProviderSelectorActivity$onStart$3$1 extends RecyclerView.AdapterDataObserver {
    public boolean hasAnimated;
    public /* synthetic */ ControlsProviderSelectorActivity this$0;

    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
    public final void onChanged() {
        if (this.hasAnimated) {
            return;
        }
        this.hasAnimated = true;
        RecyclerView recyclerView = this.this$0.recyclerView;
        if (recyclerView == null) {
            recyclerView = null;
        }
        ControlsAnimations.enterAnimation(recyclerView).start();
    }
}
