package com.android.systemui.screenrecord;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.hardware.display.VirtualDisplay;
import android.media.MediaRecorder;
import android.media.ThumbnailUtils;
import android.media.projection.MediaProjection;
import android.net.Uri;
import android.os.Handler;
import android.provider.MediaStore;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.compose.foundation.gestures.ContentInViewNode$Request$$ExternalSyntheticOutline0;
import com.android.systemui.mediaprojection.MediaProjectionCaptureTarget;
import com.android.wm.shell.R;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.invoke.VarHandle;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenMediaRecorder extends MediaProjection.Callback {
    public ScreenInternalAudioRecorder mAudio;
    public final ScreenRecordingAudioSource mAudioSource;
    public final String mAvcProfileLevel;
    public final MediaProjectionCaptureTarget mCaptureRegion;
    public final Context mContext;
    public final int mDisplayId;
    public boolean mHEVC;
    public final Handler mHandler;
    public Surface mInputSurface;
    public final ScreenMediaRecorderListener mListener;
    public boolean mLongerDuration;
    public boolean mLowQuality;
    public final int mMaxRefreshRate;
    public MediaProjection mMediaProjection;
    public MediaRecorder mMediaRecorder;
    public Long mStartTimeMillis = 0L;
    public File mTempAudioFile;
    public File mTempVideoFile;
    public final int mUid;
    public VirtualDisplay mVirtualDisplay;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Closer implements Closeable {
        public List mCloseables;

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            Throwable th = null;
            for (int i = 0; i < ((ArrayList) this.mCloseables).size(); i++) {
                try {
                    ((Closeable) ((ArrayList) this.mCloseables).get(i)).close();
                } catch (Throwable th2) {
                    if (th == null) {
                        th = th2;
                    } else {
                        th2.printStackTrace();
                    }
                }
            }
            if (th != null) {
                if (th instanceof IOException) {
                    throw ((IOException) th);
                }
                if (!(th instanceof RuntimeException)) {
                    throw ((Error) th);
                }
                throw ((RuntimeException) th);
            }
        }

        public final void register(Closeable closeable) {
            this.mCloseables.add(closeable);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SavedRecording {
        public Icon mThumbnailIcon;
        public Uri mUri;
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface ScreenMediaRecorderListener {
        void onInfo(int i);

        void onStarted();

        void onStopped(int i);
    }

    public ScreenMediaRecorder(Context context, Handler handler, int i, ScreenRecordingAudioSource screenRecordingAudioSource, MediaProjectionCaptureTarget mediaProjectionCaptureTarget, int i2, ScreenMediaRecorderListener screenMediaRecorderListener, boolean z, boolean z2, boolean z3) {
        this.mContext = context;
        this.mHandler = handler;
        this.mUid = i;
        this.mCaptureRegion = mediaProjectionCaptureTarget;
        this.mListener = screenMediaRecorderListener;
        this.mAudioSource = screenRecordingAudioSource;
        this.mDisplayId = i2;
        this.mLowQuality = z;
        this.mLongerDuration = z2;
        this.mHEVC = z3;
        this.mMaxRefreshRate = context.getResources().getInteger(R.integer.config_screenRecorderMaxFramerate);
        this.mAvcProfileLevel = context.getResources().getString(R.string.config_screenRecorderAVCProfileLevel);
    }

    public final void end(int i) throws IOException {
        Closer closer = new Closer();
        closer.mCloseables = new ArrayList();
        VarHandle.storeStoreFence();
        MediaRecorder mediaRecorder = this.mMediaRecorder;
        Objects.requireNonNull(mediaRecorder);
        ScreenMediaRecorder$$ExternalSyntheticLambda0 screenMediaRecorder$$ExternalSyntheticLambda0 = new ScreenMediaRecorder$$ExternalSyntheticLambda0(0);
        screenMediaRecorder$$ExternalSyntheticLambda0.f$0 = mediaRecorder;
        VarHandle.storeStoreFence();
        closer.register(screenMediaRecorder$$ExternalSyntheticLambda0);
        MediaRecorder mediaRecorder2 = this.mMediaRecorder;
        Objects.requireNonNull(mediaRecorder2);
        ScreenMediaRecorder$$ExternalSyntheticLambda0 screenMediaRecorder$$ExternalSyntheticLambda02 = new ScreenMediaRecorder$$ExternalSyntheticLambda0(1);
        screenMediaRecorder$$ExternalSyntheticLambda02.f$0 = mediaRecorder2;
        VarHandle.storeStoreFence();
        closer.register(screenMediaRecorder$$ExternalSyntheticLambda02);
        Surface surface = this.mInputSurface;
        Objects.requireNonNull(surface);
        ScreenMediaRecorder$$ExternalSyntheticLambda2 screenMediaRecorder$$ExternalSyntheticLambda2 = new ScreenMediaRecorder$$ExternalSyntheticLambda2(0);
        screenMediaRecorder$$ExternalSyntheticLambda2.f$0 = surface;
        VarHandle.storeStoreFence();
        closer.register(screenMediaRecorder$$ExternalSyntheticLambda2);
        VirtualDisplay virtualDisplay = this.mVirtualDisplay;
        Objects.requireNonNull(virtualDisplay);
        ScreenMediaRecorder$$ExternalSyntheticLambda2 screenMediaRecorder$$ExternalSyntheticLambda22 = new ScreenMediaRecorder$$ExternalSyntheticLambda2(1);
        screenMediaRecorder$$ExternalSyntheticLambda22.f$0 = virtualDisplay;
        VarHandle.storeStoreFence();
        closer.register(screenMediaRecorder$$ExternalSyntheticLambda22);
        ScreenMediaRecorder$$ExternalSyntheticLambda4 screenMediaRecorder$$ExternalSyntheticLambda4 = new ScreenMediaRecorder$$ExternalSyntheticLambda4();
        screenMediaRecorder$$ExternalSyntheticLambda4.f$0 = this;
        screenMediaRecorder$$ExternalSyntheticLambda4.f$1 = i;
        VarHandle.storeStoreFence();
        closer.register(screenMediaRecorder$$ExternalSyntheticLambda4);
        ScreenMediaRecorder$$ExternalSyntheticLambda2 screenMediaRecorder$$ExternalSyntheticLambda23 = new ScreenMediaRecorder$$ExternalSyntheticLambda2(2);
        screenMediaRecorder$$ExternalSyntheticLambda23.f$0 = this;
        VarHandle.storeStoreFence();
        closer.register(screenMediaRecorder$$ExternalSyntheticLambda23);
        closer.close();
        this.mMediaRecorder = null;
        this.mMediaProjection = null;
        Log.d("ScreenMediaRecorder", "end recording");
    }

    @Override // android.media.projection.MediaProjection.Callback
    public final void onStop() {
        Log.d("ScreenMediaRecorder", "The system notified about stopping the projection");
        this.mListener.onStopped(this.mContext.getUserId());
    }

    public final void release() {
        File file = this.mTempVideoFile;
        if (file != null) {
            file.delete();
        }
        File file2 = this.mTempAudioFile;
        if (file2 != null) {
            file2.delete();
        }
    }

    public final SavedRecording save() throws IOException {
        String str = new SimpleDateFormat("yyyyMMdd-HHmmss").format(new Date());
        String strM = this.mStartTimeMillis.longValue() > 0 ? String.format("screen-%s-%d.mp4", str, this.mStartTimeMillis) : ContentInViewNode$Request$$ExternalSyntheticOutline0.m("screen-", str, ".mp4");
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", strM);
        contentValues.put("mime_type", "video/mp4");
        contentValues.put("date_added", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("datetaken", Long.valueOf(System.currentTimeMillis()));
        ContentResolver contentResolver = this.mContext.getContentResolver();
        Uri uriInsert = contentResolver.insert(MediaStore.Video.Media.getContentUri("external_primary"), contentValues);
        Log.d("ScreenMediaRecorder", uriInsert.toString());
        ScreenRecordingAudioSource screenRecordingAudioSource = this.mAudioSource;
        if (screenRecordingAudioSource == ScreenRecordingAudioSource.MIC_AND_INTERNAL || screenRecordingAudioSource == ScreenRecordingAudioSource.INTERNAL) {
            try {
                Log.d("ScreenMediaRecorder", "muxing recording");
                File fileCreateTempFile = File.createTempFile("temp", ".mp4", this.mContext.getCacheDir());
                new ScreenRecordingMuxer(fileCreateTempFile.getAbsolutePath(), this.mTempVideoFile.getAbsolutePath(), this.mTempAudioFile.getAbsolutePath()).mux();
                this.mTempVideoFile.delete();
                this.mTempVideoFile = fileCreateTempFile;
            } catch (IOException e) {
                Log.e("ScreenMediaRecorder", "muxing recording " + e.getMessage());
                e.printStackTrace();
            }
        }
        OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert, "w");
        Files.copy(this.mTempVideoFile.toPath(), outputStreamOpenOutputStream);
        outputStreamOpenOutputStream.close();
        File file = this.mTempAudioFile;
        if (file != null) {
            file.delete();
        }
        File file2 = this.mTempVideoFile;
        boolean zIsLowRamDeviceStatic = ActivityManager.isLowRamDeviceStatic();
        Size size = new Size(this.mContext.getResources().getDimensionPixelSize(zIsLowRamDeviceStatic ? android.R.dimen.notification_header_icon_size : android.R.dimen.notification_header_height), this.mContext.getResources().getDimensionPixelSize(zIsLowRamDeviceStatic ? android.R.dimen.notification_header_expand_icon_size : android.R.dimen.notification_header_background_height));
        SavedRecording savedRecording = new SavedRecording();
        savedRecording.mUri = uriInsert;
        try {
            savedRecording.mThumbnailIcon = Icon.createWithBitmap(ThumbnailUtils.createVideoThumbnail(file2, size, null));
        } catch (IOException e2) {
            Log.e("ScreenMediaRecorder", "Error creating thumbnail", e2);
        }
        this.mTempVideoFile.delete();
        return savedRecording;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0220  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void start() {
        /*
            Method dump skipped, instruction units count: 1098
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenrecord.ScreenMediaRecorder.start():void");
    }
}
