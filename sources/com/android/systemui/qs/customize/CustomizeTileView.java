package com.android.systemui.qs.customize;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.qs.tileimpl.QSTileViewImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomizeTileView extends QSTileViewImpl {
    public boolean showAppLabel;
    public boolean showSideView;

    @Override // com.android.systemui.qs.tileimpl.QSTileViewImpl
    public final boolean animationsEnabled() {
        return false;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileViewImpl
    public final void handleStateChanged(QSTile.State state) {
        super.handleStateChanged(state);
        TextView textView = this.secondaryLabel;
        if (textView == null) {
            textView = null;
        }
        textView.setVisibility((!this.showAppLabel || TextUtils.isEmpty(state.secondaryLabel)) ? 8 : 0);
        if (this.showSideView) {
            return;
        }
        ViewGroup viewGroup = this.sideView;
        (viewGroup != null ? viewGroup : null).setVisibility(8);
    }

    @Override // android.view.View
    public final boolean isLongClickable() {
        return false;
    }
}
