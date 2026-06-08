package com.android.systemui.media;

import android.content.ContentProvider;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.media.AudioAttributes;
import android.media.IAudioService;
import android.media.IRingtonePlayer;
import android.media.Ringtone;
import android.media.VolumeShaper;
import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.PowerManager;
import android.os.RemoteException;
import android.os.ServiceManager;
import android.os.SystemClock;
import android.os.UserHandle;
import android.provider.MediaStore;
import android.util.Log;
import androidx.collection.MutableObjectList$$ExternalSyntheticOutline0;
import com.android.systemui.CoreStartable;
import com.android.systemui.media.NotificationPlayer;
import com.android.systemui.media.NotificationPlayer.CmdThread;
import java.io.IOException;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import java.util.LinkedList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RingtonePlayer implements CoreStartable {
    public final NotificationPlayer mAsyncPlayer;
    public final AnonymousClass1 mCallback;
    public final HashMap mClients;
    public final Context mContext;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Client implements IBinder.DeathRecipient {
        public Ringtone mRingtone;
        public IBinder mToken;
        public /* synthetic */ RingtonePlayer this$0;

        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            Log.d("RingtonePlayer", "binderDied() token=" + this.mToken);
            synchronized (this.this$0.mClients) {
                this.this$0.mClients.remove(this.mToken);
            }
            this.mRingtone.stop();
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mgetContextForUser, reason: not valid java name */
    public static Context m2331$$Nest$mgetContextForUser(RingtonePlayer ringtonePlayer, UserHandle userHandle) {
        try {
            Context context = ringtonePlayer.mContext;
            return context.createPackageContextAsUser(context.getPackageName(), 0, userHandle);
        } catch (PackageManager.NameNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.android.systemui.media.RingtonePlayer$1] */
    public RingtonePlayer(Context context) {
        NotificationPlayer notificationPlayer = new NotificationPlayer();
        notificationPlayer.mCmdQueue = new LinkedList();
        notificationPlayer.mCompletionHandlingLock = new Object();
        notificationPlayer.mPlayerLock = new Object();
        notificationPlayer.mQueueAudioFocusLock = new Object();
        notificationPlayer.mNotificationRampTimeMs = 0;
        notificationPlayer.mState = 2;
        notificationPlayer.mTag = "RingtonePlayer";
        VarHandle.storeStoreFence();
        this.mAsyncPlayer = notificationPlayer;
        this.mClients = new HashMap();
        this.mCallback = new IRingtonePlayer.Stub() { // from class: com.android.systemui.media.RingtonePlayer.1
            public static void enforceUriUserId(Uri uri) {
                int userIdFromUri = ContentProvider.getUserIdFromUri(uri, UserHandle.myUserId());
                int callingUid = Binder.getCallingUid();
                int callingPid = Binder.getCallingPid();
                if (!UserHandle.isApp(callingUid) || UserHandle.myUserId() == userIdFromUri) {
                    return;
                }
                StringBuilder sbM = MutableObjectList$$ExternalSyntheticOutline0.m(callingUid, callingPid, "Illegal access by uid:", " pid:", " to uri=");
                sbM.append(uri);
                sbM.append(" content associated with user=");
                sbM.append(userIdFromUri);
                sbM.append(", current userID=");
                sbM.append(UserHandle.myUserId());
                Log.e("RingtonePlayer", sbM.toString(), new Exception());
            }

            public final String getTitle(Uri uri) {
                enforceUriUserId(uri);
                return Ringtone.getTitle(RingtonePlayer.m2331$$Nest$mgetContextForUser(RingtonePlayer.this, Binder.getCallingUserHandle()), uri, false, false);
            }

            public final boolean isPlaying(IBinder iBinder) {
                Client client;
                Log.d("RingtonePlayer", "isPlaying(token=" + iBinder + ")");
                synchronized (RingtonePlayer.this.mClients) {
                    client = (Client) RingtonePlayer.this.mClients.get(iBinder);
                }
                if (client != null) {
                    return client.mRingtone.isPlaying();
                }
                return false;
            }

            public final ParcelFileDescriptor openRingtone(Uri uri) {
                Uri uri2;
                enforceUriUserId(uri);
                ContentResolver contentResolver = RingtonePlayer.m2331$$Nest$mgetContextForUser(RingtonePlayer.this, Binder.getCallingUserHandle()).getContentResolver();
                if (uri.toString().startsWith(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI.toString())) {
                    uri2 = uri;
                    Cursor cursorQuery = contentResolver.query(uri2, new String[]{"is_ringtone", "is_alarm", "is_notification"}, null, null, null);
                    try {
                        if (cursorQuery.moveToFirst() && (cursorQuery.getInt(0) != 0 || cursorQuery.getInt(1) != 0 || cursorQuery.getInt(2) != 0)) {
                            try {
                                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri2, "r");
                                cursorQuery.close();
                                return parcelFileDescriptorOpenFileDescriptor;
                            } catch (IOException e) {
                                throw new SecurityException(e);
                            }
                        }
                        cursorQuery.close();
                    } finally {
                    }
                } else {
                    uri2 = uri;
                }
                throw new SecurityException("Uri is not ringtone, alarm, or notification: " + uri2);
            }

            public final void play(IBinder iBinder, Uri uri, AudioAttributes audioAttributes, float f, boolean z) {
                playWithVolumeShaping(iBinder, uri, audioAttributes, f, z, null);
            }

            public final void playAsync(Uri uri, UserHandle userHandle, boolean z, AudioAttributes audioAttributes, float f) {
                Log.d("RingtonePlayer", "playAsync(uri=" + uri + ", user=" + userHandle + ")");
                if (Binder.getCallingUid() != 1000) {
                    throw new SecurityException("Async playback only available from system UID.");
                }
                if (UserHandle.ALL.equals(userHandle)) {
                    userHandle = UserHandle.SYSTEM;
                }
                RingtonePlayer ringtonePlayer = RingtonePlayer.this;
                NotificationPlayer notificationPlayer2 = ringtonePlayer.mAsyncPlayer;
                Context contextM2331$$Nest$mgetContextForUser = RingtonePlayer.m2331$$Nest$mgetContextForUser(ringtonePlayer, userHandle);
                Log.d(notificationPlayer2.mTag, "play uri=" + uri.toString());
                NotificationPlayer.Command command = new NotificationPlayer.Command();
                command.requestTime = SystemClock.uptimeMillis();
                command.code = 1;
                command.context = contextM2331$$Nest$mgetContextForUser;
                command.uri = uri;
                command.looping = z;
                command.attributes = audioAttributes;
                command.volume = f;
                synchronized (notificationPlayer2.mCmdQueue) {
                    notificationPlayer2.mCmdQueue.add(command);
                    if (notificationPlayer2.mThread == null) {
                        PowerManager.WakeLock wakeLock = notificationPlayer2.mWakeLock;
                        if (wakeLock != null) {
                            wakeLock.acquire();
                        }
                        NotificationPlayer.CmdThread cmdThread = notificationPlayer2.new CmdThread();
                        notificationPlayer2.mThread = cmdThread;
                        cmdThread.start();
                    }
                    notificationPlayer2.mState = 1;
                }
            }

            public final void playWithVolumeShaping(IBinder iBinder, Uri uri, AudioAttributes audioAttributes, float f, boolean z, VolumeShaper.Configuration configuration) {
                Client client;
                Log.d("RingtonePlayer", "play(token=" + iBinder + ", uri=" + uri + ", uid=" + Binder.getCallingUid() + ")");
                enforceUriUserId(uri);
                synchronized (RingtonePlayer.this.mClients) {
                    try {
                        client = (Client) RingtonePlayer.this.mClients.get(iBinder);
                        if (client == null) {
                            UserHandle callingUserHandle = Binder.getCallingUserHandle();
                            RingtonePlayer ringtonePlayer = RingtonePlayer.this;
                            Client client2 = new Client();
                            client2.this$0 = ringtonePlayer;
                            client2.mToken = iBinder;
                            Ringtone ringtone = new Ringtone(RingtonePlayer.m2331$$Nest$mgetContextForUser(ringtonePlayer, callingUserHandle), false);
                            client2.mRingtone = ringtone;
                            ringtone.setAudioAttributesField(audioAttributes);
                            ringtone.setUri(uri, configuration);
                            ringtone.createLocalMediaPlayer();
                            VarHandle.storeStoreFence();
                            iBinder.linkToDeath(client2, 0);
                            RingtonePlayer.this.mClients.put(iBinder, client2);
                            client = client2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                client.mRingtone.setLooping(z);
                client.mRingtone.setVolume(f);
                client.mRingtone.play();
            }

            public final void setPlaybackProperties(IBinder iBinder, float f, boolean z, boolean z2) {
                Client client;
                synchronized (RingtonePlayer.this.mClients) {
                    client = (Client) RingtonePlayer.this.mClients.get(iBinder);
                }
                if (client != null) {
                    client.mRingtone.setVolume(f);
                    client.mRingtone.setLooping(z);
                    client.mRingtone.setHapticGeneratorEnabled(z2);
                }
            }

            public final void stop(IBinder iBinder) {
                Client client;
                Log.d("RingtonePlayer", "stop(token=" + iBinder + ")");
                synchronized (RingtonePlayer.this.mClients) {
                    client = (Client) RingtonePlayer.this.mClients.remove(iBinder);
                }
                if (client != null) {
                    client.mToken.unlinkToDeath(client, 0);
                    client.mRingtone.stop();
                }
            }

            public final void stopAsync() {
                Log.d("RingtonePlayer", "stopAsync()");
                if (Binder.getCallingUid() != 1000) {
                    throw new SecurityException("Async playback only available from system UID.");
                }
                NotificationPlayer notificationPlayer2 = RingtonePlayer.this.mAsyncPlayer;
                Log.d(notificationPlayer2.mTag, "stop");
                synchronized (notificationPlayer2.mCmdQueue) {
                    try {
                        if (notificationPlayer2.mState != 2) {
                            NotificationPlayer.Command command = new NotificationPlayer.Command();
                            command.requestTime = SystemClock.uptimeMillis();
                            command.code = 2;
                            notificationPlayer2.mCmdQueue.add(command);
                            if (notificationPlayer2.mThread == null) {
                                PowerManager.WakeLock wakeLock = notificationPlayer2.mWakeLock;
                                if (wakeLock != null) {
                                    wakeLock.acquire();
                                }
                                NotificationPlayer.CmdThread cmdThread = notificationPlayer2.new CmdThread();
                                notificationPlayer2.mThread = cmdThread;
                                cmdThread.start();
                            }
                            notificationPlayer2.mState = 2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        };
        this.mContext = context;
    }

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("Clients:");
        synchronized (this.mClients) {
            try {
                for (Client client : this.mClients.values()) {
                    printWriter.print("  mToken=");
                    printWriter.print(client.mToken);
                    printWriter.print(" mUri=");
                    printWriter.println(client.mRingtone.getUri());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        NotificationPlayer notificationPlayer = this.mAsyncPlayer;
        Context context = this.mContext;
        synchronized (notificationPlayer.mCmdQueue) {
            if (notificationPlayer.mWakeLock != null || notificationPlayer.mThread != null) {
                throw new RuntimeException("assertion failed mWakeLock=" + notificationPlayer.mWakeLock + " mThread=" + notificationPlayer.mThread);
            }
            notificationPlayer.mWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, notificationPlayer.mTag);
        }
        try {
            IAudioService.Stub.asInterface(ServiceManager.getService("audio")).setRingtonePlayer(this.mCallback);
        } catch (RemoteException e) {
            Log.e("RingtonePlayer", "Problem registering RingtonePlayer: " + e);
        }
    }
}
