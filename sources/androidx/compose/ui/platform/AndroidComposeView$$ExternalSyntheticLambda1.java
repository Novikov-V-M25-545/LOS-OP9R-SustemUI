package androidx.compose.ui.platform;

import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AndroidComposeView$$ExternalSyntheticLambda1 implements ViewTreeObserver.OnScrollChangedListener {
    public /* synthetic */ AndroidComposeView f$0;

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        this.f$0.updatePositionCacheAndDispatch();
    }
}
