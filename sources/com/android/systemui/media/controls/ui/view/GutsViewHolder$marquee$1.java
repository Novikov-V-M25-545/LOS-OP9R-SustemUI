package com.android.systemui.media.controls.ui.view;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class GutsViewHolder$marquee$1 implements Runnable {
    public /* synthetic */ boolean $start;
    public /* synthetic */ GutsViewHolder this$0;

    @Override // java.lang.Runnable
    public final void run() {
        this.this$0.gutsText.setSelected(this.$start);
    }
}
