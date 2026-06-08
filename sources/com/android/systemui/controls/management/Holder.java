package com.android.systemui.controls.management;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Holder extends RecyclerView.ViewHolder {
    public abstract void bindData(ElementWrapper elementWrapper);

    public void updateFavorite(boolean z) {
    }
}
