package com.android.systemui.controls.ui;

import android.widget.ListView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ControlsUiControllerImpl$showControlsView$3$2$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OverflowMenuAdapter overflowMenuAdapter = ((ControlsUiControllerImpl) this.this$0).overflowMenuAdapter;
                if (overflowMenuAdapter != null) {
                    overflowMenuAdapter.notifyDataSetChanged();
                }
                break;
            case 1:
                ListView listView = ((ControlsPopupMenu) this.this$0).getListView();
                if (listView != null) {
                    listView.requestAccessibilityFocus();
                }
                break;
            default:
                ListView listView2 = ((ControlsPopupMenu) this.this$0).getListView();
                if (listView2 != null) {
                    listView2.requestAccessibilityFocus();
                }
                break;
        }
    }
}
