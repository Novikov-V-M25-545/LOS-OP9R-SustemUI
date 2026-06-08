package com.android.systemui.screenrecord;

import android.content.res.Resources;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class RecordingServiceStrings {
    public final Resources res;

    public RecordingServiceStrings(Resources resources) {
        this.res = resources;
    }

    public String getBackgroundProcessingLabel() {
        return this.res.getString(R.string.screenrecord_background_processing_label);
    }

    public String getOngoingRecording() {
        return this.res.getString(R.string.screenrecord_ongoing_screen_only);
    }

    public String getSaveError() {
        return this.res.getString(R.string.screenrecord_save_error);
    }

    public String getSaveTitle() {
        return this.res.getString(R.string.screenrecord_save_title);
    }

    public String getStartError() {
        return this.res.getString(R.string.screenrecord_start_error);
    }

    public String getTitle() {
        return this.res.getString(R.string.screenrecord_title);
    }
}
