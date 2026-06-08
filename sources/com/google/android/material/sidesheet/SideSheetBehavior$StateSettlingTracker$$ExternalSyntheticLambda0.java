package com.google.android.material.sidesheet;

import androidx.customview.widget.ViewDragHelper;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SideSheetBehavior$StateSettlingTracker$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SideSheetBehavior.StateSettlingTracker f$0;

    @Override // java.lang.Runnable
    public final void run() {
        SideSheetBehavior.StateSettlingTracker stateSettlingTracker = this.f$0;
        stateSettlingTracker.isContinueSettlingRunnablePosted = false;
        SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
        ViewDragHelper viewDragHelper = sideSheetBehavior.viewDragHelper;
        if (viewDragHelper != null && viewDragHelper.continueSettling()) {
            stateSettlingTracker.continueSettlingToState(stateSettlingTracker.targetState);
        } else if (sideSheetBehavior.state == 2) {
            sideSheetBehavior.setStateInternal(stateSettlingTracker.targetState);
        }
    }
}
