package com.android.systemui.shade.domain.interactor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface ShadeLockscreenInteractor {
    void blockExpansionForCurrentTouch();

    void expandToNotifications();

    boolean isExpanded();

    void resetViewGroupFade();

    void resetViews(boolean z);

    void setKeyguardStatusBarAlpha(float f);

    void setOverStretchAmount(float f);

    void setPulsing(boolean z);

    void showAodUi();

    void transitionToExpandedShade(long j);
}
