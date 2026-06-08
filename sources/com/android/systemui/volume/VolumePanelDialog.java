package com.android.systemui.volume;

import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.util.HashSet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class VolumePanelDialog extends SystemUIDialog implements LifecycleOwner {
    public final HashSet mLoadedSlices;

    public abstract boolean removeSliceLiveData(Uri uri);
}
