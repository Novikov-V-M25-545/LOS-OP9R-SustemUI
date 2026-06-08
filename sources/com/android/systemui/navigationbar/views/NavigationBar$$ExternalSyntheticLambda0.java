package com.android.systemui.navigationbar.views;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class NavigationBar$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((NavigationBarView) obj).updateStates();
                break;
            case 1:
                ((NavigationBar) obj).mNavigationBarTransitions.setAutoDim(true);
                break;
            case 2:
                NavigationBarView navigationBarView = (NavigationBarView) ((NavigationBar) obj).mView;
                navigationBarView.mLayoutTransitionsEnabled = true;
                navigationBarView.updateLayoutTransitionsEnabled();
                break;
            default:
                NavigationBar navigationBar = (NavigationBar) obj;
                if (navigationBar.onHomeLongClick(((NavigationBarView) navigationBar.mView).getHomeButton().mCurrentView) && navigationBar.mHomeButtonLongPressHapticEnabled) {
                    ((NavigationBarView) navigationBar.mView).getHomeButton().mCurrentView.performHapticFeedback(0, 1);
                    break;
                }
                break;
        }
    }
}
