package com.android.systemui.media;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Log;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import java.lang.Thread;
import java.util.LinkedList;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationPlayer implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener {
    public AudioManager mAudioManagerWithAudioFocus;
    public LinkedList mCmdQueue;
    public Object mCompletionHandlingLock;
    public CreationAndCompletionThread mCompletionThread;
    public Looper mLooper;
    public int mNotificationRampTimeMs;
    public MediaPlayer mPlayer;
    public Object mPlayerLock;
    public Object mQueueAudioFocusLock;
    public int mState;
    public String mTag;
    public CmdThread mThread;
    public PowerManager.WakeLock mWakeLock;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CmdThread extends Thread {
        public CmdThread() {
            super("NotificationPlayer-" + NotificationPlayer.this.mTag);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Command command;
            while (true) {
                synchronized (NotificationPlayer.this.mCmdQueue) {
                    Log.d(NotificationPlayer.this.mTag, "RemoveFirst");
                    command = (Command) NotificationPlayer.this.mCmdQueue.removeFirst();
                }
                try {
                    int i = command.code;
                    if (i == 1) {
                        Log.d(NotificationPlayer.this.mTag, "PLAY");
                        NotificationPlayer.m2329$$Nest$mstartSound(NotificationPlayer.this, command);
                    } else if (i == 2) {
                        Log.d(NotificationPlayer.this.mTag, "STOP");
                        NotificationPlayer.m2330$$Nest$mstopSound(NotificationPlayer.this, command);
                    }
                    synchronized (NotificationPlayer.this.mCmdQueue) {
                        try {
                            if (NotificationPlayer.this.mCmdQueue.size() == 0) {
                                break;
                            }
                        } finally {
                        }
                    }
                } catch (Throwable th) {
                    synchronized (NotificationPlayer.this.mCmdQueue) {
                        try {
                            if (NotificationPlayer.this.mCmdQueue.size() != 0) {
                                throw th;
                            }
                            NotificationPlayer notificationPlayer = NotificationPlayer.this;
                            notificationPlayer.mThread = null;
                            PowerManager.WakeLock wakeLock = notificationPlayer.mWakeLock;
                            if (wakeLock != null) {
                                wakeLock.release();
                            }
                            return;
                        } finally {
                        }
                    }
                }
            }
            NotificationPlayer notificationPlayer2 = NotificationPlayer.this;
            notificationPlayer2.mThread = null;
            PowerManager.WakeLock wakeLock2 = notificationPlayer2.mWakeLock;
            if (wakeLock2 != null) {
                wakeLock2.release();
            }
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Command {
        public AudioAttributes attributes;
        public int code;
        public Context context;
        public boolean looping;
        public long requestTime;
        public Uri uri;
        public float volume;

        public final String toString() {
            return "{ code=" + this.code + " looping=" + this.looping + " attributes=" + this.attributes + " volume=" + this.volume + " uri=" + this.uri + " }";
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class CreationAndCompletionThread extends Thread {
        public final Command mCmd;

        public CreationAndCompletionThread(Command command) {
            this.mCmd = command;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            MediaPlayer mediaPlayer;
            NotificationPlayer notificationPlayer;
            MediaPlayer mediaPlayer2;
            Looper.prepare();
            NotificationPlayer.this.mLooper = Looper.myLooper();
            Log.d(NotificationPlayer.this.mTag, "in run: new looper " + NotificationPlayer.this.mLooper);
            synchronized (this) {
                try {
                    AudioManager audioManager = (AudioManager) this.mCmd.context.getSystemService("audio");
                    try {
                        mediaPlayer = new MediaPlayer();
                    } catch (Exception e) {
                        e = e;
                        mediaPlayer = null;
                    }
                    try {
                        Command command = this.mCmd;
                        if (command.attributes == null) {
                            command.attributes = new AudioAttributes.Builder().setUsage(5).setContentType(4).build();
                        }
                        mediaPlayer.setAudioAttributes(this.mCmd.attributes);
                        Command command2 = this.mCmd;
                        mediaPlayer.setDataSource(command2.context, command2.uri);
                        mediaPlayer.setLooping(this.mCmd.looping);
                        mediaPlayer.setVolume(this.mCmd.volume);
                        mediaPlayer.setOnCompletionListener(NotificationPlayer.this);
                        mediaPlayer.setOnErrorListener(NotificationPlayer.this);
                        mediaPlayer.prepare();
                        Uri uri = this.mCmd.uri;
                        if (uri != null && uri.getEncodedPath() != null && this.mCmd.uri.getEncodedPath().length() > 0 && !audioManager.isMusicActiveRemotely()) {
                            synchronized (NotificationPlayer.this.mQueueAudioFocusLock) {
                                try {
                                    NotificationPlayer notificationPlayer2 = NotificationPlayer.this;
                                    if (notificationPlayer2.mAudioManagerWithAudioFocus == null) {
                                        Log.d(notificationPlayer2.mTag, "requesting AudioFocus");
                                        Command command3 = this.mCmd;
                                        int i = command3.looping ? 2 : 3;
                                        NotificationPlayer.this.mNotificationRampTimeMs = audioManager.getFocusRampTimeMs(i, command3.attributes);
                                        audioManager.requestAudioFocus(null, this.mCmd.attributes, i, 0);
                                        NotificationPlayer.this.mAudioManagerWithAudioFocus = audioManager;
                                    } else {
                                        Log.d(notificationPlayer2.mTag, "AudioFocus was previously requested");
                                    }
                                } finally {
                                }
                            }
                        }
                        Log.d(NotificationPlayer.this.mTag, "notification will be delayed by " + NotificationPlayer.this.mNotificationRampTimeMs + "ms");
                        try {
                            Thread.sleep(NotificationPlayer.this.mNotificationRampTimeMs);
                        } catch (InterruptedException e2) {
                            Log.e(NotificationPlayer.this.mTag, "Exception while sleeping to sync notification playback with ducking", e2);
                        }
                        mediaPlayer.start();
                        Log.d(NotificationPlayer.this.mTag, "player.start piid:" + mediaPlayer.getPlayerIId());
                    } catch (Exception e3) {
                        e = e3;
                        if (mediaPlayer != null) {
                            mediaPlayer.release();
                            mediaPlayer = null;
                        }
                        Log.w(NotificationPlayer.this.mTag, "error loading sound for " + this.mCmd.uri, e);
                        NotificationPlayer notificationPlayer3 = NotificationPlayer.this;
                        synchronized (notificationPlayer3.mQueueAudioFocusLock) {
                            try {
                                if (notificationPlayer3.mAudioManagerWithAudioFocus != null) {
                                    Log.d(notificationPlayer3.mTag, "abandoning focus after playback error");
                                    notificationPlayer3.mAudioManagerWithAudioFocus.abandonAudioFocus(null);
                                    notificationPlayer3.mAudioManagerWithAudioFocus = null;
                                }
                            } finally {
                            }
                        }
                    }
                    synchronized (NotificationPlayer.this.mPlayerLock) {
                        notificationPlayer = NotificationPlayer.this;
                        mediaPlayer2 = notificationPlayer.mPlayer;
                        notificationPlayer.mPlayer = mediaPlayer;
                    }
                    if (mediaPlayer2 != null) {
                        Log.d(notificationPlayer.mTag, "mp.pause+release piid:" + mediaPlayer2.getPlayerIId());
                        mediaPlayer2.pause();
                        try {
                            Thread.sleep(100L);
                        } catch (InterruptedException unused) {
                        }
                        mediaPlayer2.release();
                    }
                    notify();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Looper.loop();
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mstartSound, reason: not valid java name */
    public static void m2329$$Nest$mstartSound(NotificationPlayer notificationPlayer, Command command) {
        try {
            Log.d(notificationPlayer.mTag, "startSound()");
            synchronized (notificationPlayer.mCompletionHandlingLock) {
                try {
                    Looper looper = notificationPlayer.mLooper;
                    if (looper != null && looper.getThread().getState() != Thread.State.TERMINATED) {
                        Log.d(notificationPlayer.mTag, "in startSound quitting looper " + notificationPlayer.mLooper);
                        notificationPlayer.mLooper.quit();
                    }
                    CreationAndCompletionThread creationAndCompletionThread = notificationPlayer.new CreationAndCompletionThread(command);
                    notificationPlayer.mCompletionThread = creationAndCompletionThread;
                    synchronized (creationAndCompletionThread) {
                        notificationPlayer.mCompletionThread.start();
                        notificationPlayer.mCompletionThread.wait();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            long jUptimeMillis = SystemClock.uptimeMillis() - command.requestTime;
            if (jUptimeMillis > 1000) {
                Log.w(notificationPlayer.mTag, "Notification sound delayed by " + jUptimeMillis + "msecs");
            }
        } catch (Exception e) {
            Log.w(notificationPlayer.mTag, "error loading sound for " + command.uri, e);
        }
    }

    /* JADX INFO: renamed from: -$$Nest$mstopSound, reason: not valid java name */
    public static void m2330$$Nest$mstopSound(NotificationPlayer notificationPlayer, Command command) {
        MediaPlayer mediaPlayer;
        synchronized (notificationPlayer.mPlayerLock) {
            mediaPlayer = notificationPlayer.mPlayer;
            notificationPlayer.mPlayer = null;
        }
        if (mediaPlayer == null) {
            Log.w(notificationPlayer.mTag, "STOP command without a player");
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() - command.requestTime;
        if (jUptimeMillis > 1000) {
            Log.w(notificationPlayer.mTag, "Notification stop delayed by " + jUptimeMillis + "msecs");
        }
        try {
            mediaPlayer.stop();
        } catch (Exception e) {
            Log.w(notificationPlayer.mTag, "Failed to stop MediaPlayer", e);
        }
        Log.i(notificationPlayer.mTag, "About to release MediaPlayer piid:" + mediaPlayer.getPlayerIId() + " due to notif cancelled");
        try {
            mediaPlayer.release();
        } catch (Exception e2) {
            Log.w(notificationPlayer.mTag, "Failed to release MediaPlayer", e2);
        }
        synchronized (notificationPlayer.mQueueAudioFocusLock) {
            if (notificationPlayer.mAudioManagerWithAudioFocus != null) {
                Log.d(notificationPlayer.mTag, "in STOP: abandonning AudioFocus");
                try {
                    notificationPlayer.mAudioManagerWithAudioFocus.abandonAudioFocus(null);
                } catch (Exception e3) {
                    Log.w(notificationPlayer.mTag, "Failed to abandon audio focus", e3);
                }
                notificationPlayer.mAudioManagerWithAudioFocus = null;
            }
        }
        synchronized (notificationPlayer.mCompletionHandlingLock) {
            try {
                Looper looper = notificationPlayer.mLooper;
                if (looper != null && looper.getThread().getState() != Thread.State.TERMINATED) {
                    Log.d(notificationPlayer.mTag, "in STOP: quitting looper " + notificationPlayer.mLooper);
                    notificationPlayer.mLooper.quit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        synchronized (this.mQueueAudioFocusLock) {
            try {
                if (this.mAudioManagerWithAudioFocus != null) {
                    Log.d(this.mTag, "onCompletion() abandoning AudioFocus");
                    this.mAudioManagerWithAudioFocus.abandonAudioFocus(null);
                    this.mAudioManagerWithAudioFocus = null;
                } else {
                    Log.d(this.mTag, "onCompletion() no need to abandon AudioFocus");
                }
            } finally {
            }
        }
        synchronized (this.mCmdQueue) {
            synchronized (this.mCompletionHandlingLock) {
                try {
                    Log.d(this.mTag, "onCompletion queue size=" + this.mCmdQueue.size());
                    if (this.mCmdQueue.size() == 0) {
                        if (this.mLooper != null) {
                            Log.d(this.mTag, "in onCompletion quitting looper " + this.mLooper);
                            this.mLooper.quit();
                        }
                        this.mCompletionThread = null;
                    }
                } finally {
                }
            }
        }
        synchronized (this.mPlayerLock) {
            try {
                if (mediaPlayer == this.mPlayer) {
                    this.mPlayer = null;
                }
            } finally {
            }
        }
        if (mediaPlayer != null) {
            Log.i("NotificationPlayer", "About to release MediaPlayer piid:" + mediaPlayer.getPlayerIId() + " due to onCompletion");
            mediaPlayer.release();
        }
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        Log.e(this.mTag, MutableVectorKt$$ExternalSyntheticOutline0.m(i, i2, "error ", " (extra=", ") playing notification"));
        onCompletion(mediaPlayer);
        return true;
    }
}
