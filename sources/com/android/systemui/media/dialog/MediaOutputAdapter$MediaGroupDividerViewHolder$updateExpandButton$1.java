package com.android.systemui.media.dialog;

import android.view.View;
import com.android.systemui.media.dialog.MediaOutputAdapter;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputAdapter$MediaGroupDividerViewHolder$updateExpandButton$1 implements View.OnClickListener {
    public /* synthetic */ MediaOutputAdapter.MediaGroupDividerViewHolder this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MediaOutputAdapter mediaOutputAdapter = MediaOutputAdapter.this;
        mediaOutputAdapter.mController.mIsGroupListCollapsed = !r2.mIsGroupListCollapsed;
        mediaOutputAdapter.updateItems();
    }
}
