package com.android.systemui.media.controls.domain.resume;

import android.content.ComponentName;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaResumeListener$getResumeAction$1 implements Runnable {
    public /* synthetic */ ComponentName $componentName;
    public /* synthetic */ MediaResumeListener this$0;

    @Override // java.lang.Runnable
    public final void run() {
        MediaResumeListener mediaResumeListener = this.this$0;
        mediaResumeListener.setMediaBrowser(mediaResumeListener.mediaBrowserFactory.create(null, this.$componentName, mediaResumeListener.currentUserId));
        ResumeMediaBrowser resumeMediaBrowser = this.this$0.mediaBrowser;
        if (resumeMediaBrowser != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("android.service.media.extra.RECENT", true);
            MediaBrowserFactory mediaBrowserFactory = resumeMediaBrowser.mBrowserFactory;
            ComponentName componentName = resumeMediaBrowser.mComponentName;
            ResumeMediaBrowser.AnonymousClass2 anonymousClass2 = new ResumeMediaBrowser.AnonymousClass2(resumeMediaBrowser, 1);
            mediaBrowserFactory.getClass();
            resumeMediaBrowser.connectBrowser(new MediaBrowser(mediaBrowserFactory.mContext, componentName, anonymousClass2, bundle), "restart");
        }
    }
}
