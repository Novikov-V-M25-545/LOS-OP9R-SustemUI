package com.android.systemui.util.time;

import android.content.Context;
import android.text.format.DateFormat;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class DateFormatUtil {
    public Context mContext;
    public UserTracker mUserTracker;

    public final boolean is24HourFormat() {
        return DateFormat.is24HourFormat(this.mContext, ((UserTrackerImpl) this.mUserTracker).getUserId());
    }
}
