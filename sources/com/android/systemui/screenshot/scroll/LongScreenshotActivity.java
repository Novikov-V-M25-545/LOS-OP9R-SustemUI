package com.android.systemui.screenshot.scroll;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.HardwareRenderer;
import android.graphics.Matrix;
import android.graphics.RecordingCanvas;
import android.graphics.Rect;
import android.graphics.RenderNode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Process;
import android.os.UserHandle;
import android.util.Log;
import android.view.ScrollCaptureResponse;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.internal.logging.UiEventLogger;
import com.android.internal.view.OneShotPreDrawListener;
import com.android.systemui.screenshot.ActionIntentCreator;
import com.android.systemui.screenshot.ActionIntentExecutor;
import com.android.systemui.screenshot.ImageExporter;
import com.android.systemui.screenshot.ImageExporter$$ExternalSyntheticLambda0;
import com.android.systemui.screenshot.ImageExporter$$ExternalSyntheticLambda1;
import com.android.systemui.screenshot.ScreenshotEvent;
import com.android.systemui.screenshot.scroll.ScrollCaptureController;
import com.android.wm.shell.R;
import java.io.File;
import java.lang.invoke.VarHandle;
import java.time.ZonedDateTime;
import java.util.UUID;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class LongScreenshotActivity extends Activity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public final ActionIntentExecutor mActionExecutor;
    public final ActionIntentCreator mActionIntentCreator;
    public final Executor mBackgroundExecutor;
    public CallbackToFutureAdapter.SafeFuture mCacheLoadFuture;
    public CallbackToFutureAdapter.SafeFuture mCacheSaveFuture;
    public View mCancel;
    public CropView mCropView;
    public View mEdit;
    public ImageView mEnterTransitionView;
    public final ImageExporter mImageExporter;
    public ScrollCaptureController.LongScreenshot mLongScreenshot;
    public final LongScreenshotData mLongScreenshotHolder;
    public MagnifierView mMagnifierView;
    public Bitmap mOutputBitmap;
    public ImageView mPreview;
    public View mSave;
    public File mSavedImagePath;
    public UserHandle mScreenshotUserHandle;
    public ScrollCaptureResponse mScrollCaptureResponse;
    public View mShare;
    public boolean mTransitionStarted;
    public ImageView mTransitionView;
    public final UiEventLogger mUiEventLogger;
    public final Executor mUiExecutor;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class PendingAction {
        public static final /* synthetic */ PendingAction[] $VALUES;
        public static final PendingAction EDIT;
        public static final PendingAction SAVE;
        public static final PendingAction SHARE;

        static {
            PendingAction pendingAction = new PendingAction("SHARE", 0);
            SHARE = pendingAction;
            PendingAction pendingAction2 = new PendingAction("EDIT", 1);
            EDIT = pendingAction2;
            PendingAction pendingAction3 = new PendingAction("SAVE", 2);
            SAVE = pendingAction3;
            $VALUES = new PendingAction[]{pendingAction, pendingAction2, pendingAction3};
        }

        public static PendingAction valueOf(String str) {
            return (PendingAction) Enum.valueOf(PendingAction.class, str);
        }

        public static PendingAction[] values() {
            return (PendingAction[]) $VALUES.clone();
        }
    }

    public static void $r8$lambda$AKhoAjDWW24UTwZdM5QLD3oY6ZA(LongScreenshotActivity longScreenshotActivity, View view) {
        int id = view.getId();
        view.setPressed(true);
        longScreenshotActivity.setButtonsEnabled(false);
        if (id == R.id.save) {
            longScreenshotActivity.mUiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_SAVED);
            longScreenshotActivity.startExport(PendingAction.SAVE);
            return;
        }
        if (id == R.id.edit) {
            longScreenshotActivity.mUiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_EDIT);
            longScreenshotActivity.startExport(PendingAction.EDIT);
        } else if (id == R.id.share) {
            longScreenshotActivity.mUiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_SHARE);
            longScreenshotActivity.startExport(PendingAction.SHARE);
        } else if (id == R.id.cancel) {
            longScreenshotActivity.mUiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_EXIT);
            longScreenshotActivity.finishAndRemoveTask();
        }
    }

    public LongScreenshotActivity(UiEventLogger uiEventLogger, ImageExporter imageExporter, Executor executor, Executor executor2, LongScreenshotData longScreenshotData, ActionIntentExecutor actionIntentExecutor, ActionIntentCreator actionIntentCreator) {
        this.mUiEventLogger = uiEventLogger;
        this.mUiExecutor = executor;
        this.mBackgroundExecutor = executor2;
        this.mImageExporter = imageExporter;
        this.mLongScreenshotHolder = longScreenshotData;
        this.mActionExecutor = actionIntentExecutor;
        this.mActionIntentCreator = actionIntentCreator;
    }

    public final void onCachedImageLoaded(ImageLoader$Result imageLoader$Result) {
        this.mUiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_ACTIVITY_CACHED_IMAGE_LOADED);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(getResources(), imageLoader$Result.mBitmap);
        this.mPreview.setImageDrawable(bitmapDrawable);
        this.mPreview.setAlpha(1.0f);
        MagnifierView magnifierView = this.mMagnifierView;
        int width = imageLoader$Result.mBitmap.getWidth();
        int height = imageLoader$Result.mBitmap.getHeight();
        magnifierView.mDrawable = bitmapDrawable;
        bitmapDrawable.setBounds(0, 0, width, height);
        magnifierView.invalidate();
        this.mCropView.setVisibility(0);
        this.mSavedImagePath = imageLoader$Result.mFilename;
        setButtonsEnabled(true);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setDecorFitsSystemWindows(false);
        setContentView(R.layout.long_screenshot);
        this.mPreview = (ImageView) requireViewById(R.id.preview);
        this.mSave = requireViewById(R.id.save);
        this.mEdit = requireViewById(R.id.edit);
        this.mShare = requireViewById(R.id.share);
        this.mCancel = requireViewById(R.id.cancel);
        this.mCropView = (CropView) requireViewById(R.id.crop_view);
        MagnifierView magnifierView = (MagnifierView) requireViewById(R.id.magnifier);
        this.mMagnifierView = magnifierView;
        this.mCropView.mCropInteractionListener = magnifierView;
        this.mTransitionView = (ImageView) requireViewById(R.id.transition);
        this.mEnterTransitionView = (ImageView) requireViewById(R.id.enter_transition);
        View view = this.mSave;
        LongScreenshotActivity$$ExternalSyntheticLambda1 longScreenshotActivity$$ExternalSyntheticLambda1 = new LongScreenshotActivity$$ExternalSyntheticLambda1();
        longScreenshotActivity$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        view.setOnClickListener(longScreenshotActivity$$ExternalSyntheticLambda1);
        View view2 = this.mCancel;
        LongScreenshotActivity$$ExternalSyntheticLambda1 longScreenshotActivity$$ExternalSyntheticLambda12 = new LongScreenshotActivity$$ExternalSyntheticLambda1();
        longScreenshotActivity$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        view2.setOnClickListener(longScreenshotActivity$$ExternalSyntheticLambda12);
        View view3 = this.mEdit;
        LongScreenshotActivity$$ExternalSyntheticLambda1 longScreenshotActivity$$ExternalSyntheticLambda13 = new LongScreenshotActivity$$ExternalSyntheticLambda1();
        longScreenshotActivity$$ExternalSyntheticLambda13.f$0 = this;
        VarHandle.storeStoreFence();
        view3.setOnClickListener(longScreenshotActivity$$ExternalSyntheticLambda13);
        View view4 = this.mShare;
        LongScreenshotActivity$$ExternalSyntheticLambda1 longScreenshotActivity$$ExternalSyntheticLambda14 = new LongScreenshotActivity$$ExternalSyntheticLambda1();
        longScreenshotActivity$$ExternalSyntheticLambda14.f$0 = this;
        VarHandle.storeStoreFence();
        view4.setOnClickListener(longScreenshotActivity$$ExternalSyntheticLambda14);
        ImageView imageView = this.mPreview;
        LongScreenshotActivity$$ExternalSyntheticLambda2 longScreenshotActivity$$ExternalSyntheticLambda2 = new LongScreenshotActivity$$ExternalSyntheticLambda2();
        longScreenshotActivity$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        imageView.addOnLayoutChangeListener(longScreenshotActivity$$ExternalSyntheticLambda2);
        requireViewById(R.id.root).setOnApplyWindowInsetsListener(new LongScreenshotActivity$$ExternalSyntheticLambda3());
        Intent intent = getIntent();
        this.mScrollCaptureResponse = intent.getParcelableExtra("capture-response");
        UserHandle userHandle = (UserHandle) intent.getParcelableExtra("screenshot-userhandle", UserHandle.class);
        this.mScreenshotUserHandle = userHandle;
        if (userHandle == null) {
            this.mScreenshotUserHandle = Process.myUserHandle();
        }
        if (bundle != null) {
            String string = bundle.getString("saved-image-path");
            if (string == null) {
                Log.e("Screenshot", "Missing saved state entry with key 'saved-image-path'!");
                finishAndRemoveTask();
                return;
            }
            this.mSavedImagePath = new File(string);
            getContentResolver();
            File file = this.mSavedImagePath;
            ImageLoader$$ExternalSyntheticLambda0 imageLoader$$ExternalSyntheticLambda0 = new ImageLoader$$ExternalSyntheticLambda0();
            imageLoader$$ExternalSyntheticLambda0.f$0 = file;
            VarHandle.storeStoreFence();
            this.mCacheLoadFuture = CallbackToFutureAdapter.getFuture(imageLoader$$ExternalSyntheticLambda0);
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        File file = this.mSavedImagePath;
        if (file != null) {
            bundle.putString("saved-image-path", file.getPath());
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        super.onStart();
        this.mUiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_ACTIVITY_STARTED);
        if (this.mPreview.getDrawable() != null) {
            return;
        }
        if (this.mCacheLoadFuture != null) {
            Log.d("Screenshot", "mCacheLoadFuture != null");
            CallbackToFutureAdapter.SafeFuture safeFuture = this.mCacheLoadFuture;
            LongScreenshotActivity$$ExternalSyntheticLambda0 longScreenshotActivity$$ExternalSyntheticLambda0 = new LongScreenshotActivity$$ExternalSyntheticLambda0();
            longScreenshotActivity$$ExternalSyntheticLambda0.f$0 = this;
            longScreenshotActivity$$ExternalSyntheticLambda0.f$1 = safeFuture;
            VarHandle.storeStoreFence();
            safeFuture.delegate.addListener(longScreenshotActivity$$ExternalSyntheticLambda0, this.mUiExecutor);
            this.mCacheLoadFuture = null;
            return;
        }
        LongScreenshotData longScreenshotData = this.mLongScreenshotHolder;
        ScrollCaptureController.LongScreenshot longScreenshot = (ScrollCaptureController.LongScreenshot) longScreenshotData.mLongScreenshot.getAndSet(null);
        if (longScreenshotData.mNeedsMagnification) {
            this.mCropView.mCropInteractionListener = this.mMagnifierView;
        } else {
            this.mCropView.mCropInteractionListener = null;
        }
        if (longScreenshot == null) {
            Log.e("Screenshot", "No long screenshot available!");
            finishAndRemoveTask();
            return;
        }
        Log.i("Screenshot", "Completed: " + longScreenshot);
        this.mLongScreenshot = longScreenshot;
        Drawable drawable = longScreenshot.getDrawable();
        this.mPreview.setImageDrawable(drawable);
        MagnifierView magnifierView = this.mMagnifierView;
        Drawable drawable2 = this.mLongScreenshot.getDrawable();
        int width = this.mLongScreenshot.getWidth();
        int height = this.mLongScreenshot.getHeight();
        magnifierView.mDrawable = drawable2;
        drawable2.setBounds(0, 0, width, height);
        magnifierView.invalidate();
        Log.i("Screenshot", "Completed: " + longScreenshot);
        float fMax = Math.max(0.0f, ((float) (-this.mLongScreenshot.getTop())) / ((float) this.mLongScreenshot.getHeight()));
        float fMin = Math.min(1.0f, 1.0f - (((float) (this.mLongScreenshot.getBottom() - this.mLongScreenshot.getPageHeight())) / ((float) this.mLongScreenshot.getHeight())));
        Log.i("Screenshot", "topFraction: " + fMax);
        Log.i("Screenshot", "bottomFraction: " + fMin);
        this.mEnterTransitionView.setImageDrawable(drawable);
        ImageView imageView = this.mEnterTransitionView;
        LongScreenshotActivity$$ExternalSyntheticLambda4 longScreenshotActivity$$ExternalSyntheticLambda4 = new LongScreenshotActivity$$ExternalSyntheticLambda4(0);
        longScreenshotActivity$$ExternalSyntheticLambda4.f$0 = this;
        longScreenshotActivity$$ExternalSyntheticLambda4.f$1 = fMax;
        longScreenshotActivity$$ExternalSyntheticLambda4.f$2 = fMin;
        VarHandle.storeStoreFence();
        OneShotPreDrawListener.add(imageView, longScreenshotActivity$$ExternalSyntheticLambda4);
        Executor executor = this.mBackgroundExecutor;
        Bitmap bitmap = this.mLongScreenshot.toBitmap();
        File file = new File(getCacheDir(), "long_screenshot_cache.png");
        ImageExporter imageExporter = this.mImageExporter;
        imageExporter.getClass();
        ImageExporter$$ExternalSyntheticLambda1 imageExporter$$ExternalSyntheticLambda1 = new ImageExporter$$ExternalSyntheticLambda1();
        imageExporter$$ExternalSyntheticLambda1.f$0 = imageExporter;
        imageExporter$$ExternalSyntheticLambda1.f$1 = executor;
        imageExporter$$ExternalSyntheticLambda1.f$2 = file;
        imageExporter$$ExternalSyntheticLambda1.f$3 = bitmap;
        VarHandle.storeStoreFence();
        CallbackToFutureAdapter.SafeFuture future = CallbackToFutureAdapter.getFuture(imageExporter$$ExternalSyntheticLambda1);
        this.mCacheSaveFuture = future;
        LongScreenshotActivity$$ExternalSyntheticLambda5 longScreenshotActivity$$ExternalSyntheticLambda5 = new LongScreenshotActivity$$ExternalSyntheticLambda5();
        longScreenshotActivity$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        future.delegate.addListener(longScreenshotActivity$$ExternalSyntheticLambda5, this.mUiExecutor);
    }

    @Override // android.app.Activity
    public final void onStop() {
        super.onStop();
        if (this.mTransitionStarted) {
            finish();
        }
        if (isFinishing()) {
            this.mUiEventLogger.log(ScreenshotEvent.SCREENSHOT_LONG_SCREENSHOT_ACTIVITY_FINISHED);
            ScrollCaptureResponse scrollCaptureResponse = this.mScrollCaptureResponse;
            if (scrollCaptureResponse != null) {
                scrollCaptureResponse.close();
            }
            CallbackToFutureAdapter.SafeFuture safeFuture = this.mCacheSaveFuture;
            if (safeFuture != null) {
                safeFuture.cancel(true);
            }
            File file = this.mSavedImagePath;
            if (file != null) {
                file.delete();
                this.mSavedImagePath = null;
            }
            ScrollCaptureController.LongScreenshot longScreenshot = this.mLongScreenshot;
            if (longScreenshot != null) {
                longScreenshot.release();
            }
        }
    }

    public final void setButtonsEnabled(boolean z) {
        this.mSave.setEnabled(z);
        this.mEdit.setEnabled(z);
        this.mShare.setEnabled(z);
    }

    public final void startExport(PendingAction pendingAction) {
        Drawable drawable = this.mPreview.getDrawable();
        if (drawable == null) {
            Log.e("Screenshot", "No drawable, skipping export!");
            return;
        }
        Rect cropBoundaries = this.mCropView.getCropBoundaries(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        if (cropBoundaries.isEmpty()) {
            Log.w("Screenshot", "Crop bounds empty, skipping export.");
            return;
        }
        updateImageDimensions();
        RenderNode renderNode = new RenderNode("Bitmap Export");
        renderNode.setPosition(0, 0, cropBoundaries.width(), cropBoundaries.height());
        RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
        recordingCanvasBeginRecording.translate(-cropBoundaries.left, -cropBoundaries.top);
        recordingCanvasBeginRecording.clipRect(cropBoundaries);
        drawable.draw(recordingCanvasBeginRecording);
        renderNode.endRecording();
        this.mOutputBitmap = HardwareRenderer.createHardwareBitmap(renderNode, cropBoundaries.width(), cropBoundaries.height());
        Executor executor = this.mBackgroundExecutor;
        UUID uuidRandomUUID = UUID.randomUUID();
        Bitmap bitmap = this.mOutputBitmap;
        ZonedDateTime zonedDateTimeNow = ZonedDateTime.now();
        UserHandle userHandle = this.mScreenshotUserHandle;
        String str = this.mLongScreenshotHolder.mForegroundAppName;
        ImageExporter imageExporter = this.mImageExporter;
        ContentResolver contentResolver = imageExporter.mResolver;
        Bitmap.CompressFormat compressFormat = imageExporter.mCompressFormat;
        ImageExporter.Task task = new ImageExporter.Task(contentResolver, uuidRandomUUID, bitmap, zonedDateTimeNow, compressFormat, imageExporter.mQuality, userHandle, ImageExporter.createFilename(zonedDateTimeNow, compressFormat, 0, str));
        ImageExporter$$ExternalSyntheticLambda0 imageExporter$$ExternalSyntheticLambda0 = new ImageExporter$$ExternalSyntheticLambda0();
        imageExporter$$ExternalSyntheticLambda0.f$0 = executor;
        imageExporter$$ExternalSyntheticLambda0.f$1 = task;
        VarHandle.storeStoreFence();
        CallbackToFutureAdapter.SafeFuture future = CallbackToFutureAdapter.getFuture(imageExporter$$ExternalSyntheticLambda0);
        LongScreenshotActivity$$ExternalSyntheticLambda6 longScreenshotActivity$$ExternalSyntheticLambda6 = new LongScreenshotActivity$$ExternalSyntheticLambda6();
        longScreenshotActivity$$ExternalSyntheticLambda6.f$0 = this;
        longScreenshotActivity$$ExternalSyntheticLambda6.f$1 = pendingAction;
        longScreenshotActivity$$ExternalSyntheticLambda6.f$2 = future;
        VarHandle.storeStoreFence();
        future.delegate.addListener(longScreenshotActivity$$ExternalSyntheticLambda6, this.mUiExecutor);
    }

    public final void updateImageDimensions() {
        int i;
        float intrinsicHeight;
        Drawable drawable = this.mPreview.getDrawable();
        if (drawable == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        float fWidth = bounds.width() / bounds.height();
        int width = (this.mPreview.getWidth() - this.mPreview.getPaddingLeft()) - this.mPreview.getPaddingRight();
        int height = (this.mPreview.getHeight() - this.mPreview.getPaddingTop()) - this.mPreview.getPaddingBottom();
        float f = width;
        float f2 = height;
        float f3 = f / f2;
        int paddingLeft = this.mPreview.getPaddingLeft();
        int paddingTop = this.mPreview.getPaddingTop();
        if (fWidth > f3) {
            int i2 = (int) ((f3 * f2) / fWidth);
            int i3 = (height - i2) / 2;
            CropView cropView = this.mCropView;
            int paddingTop2 = this.mPreview.getPaddingTop() + i3;
            int paddingBottom = this.mPreview.getPaddingBottom() + i3;
            cropView.mExtraTopPadding = paddingTop2;
            cropView.mExtraBottomPadding = paddingBottom;
            cropView.invalidate();
            paddingTop += i3;
            CropView cropView2 = this.mCropView;
            cropView2.mImageWidth = width;
            cropView2.invalidate();
            intrinsicHeight = f / this.mPreview.getDrawable().getIntrinsicWidth();
            height = i2;
            i = i3;
        } else {
            int i4 = (int) ((f * fWidth) / f3);
            paddingLeft += (width - i4) / 2;
            CropView cropView3 = this.mCropView;
            int paddingTop3 = this.mPreview.getPaddingTop();
            int paddingBottom2 = this.mPreview.getPaddingBottom();
            cropView3.mExtraTopPadding = paddingTop3;
            cropView3.mExtraBottomPadding = paddingBottom2;
            cropView3.invalidate();
            CropView cropView4 = this.mCropView;
            cropView4.mImageWidth = (int) (fWidth * f2);
            cropView4.invalidate();
            i = 0;
            intrinsicHeight = f2 / this.mPreview.getDrawable().getIntrinsicHeight();
            width = i4;
        }
        Rect cropBoundaries = this.mCropView.getCropBoundaries(width, height);
        this.mTransitionView.setTranslationX(paddingLeft + cropBoundaries.left);
        this.mTransitionView.setTranslationY(paddingTop + cropBoundaries.top);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.mTransitionView.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = cropBoundaries.width();
        ((ViewGroup.MarginLayoutParams) layoutParams).height = cropBoundaries.height();
        this.mTransitionView.setLayoutParams(layoutParams);
        if (this.mLongScreenshot != null) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.mEnterTransitionView.getLayoutParams();
            float fMax = Math.max(0.0f, (-this.mLongScreenshot.getTop()) / this.mLongScreenshot.getHeight());
            ((ViewGroup.MarginLayoutParams) layoutParams2).width = (int) (drawable.getIntrinsicWidth() * intrinsicHeight);
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = (int) (this.mLongScreenshot.getPageHeight() * intrinsicHeight);
            this.mEnterTransitionView.setLayoutParams(layoutParams2);
            Matrix matrix = new Matrix();
            matrix.setScale(intrinsicHeight, intrinsicHeight);
            matrix.postTranslate(0.0f, (-intrinsicHeight) * drawable.getIntrinsicHeight() * fMax);
            this.mEnterTransitionView.setImageMatrix(matrix);
            this.mEnterTransitionView.setTranslationY((fMax * f2) + this.mPreview.getPaddingTop() + i);
        }
    }
}
