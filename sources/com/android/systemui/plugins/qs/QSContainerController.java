package com.android.systemui.plugins.qs;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public interface QSContainerController {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class DefaultImpls {
        @Deprecated
        public static void setCustomizerShowing(QSContainerController qSContainerController, boolean z) {
            QSContainerController.super.setCustomizerShowing(z);
        }
    }

    void setCustomizerAnimating(boolean z);

    default void setCustomizerShowing(boolean z) {
        setCustomizerShowing(z, 0L);
    }

    void setCustomizerShowing(boolean z, long j);

    void setDetailShowing(boolean z);
}
