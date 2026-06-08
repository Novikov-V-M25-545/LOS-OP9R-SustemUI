package com.android.launcher3.icons;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ComponentInfo;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.core.os.BuildCompat;
import com.android.wm.shell.R;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class IconProvider {
    public static final boolean ATLEAST_T;
    public final ComponentName mCalendar;
    public final ComponentName mClock;
    public final Context mContext;

    static {
        int i = BuildCompat.$r8$clinit;
        ATLEAST_T = true;
    }

    public IconProvider(Context context) {
        this.mContext = context;
        String string = context.getString(R.string.calendar_component_name);
        this.mCalendar = TextUtils.isEmpty(string) ? null : ComponentName.unflattenFromString(string);
        String string2 = context.getString(R.string.clock_component_name);
        this.mClock = TextUtils.isEmpty(string2) ? null : ComponentName.unflattenFromString(string2);
    }

    public final Drawable getIcon(ComponentInfo componentInfo) {
        return getIcon(componentInfo, this.mContext.getResources().getConfiguration().densityDpi);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd A[Catch: NameNotFoundException | NotFoundException -> 0x00d5, NameNotFoundException | NotFoundException -> 0x00d5, TRY_ENTER, TRY_LEAVE, TryCatch #0 {NameNotFoundException | NotFoundException -> 0x00d5, blocks: (B:40:0x00b5, B:42:0x00c1, B:44:0x00c5, B:47:0x00cd, B:47:0x00cd, B:49:0x00d1, B:49:0x00d1), top: B:61:0x00b5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.drawable.Drawable getIcon(android.content.pm.ComponentInfo r9, int r10) {
        /*
            Method dump skipped, instruction units count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.launcher3.icons.IconProvider.getIcon(android.content.pm.ComponentInfo, int):android.graphics.drawable.Drawable");
    }
}
