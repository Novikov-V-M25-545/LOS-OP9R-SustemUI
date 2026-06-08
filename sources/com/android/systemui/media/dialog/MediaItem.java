package com.android.systemui.media.dialog;

import com.android.settingslib.media.MediaDevice;
import java.util.Optional;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaItem {
    public final boolean mHasTopSeparator;
    public final boolean mIsExpandableDivider;
    public final Optional mMediaDeviceOptional;
    public final int mMediaItemType;
    public final String mTitle;

    public MediaItem(MediaDevice mediaDevice, String str, int i, boolean z) {
        this(mediaDevice, str, i, z, false, false);
    }

    public MediaItem(MediaDevice mediaDevice, String str, int i, boolean z, boolean z2, boolean z3) {
        this.mMediaDeviceOptional = Optional.ofNullable(mediaDevice);
        this.mTitle = str;
        this.mMediaItemType = i;
        this.mIsExpandableDivider = z2;
        this.mHasTopSeparator = z3;
    }
}
