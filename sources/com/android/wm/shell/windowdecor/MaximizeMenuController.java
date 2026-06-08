package com.android.wm.shell.windowdecor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface MaximizeMenuController {
    void createMaximizeMenu();

    boolean isMaximizeMenuActive();

    void onMaximizeButtonHoverEnter();

    void onMaximizeButtonHoverExit();

    void onMaximizeHoverStateChanged();

    void setAppHeaderMaximizeButtonHovered(boolean z);
}
