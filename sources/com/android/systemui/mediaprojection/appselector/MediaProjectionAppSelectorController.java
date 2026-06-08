package com.android.systemui.mediaprojection.appselector;

import android.content.ComponentName;
import android.os.UserHandle;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.mediaprojection.appselector.data.ActivityTaskManagerThumbnailLoader;
import com.android.systemui.mediaprojection.appselector.data.RecentTaskListProvider;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDevicePolicyResolver;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaProjectionAppSelectorController {
    public ComponentName appSelectorComponentName;
    public String callerPackageName;
    public ScreenCaptureDevicePolicyResolver devicePolicyResolver;
    public int hostUid;
    public UserHandle hostUserHandle;
    public boolean isFirstStart;
    public MediaProjectionMetricsLogger logger;
    public RecentTaskListProvider recentTaskListProvider;
    public CoroutineScope scope;
    public ActivityTaskManagerThumbnailLoader thumbnailLoader;
    public MediaProjectionAppSelectorView view;
}
