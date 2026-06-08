package com.android.systemui.touch;

import android.view.View;
import com.android.systemui.touch.TouchInsetManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class TouchInsetManager$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ TouchInsetManager.TouchInsetSession f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                TouchInsetManager touchInsetManager = (TouchInsetManager) this.f$0;
                TouchInsetManager.TouchInsetSession touchInsetSession = this.f$1;
                touchInsetManager.recycleRegions(touchInsetSession);
                touchInsetManager.mSessionRegions.remove(touchInsetSession);
                touchInsetManager.updateTouchInsets();
                break;
            case 1:
                TouchInsetManager.TouchInsetSession touchInsetSession2 = this.f$1;
                View view = (View) this.f$0;
                touchInsetSession2.mTrackedViews.remove(view);
                view.removeOnLayoutChangeListener(touchInsetSession2.mOnLayoutChangeListener);
                view.removeOnAttachStateChangeListener(touchInsetSession2.mAttachListener);
                touchInsetSession2.updateTouchRegions();
                break;
            default:
                TouchInsetManager.TouchInsetSession touchInsetSession3 = this.f$1;
                View view2 = (View) this.f$0;
                touchInsetSession3.mTrackedViews.add(view2);
                view2.addOnAttachStateChangeListener(touchInsetSession3.mAttachListener);
                view2.addOnLayoutChangeListener(touchInsetSession3.mOnLayoutChangeListener);
                touchInsetSession3.updateTouchRegions();
                break;
        }
    }
}
