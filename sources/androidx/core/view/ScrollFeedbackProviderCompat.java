package androidx.core.view;

import android.view.ScrollFeedbackProvider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ScrollFeedbackProviderCompat {
    public ScrollFeedbackProviderApi35Impl mImpl;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ScrollFeedbackProviderApi35Impl {
        public ScrollFeedbackProvider mProvider;
    }

    public final void onScrollLimit(int i, int i2, int i3, boolean z) {
        this.mImpl.mProvider.onScrollLimit(i, i2, i3, z);
    }
}
