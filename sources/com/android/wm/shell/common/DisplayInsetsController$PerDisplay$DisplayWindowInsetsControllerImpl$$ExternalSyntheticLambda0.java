package com.android.wm.shell.common;

import android.content.res.Resources;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.InsetsState;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayInsetsController;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DisplayInsetsController.PerDisplay.DisplayWindowInsetsControllerImpl f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ DisplayInsetsController$PerDisplay$DisplayWindowInsetsControllerImpl$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                DisplayInsetsController.PerDisplay perDisplay = DisplayInsetsController.PerDisplay.this;
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) perDisplay.this$0.mListeners.get(perDisplay.mDisplayId);
                if (copyOnWriteArrayList != null) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((DisplayInsetsController.OnInsetsChangedListener) it.next()).getClass();
                    }
                    break;
                }
                break;
            default:
                DisplayInsetsController.PerDisplay.DisplayWindowInsetsControllerImpl displayWindowInsetsControllerImpl = this.f$0;
                InsetsState insetsState = (InsetsState) this.f$1;
                DisplayInsetsController.PerDisplay perDisplay2 = DisplayInsetsController.PerDisplay.this;
                DisplayInsetsController displayInsetsController = perDisplay2.this$0;
                SparseArray sparseArray = displayInsetsController.mListeners;
                int i = perDisplay2.mDisplayId;
                CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) sparseArray.get(i);
                if (copyOnWriteArrayList2 != null || !displayInsetsController.mGlobalListeners.isEmpty()) {
                    DisplayController displayController = displayInsetsController.mDisplayController;
                    displayController.getClass();
                    Rect rect = new Rect();
                    Rect rect2 = new Rect();
                    DisplayLayout displayLayout = displayController.getDisplayLayout(i);
                    if (displayLayout != null) {
                        displayLayout.getStableBounds(rect);
                    }
                    DisplayController.DisplayRecord displayRecord = (DisplayController.DisplayRecord) displayController.mDisplays.get(i);
                    if (displayRecord != null) {
                        displayRecord.mInsetsState = insetsState;
                        DisplayLayout displayLayout2 = displayRecord.mDisplayLayout;
                        Resources resources = displayRecord.mContext.getResources();
                        displayLayout2.mInsetsState = insetsState;
                        displayLayout2.recalcInsets(resources);
                    }
                    DisplayLayout displayLayout3 = displayController.getDisplayLayout(i);
                    if (displayLayout3 != null) {
                        displayLayout3.getStableBounds(rect2);
                    }
                    if (!rect.equals(rect2)) {
                        for (int i2 = 0; i2 < displayController.mDisplayChangedListeners.size(); i2++) {
                            ((DisplayController.OnDisplaysChangedListener) displayController.mDisplayChangedListeners.get(i2)).onStableInsetsChanging(displayLayout, i);
                        }
                    }
                    Iterator it2 = displayInsetsController.mGlobalListeners.iterator();
                    while (it2.hasNext()) {
                        ((DisplayInsetsController.OnInsetsChangedListener) it2.next()).insetsChanged(i, insetsState);
                    }
                    if (copyOnWriteArrayList2 != null) {
                        Iterator it3 = copyOnWriteArrayList2.iterator();
                        while (it3.hasNext()) {
                            ((DisplayInsetsController.OnInsetsChangedListener) it3.next()).insetsChanged(i, insetsState);
                        }
                    }
                }
                break;
        }
    }
}
