package com.android.wm.shell.onehanded;

import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class OneHandedState$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ int f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f$0;
        OneHandedTutorialHandler oneHandedTutorialHandler = (OneHandedTutorialHandler) obj;
        oneHandedTutorialHandler.mCurrentState = i;
        oneHandedTutorialHandler.mBackgroundWindowManager.mCurrentState = i;
        if (i != 0) {
            if (i == 1) {
                oneHandedTutorialHandler.createViewAndAttachToWindow(oneHandedTutorialHandler.mContext);
                oneHandedTutorialHandler.updateThemeColor();
                oneHandedTutorialHandler.setupAlphaTransition(true);
                return;
            } else if (i == 2) {
                oneHandedTutorialHandler.checkTransitionEnd();
                oneHandedTutorialHandler.setupAlphaTransition(false);
                return;
            } else if (i != 3) {
                return;
            }
        }
        oneHandedTutorialHandler.checkTransitionEnd();
        oneHandedTutorialHandler.removeTutorialFromWindowManager();
    }
}
