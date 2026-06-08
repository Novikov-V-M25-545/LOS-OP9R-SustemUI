package com.android.systemui.accessibility;

import android.graphics.Rect;
import android.view.ViewPropertyAnimator;
import java.lang.invoke.VarHandle;
import java.util.Collections;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MagnificationModeSwitch$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MagnificationModeSwitch f$0;

    public /* synthetic */ MagnificationModeSwitch$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        MagnificationModeSwitch magnificationModeSwitch = this.f$0;
        switch (i) {
            case 0:
                Rect draggableWindowBounds = magnificationModeSwitch.getDraggableWindowBounds();
                if (!magnificationModeSwitch.mDraggableWindowBounds.equals(draggableWindowBounds)) {
                    magnificationModeSwitch.mDraggableWindowBounds.set(draggableWindowBounds);
                    magnificationModeSwitch.stickToScreenEdge(magnificationModeSwitch.mToLeftScreenEdge);
                    break;
                }
                break;
            case 1:
                ViewPropertyAnimator duration = magnificationModeSwitch.mImageView.animate().alpha(0.0f).setDuration(300L);
                MagnificationModeSwitch$$ExternalSyntheticLambda2 magnificationModeSwitch$$ExternalSyntheticLambda2 = new MagnificationModeSwitch$$ExternalSyntheticLambda2(4);
                magnificationModeSwitch$$ExternalSyntheticLambda2.f$0 = magnificationModeSwitch;
                VarHandle.storeStoreFence();
                duration.withEndAction(magnificationModeSwitch$$ExternalSyntheticLambda2).start();
                magnificationModeSwitch.mIsFadeOutAnimating = true;
                break;
            case 2:
                magnificationModeSwitch.mImageView.setSystemGestureExclusionRects(Collections.singletonList(new Rect(0, 0, magnificationModeSwitch.mImageView.getWidth(), magnificationModeSwitch.mImageView.getHeight())));
                break;
            case 3:
                magnificationModeSwitch.mImageView.animate().alpha(1.0f).setDuration(300L).start();
                break;
            default:
                magnificationModeSwitch.removeButton();
                break;
        }
    }
}
