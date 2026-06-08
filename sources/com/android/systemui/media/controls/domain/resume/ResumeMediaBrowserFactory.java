package com.android.systemui.media.controls.domain.resume;

import android.content.ComponentName;
import android.content.Context;
import android.media.MediaDescription;
import android.media.browse.MediaBrowser;
import android.os.Bundle;
import android.util.Log;
import com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser;
import com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser.SessionDestroyCallback;
import java.lang.invoke.VarHandle;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ResumeMediaBrowserFactory {
    public MediaBrowserFactory mBrowserFactory;
    public Context mContext;
    public ResumeMediaBrowserLogger mLogger;

    /* JADX WARN: Type inference failed for: r3v1, types: [com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser$1] */
    public final ResumeMediaBrowser create(ResumeMediaBrowser.Callback callback, ComponentName componentName, int i) {
        Context context = this.mContext;
        MediaBrowserFactory mediaBrowserFactory = this.mBrowserFactory;
        ResumeMediaBrowserLogger resumeMediaBrowserLogger = this.mLogger;
        final ResumeMediaBrowser resumeMediaBrowser = new ResumeMediaBrowser();
        resumeMediaBrowser.mMediaControllerCallback = resumeMediaBrowser.new SessionDestroyCallback();
        resumeMediaBrowser.mSubscriptionCallback = new MediaBrowser.SubscriptionCallback() { // from class: com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser.1
            public AnonymousClass1() {
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onChildrenLoaded(String str, List list) {
                ResumeMediaBrowser resumeMediaBrowser2;
                MediaBrowser mediaBrowser;
                if (list.size() == 0) {
                    Log.d("ResumeMediaBrowser", "No children found for " + ResumeMediaBrowser.this.mComponentName);
                    Callback callback2 = ResumeMediaBrowser.this.mCallback;
                    if (callback2 != null) {
                        callback2.onError();
                    }
                } else {
                    MediaBrowser.MediaItem mediaItem = (MediaBrowser.MediaItem) list.get(0);
                    MediaDescription description = mediaItem.getDescription();
                    if (!mediaItem.isPlayable() || (mediaBrowser = (resumeMediaBrowser2 = ResumeMediaBrowser.this).mMediaBrowser) == null) {
                        Log.d("ResumeMediaBrowser", "Child found but not playable for " + ResumeMediaBrowser.this.mComponentName);
                        Callback callback3 = ResumeMediaBrowser.this.mCallback;
                        if (callback3 != null) {
                            callback3.onError();
                        }
                    } else {
                        Callback callback4 = resumeMediaBrowser2.mCallback;
                        if (callback4 != null) {
                            callback4.addTrack(description, mediaBrowser.getServiceComponent(), ResumeMediaBrowser.this);
                        }
                    }
                }
                ResumeMediaBrowser.this.disconnect();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(String str) {
                Log.d("ResumeMediaBrowser", "Subscribe error for " + ResumeMediaBrowser.this.mComponentName + ": " + str);
                Callback callback2 = ResumeMediaBrowser.this.mCallback;
                if (callback2 != null) {
                    callback2.onError();
                }
                ResumeMediaBrowser.this.disconnect();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public final void onError(String str, Bundle bundle) {
                Log.d("ResumeMediaBrowser", "Subscribe error for " + ResumeMediaBrowser.this.mComponentName + ": " + str + ", options: " + bundle);
                Callback callback2 = ResumeMediaBrowser.this.mCallback;
                if (callback2 != null) {
                    callback2.onError();
                }
                ResumeMediaBrowser.this.disconnect();
            }
        };
        resumeMediaBrowser.mConnectionCallback = new ResumeMediaBrowser.AnonymousClass2(resumeMediaBrowser, 0);
        resumeMediaBrowser.mContext = context;
        resumeMediaBrowser.mCallback = callback;
        resumeMediaBrowser.mComponentName = componentName;
        resumeMediaBrowser.mBrowserFactory = mediaBrowserFactory;
        resumeMediaBrowser.mLogger = resumeMediaBrowserLogger;
        resumeMediaBrowser.mUserId = i;
        VarHandle.storeStoreFence();
        return resumeMediaBrowser;
    }
}
