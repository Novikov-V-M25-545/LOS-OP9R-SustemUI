package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewParent;
import androidx.compose.foundation.content.MediaType$$ExternalSyntheticOutline0;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class SideSheetBehavior$$ExternalSyntheticLambda0 implements AccessibilityViewCommand {
    public /* synthetic */ SideSheetBehavior f$0;
    public /* synthetic */ int f$1;

    @Override // androidx.core.view.accessibility.AccessibilityViewCommand
    public final boolean perform(View view) {
        SideSheetBehavior sideSheetBehavior = this.f$0;
        int i = this.f$1;
        sideSheetBehavior.getClass();
        if (i == 1 || i == 2) {
            throw new IllegalArgumentException(MediaType$$ExternalSyntheticOutline0.m(new StringBuilder("STATE_"), i == 1 ? "DRAGGING" : "SETTLING", " should not be set externally."));
        }
        WeakReference weakReference = sideSheetBehavior.viewRef;
        if (weakReference == null || weakReference.get() == null) {
            sideSheetBehavior.setStateInternal(i);
        } else {
            View view2 = (View) sideSheetBehavior.viewRef.get();
            SideSheetBehavior$$ExternalSyntheticLambda1 sideSheetBehavior$$ExternalSyntheticLambda1 = new SideSheetBehavior$$ExternalSyntheticLambda1();
            sideSheetBehavior$$ExternalSyntheticLambda1.f$0 = sideSheetBehavior;
            sideSheetBehavior$$ExternalSyntheticLambda1.f$1 = i;
            VarHandle.storeStoreFence();
            ViewParent parent = view2.getParent();
            if (parent != null && parent.isLayoutRequested() && view2.isAttachedToWindow()) {
                view2.post(sideSheetBehavior$$ExternalSyntheticLambda1);
            } else {
                sideSheetBehavior$$ExternalSyntheticLambda1.run();
            }
        }
        return true;
    }
}
