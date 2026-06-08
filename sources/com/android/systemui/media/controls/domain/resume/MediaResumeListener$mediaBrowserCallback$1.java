package com.android.systemui.media.controls.domain.resume;

import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.pm.PackageManager;
import android.media.MediaDescription;
import android.media.session.MediaSession;
import android.util.Log;
import com.android.systemui.media.controls.domain.pipeline.LegacyMediaDataManagerImpl;
import com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaResumeListener$mediaBrowserCallback$1 extends ResumeMediaBrowser.Callback {
    public /* synthetic */ MediaResumeListener this$0;

    @Override // com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser.Callback
    public final void addTrack(MediaDescription mediaDescription, ComponentName componentName, ResumeMediaBrowser resumeMediaBrowser) {
        MediaSession.Token sessionToken = !resumeMediaBrowser.isBrowserConnected() ? null : resumeMediaBrowser.mMediaBrowser.getSessionToken();
        PendingIntent activity = PendingIntent.getActivity(resumeMediaBrowser.mContext, 0, resumeMediaBrowser.mContext.getPackageManager().getLaunchIntentForPackage(resumeMediaBrowser.mComponentName.getPackageName()), 67108864);
        MediaResumeListener mediaResumeListener = this.this$0;
        PackageManager packageManager = mediaResumeListener.context.getPackageManager();
        CharSequence packageName = componentName.getPackageName();
        MediaResumeListener$getResumeAction$1 mediaResumeListener$getResumeAction$1 = new MediaResumeListener$getResumeAction$1();
        mediaResumeListener$getResumeAction$1.this$0 = mediaResumeListener;
        mediaResumeListener$getResumeAction$1.$componentName = componentName;
        VarHandle.storeStoreFence();
        try {
            packageName = packageManager.getApplicationLabel(packageManager.getApplicationInfo(componentName.getPackageName(), 0));
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("MediaResumeListener", "Error getting package information", e);
        }
        if (Log.isLoggable("MediaResumeListener", 3)) {
            Log.d("MediaResumeListener", "Adding resume controls for " + resumeMediaBrowser.mUserId + ": " + mediaDescription);
        }
        LegacyMediaDataManagerImpl legacyMediaDataManagerImpl = mediaResumeListener.mediaDataManager;
        LegacyMediaDataManagerImpl legacyMediaDataManagerImpl2 = legacyMediaDataManagerImpl != null ? legacyMediaDataManagerImpl : null;
        int i = resumeMediaBrowser.mUserId;
        sessionToken.getClass();
        String string = packageName.toString();
        activity.getClass();
        legacyMediaDataManagerImpl2.addResumptionControls(i, mediaDescription, mediaResumeListener$getResumeAction$1, sessionToken, string, activity, componentName.getPackageName());
    }
}
