package com.android.systemui.media.dialog;

import android.content.Context;
import com.android.settingslib.Utils;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaOutputColorSchemeLegacySystem extends MediaOutputColorSchemeLegacy {
    public Context mContext;

    @Override // com.android.systemui.media.dialog.MediaOutputColorSchemeLegacy
    public final int getColorButtonBackground() {
        return Utils.getColorStateListDefaultColor(R.color.media_dialog_button_background, this.mContext);
    }

    @Override // com.android.systemui.media.dialog.MediaOutputColorSchemeLegacy
    public final int getColorItemContent() {
        return Utils.getColorStateListDefaultColor(R.color.media_dialog_item_main_content, this.mContext);
    }
}
