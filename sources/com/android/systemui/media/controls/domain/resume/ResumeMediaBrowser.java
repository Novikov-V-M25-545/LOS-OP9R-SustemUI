package com.android.systemui.media.controls.domain.resume;

import android.content.ComponentName;
import android.content.Context;
import android.media.MediaDescription;
import android.media.browse.MediaBrowser;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ResumeMediaBrowser {
    public MediaBrowserFactory mBrowserFactory;
    public Callback mCallback;
    public ComponentName mComponentName;
    public AnonymousClass2 mConnectionCallback;
    public Context mContext;
    public ResumeMediaBrowserLogger mLogger;
    public MediaBrowser mMediaBrowser;
    public MediaController mMediaController;
    public SessionDestroyCallback mMediaControllerCallback;
    public AnonymousClass1 mSubscriptionCallback;
    public int mUserId;

    /* JADX INFO: renamed from: com.android.systemui.media.controls.domain.resume.ResumeMediaBrowser$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 extends MediaBrowser.ConnectionCallback {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ ResumeMediaBrowser this$0;

        public /* synthetic */ AnonymousClass2(ResumeMediaBrowser resumeMediaBrowser, int i) {
            this.$r8$classId = i;
            this.this$0 = resumeMediaBrowser;
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public final void onConnected() {
            switch (this.$r8$classId) {
                case 0:
                    Log.d("ResumeMediaBrowser", "Service connected for " + this.this$0.mComponentName);
                    this.this$0.updateMediaController();
                    if (this.this$0.isBrowserConnected()) {
                        String root = this.this$0.mMediaBrowser.getRoot();
                        if (!TextUtils.isEmpty(root)) {
                            Callback callback = this.this$0.mCallback;
                            if (callback != null) {
                                callback.onConnected();
                            }
                            ResumeMediaBrowser resumeMediaBrowser = this.this$0;
                            MediaBrowser mediaBrowser = resumeMediaBrowser.mMediaBrowser;
                            if (mediaBrowser != null) {
                                mediaBrowser.subscribe(root, resumeMediaBrowser.mSubscriptionCallback);
                            }
                        }
                    }
                    Callback callback2 = this.this$0.mCallback;
                    if (callback2 != null) {
                        callback2.onError();
                    }
                    this.this$0.disconnect();
                    break;
                default:
                    Log.d("ResumeMediaBrowser", "Connected for restart " + this.this$0.mMediaBrowser.isConnected());
                    this.this$0.updateMediaController();
                    if (!this.this$0.isBrowserConnected()) {
                        Callback callback3 = this.this$0.mCallback;
                        if (callback3 != null) {
                            callback3.onError();
                        }
                        this.this$0.disconnect();
                    } else {
                        MediaController mediaControllerCreateMediaController = this.this$0.createMediaController(this.this$0.mMediaBrowser.getSessionToken());
                        mediaControllerCreateMediaController.getTransportControls();
                        mediaControllerCreateMediaController.getTransportControls().prepare();
                        mediaControllerCreateMediaController.getTransportControls().play();
                        Callback callback4 = this.this$0.mCallback;
                        if (callback4 != null) {
                            callback4.onConnected();
                        }
                    }
                    break;
            }
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public final void onConnectionFailed() {
            switch (this.$r8$classId) {
                case 0:
                    Log.d("ResumeMediaBrowser", "Connection failed for " + this.this$0.mComponentName);
                    Callback callback = this.this$0.mCallback;
                    if (callback != null) {
                        callback.onError();
                    }
                    this.this$0.disconnect();
                    break;
                default:
                    Callback callback2 = this.this$0.mCallback;
                    if (callback2 != null) {
                        callback2.onError();
                    }
                    this.this$0.disconnect();
                    break;
            }
        }

        @Override // android.media.browse.MediaBrowser.ConnectionCallback
        public final void onConnectionSuspended() {
            switch (this.$r8$classId) {
                case 0:
                    Log.d("ResumeMediaBrowser", "Connection suspended for " + this.this$0.mComponentName);
                    Callback callback = this.this$0.mCallback;
                    if (callback != null) {
                        callback.onError();
                    }
                    this.this$0.disconnect();
                    break;
                default:
                    Callback callback2 = this.this$0.mCallback;
                    if (callback2 != null) {
                        callback2.onError();
                    }
                    this.this$0.disconnect();
                    break;
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SessionDestroyCallback extends MediaController.Callback {
        public SessionDestroyCallback() {
        }

        @Override // android.media.session.MediaController.Callback
        public final void onSessionDestroyed() {
            ResumeMediaBrowser resumeMediaBrowser = ResumeMediaBrowser.this;
            ResumeMediaBrowserLogger resumeMediaBrowserLogger = resumeMediaBrowser.mLogger;
            boolean zIsBrowserConnected = resumeMediaBrowser.isBrowserConnected();
            ComponentName componentName = ResumeMediaBrowser.this.mComponentName;
            LogBuffer logBuffer = resumeMediaBrowserLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("MediaBrowser", LogLevel.DEBUG, new ResumeMediaBrowserLogger$$ExternalSyntheticLambda0(2), null);
            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
            logMessageImpl.bool1 = zIsBrowserConnected;
            logMessageImpl.str1 = componentName.toShortString();
            logBuffer.commit(logMessageObtain);
            ResumeMediaBrowser.this.disconnect();
        }
    }

    public final void connectBrowser(MediaBrowser mediaBrowser, String str) {
        ResumeMediaBrowserLogger resumeMediaBrowserLogger = this.mLogger;
        ComponentName componentName = this.mComponentName;
        LogBuffer logBuffer = resumeMediaBrowserLogger.buffer;
        LogMessage logMessageObtain = logBuffer.obtain("MediaBrowser", LogLevel.DEBUG, new ResumeMediaBrowserLogger$$ExternalSyntheticLambda0(0), null);
        LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
        logMessageImpl.str1 = componentName.toShortString();
        logMessageImpl.str2 = str;
        logBuffer.commit(logMessageObtain);
        disconnect();
        this.mMediaBrowser = mediaBrowser;
        mediaBrowser.connect();
        updateMediaController();
    }

    public MediaController createMediaController(MediaSession.Token token) {
        return new MediaController(this.mContext, token);
    }

    public final void disconnect() {
        if (this.mMediaBrowser != null) {
            ResumeMediaBrowserLogger resumeMediaBrowserLogger = this.mLogger;
            ComponentName componentName = this.mComponentName;
            LogBuffer logBuffer = resumeMediaBrowserLogger.buffer;
            LogMessage logMessageObtain = logBuffer.obtain("MediaBrowser", LogLevel.DEBUG, new ResumeMediaBrowserLogger$$ExternalSyntheticLambda0(1), null);
            ((LogMessageImpl) logMessageObtain).str1 = componentName.toShortString();
            logBuffer.commit(logMessageObtain);
            this.mMediaBrowser.disconnect();
        }
        this.mMediaBrowser = null;
        updateMediaController();
    }

    public final boolean isBrowserConnected() {
        MediaBrowser mediaBrowser = this.mMediaBrowser;
        return mediaBrowser != null && mediaBrowser.isConnected();
    }

    public final void updateMediaController() {
        SessionDestroyCallback sessionDestroyCallback = this.mMediaControllerCallback;
        MediaController mediaController = this.mMediaController;
        MediaSession.Token sessionToken = mediaController != null ? mediaController.getSessionToken() : null;
        MediaSession.Token sessionToken2 = !isBrowserConnected() ? null : this.mMediaBrowser.getSessionToken();
        if (sessionToken == null && sessionToken2 == null) {
            return;
        }
        if (sessionToken == null || !sessionToken.equals(sessionToken2)) {
            MediaController mediaController2 = this.mMediaController;
            if (mediaController2 != null) {
                mediaController2.unregisterCallback(sessionDestroyCallback);
            }
            if (sessionToken2 == null) {
                this.mMediaController = null;
                return;
            }
            MediaController mediaControllerCreateMediaController = createMediaController(sessionToken2);
            this.mMediaController = mediaControllerCreateMediaController;
            mediaControllerCreateMediaController.registerCallback(sessionDestroyCallback);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Callback {
        public abstract void addTrack(MediaDescription mediaDescription, ComponentName componentName, ResumeMediaBrowser resumeMediaBrowser);

        public void onConnected() {
        }

        public void onError() {
        }
    }
}
