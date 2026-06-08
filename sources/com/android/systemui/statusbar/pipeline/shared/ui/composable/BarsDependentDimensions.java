package com.android.systemui.statusbar.pipeline.shared.ui.composable;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BarsDependentDimensions {
    public final long barBaseHeight;
    public final long barsHorizontalPadding;
    public final long totalWidth;

    public BarsDependentDimensions(long j, long j2, long j3) {
        this.totalWidth = j;
        this.barsHorizontalPadding = j2;
        this.barBaseHeight = j3;
    }
}
