package com.android.systemui.statusbar.pipeline.shared.ui.binder;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ModernStatusBarViewBinding {
    boolean getShouldIconBeVisible();

    boolean isCollecting();

    void onDecorTintChanged(int i);

    void onIconTintChanged(int i, int i2);

    void onVisibilityStateChanged(int i);
}
