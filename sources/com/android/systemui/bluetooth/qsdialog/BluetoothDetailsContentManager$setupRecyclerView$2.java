package com.android.systemui.bluetooth.qsdialog;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BluetoothDetailsContentManager$setupRecyclerView$2 extends RecyclerView.ItemDecoration {
    public /* synthetic */ BluetoothDetailsContentManager this$0;

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas canvas, RecyclerView recyclerView) {
        int childAdapterPosition;
        Drawable drawable;
        RecyclerView.Adapter adapter = recyclerView.mAdapter;
        if (adapter == null) {
            return;
        }
        int itemCount = adapter.getItemCount();
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt != null && (childAdapterPosition = RecyclerView.getChildAdapterPosition(childAt)) != -1) {
                BluetoothDetailsContentManager bluetoothDetailsContentManager = this.this$0;
                int i2 = bluetoothDetailsContentManager.lastConnectedDeviceIndex;
                if (childAdapterPosition > i2) {
                    int i3 = i2 + 1;
                    int i4 = itemCount - 1;
                    drawable = (i3 != i4 || bluetoothDetailsContentManager.showSeeAll) ? childAdapterPosition == i3 ? bluetoothDetailsContentManager.entryBackgroundInactiveStart : (childAdapterPosition != i4 || bluetoothDetailsContentManager.showSeeAll) ? bluetoothDetailsContentManager.entryBackgroundInactiveMiddle : bluetoothDetailsContentManager.entryBackgroundInactiveEnd : bluetoothDetailsContentManager.entryBackgroundInactive;
                } else {
                    drawable = i2 == 0 ? bluetoothDetailsContentManager.entryBackgroundActive : childAdapterPosition == 0 ? bluetoothDetailsContentManager.entryBackgroundActiveStart : childAdapterPosition == i2 ? bluetoothDetailsContentManager.entryBackgroundActiveEnd : bluetoothDetailsContentManager.entryBackgroundActiveMiddle;
                }
                if (drawable != null) {
                    drawable.setBounds(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                }
                if (drawable != null) {
                    drawable.draw(canvas);
                }
            }
        }
    }
}
