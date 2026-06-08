package com.android.settingslib.volume;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.AppId;
import android.media.MediaMetadata;
import android.media.MediaRouter2;
import android.media.RoutingSessionInfo;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.media.session.MediaSessionManager;
import android.media.session.PlaybackState;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline0;
import androidx.fragment.app.FragmentManagerViewModel$$ExternalSyntheticOutline0;
import com.android.systemui.volume.VolumeDialogControllerImpl;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class MediaSessions {
    public static final String TAG;
    public final VolumeDialogControllerImpl.MediaSessionsCallbacks mCallbacks;
    public final Context mContext;
    public final H mHandler;
    public final HandlerExecutor mHandlerExecutor;
    public boolean mInit;
    public final MediaSessionManager mMgr;
    public final Map mRecords;
    public final MediaSessions$mRemoteSessionCallback$1 mRemoteSessionCallback;
    public final MediaSessions$mSessionsListener$1 mSessionsListener;
    public final Map proxyRouters;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class H extends Handler {
        public H(Looper looper) {
            super(looper);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            int i = message.what;
            MediaSessions mediaSessions = MediaSessions.this;
            if (i == 1) {
                MediaSessions.access$onActiveSessionsUpdatedH(mediaSessions, mediaSessions.mMgr.getActiveSessions(null));
                return;
            }
            if (i != 2) {
                if (i != 3) {
                    return;
                }
                MediaSession.Token token = (MediaSession.Token) message.obj;
                if (D.BUG) {
                    FragmentManagerViewModel$$ExternalSyntheticOutline0.m("onUpdateRemoteSessionListH ", token != null ? new MediaController(mediaSessions.mContext, token).getPackageName() : null, MediaSessions.TAG);
                }
                if (mediaSessions.mInit) {
                    mediaSessions.mHandler.sendEmptyMessage(1);
                    return;
                }
                return;
            }
            MediaSession.Token token2 = (MediaSession.Token) message.obj;
            int i2 = message.arg1;
            MediaController mediaController = new MediaController(mediaSessions.mContext, token2);
            if (D.BUG) {
                Log.d(MediaSessions.TAG, "remoteVolumeChangedH " + mediaController.getPackageName() + " " + Util.audioManagerFlagsToString(i2));
            }
            MediaSession.Token sessionToken = mediaController.getSessionToken();
            VolumeDialogControllerImpl.MediaSessionsCallbacks mediaSessionsCallbacks = mediaSessions.mCallbacks;
            SessionId.Media media = new SessionId.Media();
            media.token = sessionToken;
            VarHandle.storeStoreFence();
            mediaSessionsCallbacks.onRemoteVolumeChanged(media, i2);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class MediaControllerRecord extends MediaController.Callback {
        public final MediaController controller;
        public String name;
        public boolean sentRemote;

        public MediaControllerRecord(MediaController mediaController) {
            this.controller = mediaController;
        }

        public final String cb(String str) {
            return str + " " + this.controller.getPackageName() + " ";
        }

        @Override // android.media.session.MediaController.Callback
        public final void onAudioInfoChanged(MediaController.PlaybackInfo playbackInfo) {
            if (D.BUG) {
                Log.d(MediaSessions.TAG, cb("onAudioInfoChanged") + Util.playbackInfoToString(playbackInfo) + " sentRemote=" + this.sentRemote);
            }
            boolean z = playbackInfo != null && playbackInfo.getPlaybackType() == 2;
            if (z || !this.sentRemote) {
                if (z) {
                    MediaSessions.this.updateRemoteH(this.controller.getSessionToken(), this.name, playbackInfo);
                    this.sentRemote = true;
                    return;
                }
                return;
            }
            VolumeDialogControllerImpl.MediaSessionsCallbacks mediaSessionsCallbacks = MediaSessions.this.mCallbacks;
            MediaSession.Token sessionToken = this.controller.getSessionToken();
            SessionId.Media media = new SessionId.Media();
            media.token = sessionToken;
            VarHandle.storeStoreFence();
            mediaSessionsCallbacks.onRemoteRemoved(media);
            this.sentRemote = false;
        }

        @Override // android.media.session.MediaController.Callback
        public final void onExtrasChanged(Bundle bundle) {
            if (D.BUG) {
                Log.d(MediaSessions.TAG, cb("onExtrasChanged") + bundle);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public final void onMetadataChanged(MediaMetadata mediaMetadata) {
            if (D.BUG) {
                Log.d(MediaSessions.TAG, cb("onMetadataChanged") + (mediaMetadata == null ? null : mediaMetadata.getDescription().toString()));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public final void onPlaybackStateChanged(PlaybackState playbackState) {
            if (D.BUG) {
                Log.d(MediaSessions.TAG, cb("onPlaybackStateChanged") + Util.playbackStateToString(playbackState));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public final void onQueueChanged(List list) {
            if (D.BUG) {
                Log.d(MediaSessions.TAG, cb("onQueueChanged") + list);
            }
        }

        @Override // android.media.session.MediaController.Callback
        public final void onQueueTitleChanged(CharSequence charSequence) {
            if (D.BUG) {
                Log.d(MediaSessions.TAG, cb("onQueueTitleChanged") + ((Object) charSequence));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public final void onSessionDestroyed() {
            if (D.BUG) {
                Log.d(MediaSessions.TAG, cb("onSessionDestroyed"));
            }
        }

        @Override // android.media.session.MediaController.Callback
        public final void onSessionEvent(String str, Bundle bundle) {
            if (D.BUG) {
                Log.d(MediaSessions.TAG, cb("onSessionEvent") + "event=" + str + " extras=" + bundle);
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ProxyMediaRouter2Record extends MediaRouter2.ControllerCallback {
        public final AppId mAppWithSystemSessionOverride;
        public final MediaRouter2 mProxyMr2;

        public ProxyMediaRouter2Record(MediaRouter2 mediaRouter2, AppId appId) {
            this.mProxyMr2 = mediaRouter2;
            this.mAppWithSystemSessionOverride = appId;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        public final void onControllerUpdated(MediaRouter2.RoutingController routingController, boolean z) {
            MediaSessions.this.updateRemoteH(this.mAppWithSystemSessionOverride, this.mProxyMr2.getSystemController().getRoutingSessionInfo());
            VolumeDialogControllerImpl.MediaSessionsCallbacks mediaSessionsCallbacks = MediaSessions.this.mCallbacks;
            AppId appId = this.mAppWithSystemSessionOverride;
            SessionId.Routing routing = new SessionId.Routing();
            routing.appWithSystemSessionOverride = appId;
            VarHandle.storeStoreFence();
            mediaSessionsCallbacks.onRemoteVolumeChanged(routing, z ? 1 : 0);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface SessionId {

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Media implements SessionId {
            public MediaSession.Token token;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Media) && Intrinsics.areEqual(this.token, ((Media) obj).token);
            }

            public final int hashCode() {
                return this.token.hashCode();
            }

            public final String toString() {
                return "Media(token=" + this.token + ")";
            }
        }

        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class Routing implements SessionId {
            public AppId appWithSystemSessionOverride;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Routing) && Intrinsics.areEqual(this.appWithSystemSessionOverride, ((Routing) obj).appWithSystemSessionOverride);
            }

            public final int hashCode() {
                return this.appWithSystemSessionOverride.hashCode();
            }

            public final String toString() {
                return "Routing(appWithSystemSessionOverride=" + this.appWithSystemSessionOverride + ")";
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class VolumeInfo {
        public final int currentVolume;
        public final int maxVolume;

        public VolumeInfo(int i, int i2) {
            this.currentVolume = i;
            this.maxVolume = i2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VolumeInfo)) {
                return false;
            }
            VolumeInfo volumeInfo = (VolumeInfo) obj;
            return this.currentVolume == volumeInfo.currentVolume && this.maxVolume == volumeInfo.maxVolume;
        }

        public final int hashCode() {
            return Integer.hashCode(this.maxVolume) + (Integer.hashCode(this.currentVolume) * 31);
        }

        public final String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m(this.currentVolume, this.maxVolume, "VolumeInfo(currentVolume=", ", maxVolume=", ")");
        }
    }

    static {
        String strConcat = "vol.".concat("MediaSessions");
        if (strConcat.length() >= 23) {
            strConcat = strConcat.substring(0, 23);
        }
        TAG = strConcat;
    }

    public MediaSessions(Context context, Looper looper, VolumeDialogControllerImpl.MediaSessionsCallbacks mediaSessionsCallbacks) {
        this.mContext = context;
        H h = new H(looper);
        this.mHandler = h;
        this.mHandlerExecutor = new HandlerExecutor(h);
        this.mMgr = (MediaSessionManager) context.getSystemService("media_session");
        this.mRecords = new HashMap();
        this.mCallbacks = mediaSessionsCallbacks;
        MediaSessions$mSessionsListener$1 mediaSessions$mSessionsListener$1 = new MediaSessions$mSessionsListener$1();
        mediaSessions$mSessionsListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSessionsListener = mediaSessions$mSessionsListener$1;
        this.proxyRouters = new LinkedHashMap();
        MediaSessions$mRemoteSessionCallback$1 mediaSessions$mRemoteSessionCallback$1 = new MediaSessions$mRemoteSessionCallback$1();
        mediaSessions$mRemoteSessionCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRemoteSessionCallback = mediaSessions$mRemoteSessionCallback$1;
    }

    public static final void access$onActiveSessionsUpdatedH(MediaSessions mediaSessions, List list) {
        String string;
        boolean z = D.BUG;
        String str = TAG;
        if (z) {
            ExifInterface$$ExternalSyntheticOutline0.m(list.size(), "onActiveSessionsUpdatedH n=", str);
        }
        HashSet<MediaSession.Token> hashSet = new HashSet(mediaSessions.mRecords.keySet());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaController mediaController = (MediaController) it.next();
            MediaSession.Token sessionToken = mediaController.getSessionToken();
            MediaController.PlaybackInfo playbackInfo = mediaController.getPlaybackInfo();
            hashSet.remove(sessionToken);
            if (!mediaSessions.mRecords.containsKey(sessionToken)) {
                MediaControllerRecord mediaControllerRecord = mediaSessions.new MediaControllerRecord(mediaController);
                PackageManager packageManager = mediaSessions.mContext.getPackageManager();
                String packageName = mediaController.getPackageName();
                try {
                    String string2 = Objects.toString(packageManager.getApplicationInfo(packageName, 0).loadLabel(packageManager), "");
                    int length = string2.length() - 1;
                    int i = 0;
                    boolean z2 = false;
                    while (i <= length) {
                        boolean z3 = Intrinsics.compare((int) string2.charAt(!z2 ? i : length), 32) <= 0;
                        if (z2) {
                            if (!z3) {
                                break;
                            } else {
                                length--;
                            }
                        } else if (z3) {
                            i++;
                        } else {
                            z2 = true;
                        }
                    }
                    string = string2.subSequence(i, length + 1).toString();
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (string.length() > 0) {
                    packageName = string;
                } else {
                    packageName.getClass();
                }
                mediaControllerRecord.name = packageName;
                mediaSessions.mRecords.put(sessionToken, mediaControllerRecord);
                mediaController.registerCallback(mediaControllerRecord, mediaSessions.mHandler);
            }
            MediaControllerRecord mediaControllerRecord2 = (MediaControllerRecord) mediaSessions.mRecords.get(sessionToken);
            if (playbackInfo != null && playbackInfo.getPlaybackType() == 2) {
                mediaControllerRecord2.getClass();
                mediaSessions.updateRemoteH(sessionToken, mediaControllerRecord2.name, playbackInfo);
                mediaControllerRecord2.sentRemote = true;
            }
        }
        for (MediaSession.Token token : hashSet) {
            Object obj = mediaSessions.mRecords.get(token);
            obj.getClass();
            MediaControllerRecord mediaControllerRecord3 = (MediaControllerRecord) obj;
            mediaControllerRecord3.controller.unregisterCallback(mediaControllerRecord3);
            mediaSessions.mRecords.remove(token);
            if (D.BUG) {
                Log.d(str, "Removing " + mediaControllerRecord3.name + " sentRemote=" + mediaControllerRecord3.sentRemote);
            }
            if (mediaControllerRecord3.sentRemote) {
                VolumeDialogControllerImpl.MediaSessionsCallbacks mediaSessionsCallbacks = mediaSessions.mCallbacks;
                SessionId.Media media = new SessionId.Media();
                media.token = token;
                VarHandle.storeStoreFence();
                mediaSessionsCallbacks.onRemoteRemoved(media);
                mediaControllerRecord3.sentRemote = false;
            }
        }
    }

    public final void updateRemoteH(MediaSession.Token token, String str, MediaController.PlaybackInfo playbackInfo) {
        SessionId.Media media = new SessionId.Media();
        media.token = token;
        VarHandle.storeStoreFence();
        this.mCallbacks.onRemoteUpdate(media, str, new VolumeInfo(playbackInfo.getCurrentVolume(), playbackInfo.getMaxVolume()));
    }

    public final void updateRemoteH(AppId appId, RoutingSessionInfo routingSessionInfo) {
        SessionId.Routing routing = new SessionId.Routing();
        routing.appWithSystemSessionOverride = appId;
        VarHandle.storeStoreFence();
        this.mCallbacks.onRemoteUpdate(routing, String.valueOf(routingSessionInfo.getName()), new VolumeInfo(routingSessionInfo.getVolume(), routingSessionInfo.getVolumeMax()));
    }
}
