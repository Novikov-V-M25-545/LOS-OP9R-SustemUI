package androidx.constraintlayout.motion.widget;

import android.view.View;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewTransition$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ViewTransition f$0;
    public /* synthetic */ View[] f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ViewTransition viewTransition = this.f$0;
        View[] viewArr = this.f$1;
        if (viewTransition.mSetsTag != -1) {
            for (View view : viewArr) {
                view.setTag(viewTransition.mSetsTag, Long.valueOf(System.nanoTime()));
            }
        }
        if (viewTransition.mClearsTag != -1) {
            for (View view2 : viewArr) {
                view2.setTag(viewTransition.mClearsTag, null);
            }
        }
    }
}
