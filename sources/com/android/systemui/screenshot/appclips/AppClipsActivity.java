package com.android.systemui.screenshot.appclips;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import android.os.UserHandle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.android.internal.logging.UiEventLogger;
import com.android.systemui.screenshot.appclips.AppClipsViewModel;
import com.android.systemui.screenshot.scroll.CropView;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.settings.UserTrackerImpl;
import com.android.wm.shell.R;
import com.google.common.util.concurrent.AbstractTransformFuture;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.invoke.VarHandle;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class AppClipsActivity extends ComponentActivity {
    public static final PackageManager.ApplicationInfoFlags APPLICATION_INFO_FLAGS = PackageManager.ApplicationInfoFlags.of(0);
    public TextView mBacklinksCrossProfileError;
    public TextView mBacklinksDataTextView;
    public CheckBox mBacklinksIncludeDataCheckBox;
    public String mCallingPackageName;
    public int mCallingPackageUid;
    public Button mCancel;
    public CropView mCropView;
    public View mLayout;
    public final PackageManager mPackageManager;
    public ImageView mPreview;
    public ResultReceiver mResultReceiver;
    public View mRoot;
    public Button mSave;
    public final UiEventLogger mUiEventLogger;
    public final UserTracker mUserTracker;
    public AppClipsViewModel mViewModel;
    public final AppClipsViewModel.Factory mViewModelFactory;
    public final AnonymousClass1 mBroadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.screenshot.appclips.AppClipsActivity.1
        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            if (!AppClipsTrampolineActivity.ACTION_FINISH_FROM_TRAMPOLINE.equals(intent.getAction()) || AppClipsActivity.this.isFinishing()) {
                return;
            }
            AppClipsActivity appClipsActivity = AppClipsActivity.this;
            appClipsActivity.mResultReceiver = null;
            appClipsActivity.finish();
        }
    };
    public final IntentFilter mIntentFilter = new IntentFilter(AppClipsTrampolineActivity.ACTION_FINISH_FROM_TRAMPOLINE);

    public static void $r8$lambda$stcjMVf1JwQ0vVO3T941Qunv0VY(AppClipsActivity appClipsActivity, View view) {
        appClipsActivity.mSave.setEnabled(false);
        appClipsActivity.mCancel.setEnabled(false);
        if (view.getId() != R.id.save) {
            appClipsActivity.setError(2);
            appClipsActivity.finish();
            return;
        }
        Drawable drawable = appClipsActivity.mPreview.getDrawable();
        if (drawable == null) {
            appClipsActivity.setError(1);
            appClipsActivity.finish();
            return;
        }
        Rect cropBoundaries = appClipsActivity.mCropView.getCropBoundaries(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        if (cropBoundaries.isEmpty()) {
            appClipsActivity.setError(1);
            appClipsActivity.finish();
            return;
        }
        appClipsActivity.updateImageDimensions();
        AppClipsViewModel appClipsViewModel = appClipsActivity.mViewModel;
        UserHandle user = appClipsActivity.getUser();
        Executor executor = appClipsViewModel.mBgExecutor;
        AppClipsViewModel$$ExternalSyntheticLambda1 appClipsViewModel$$ExternalSyntheticLambda1 = new AppClipsViewModel$$ExternalSyntheticLambda1();
        appClipsViewModel$$ExternalSyntheticLambda1.f$0 = appClipsViewModel;
        appClipsViewModel$$ExternalSyntheticLambda1.f$1 = drawable;
        appClipsViewModel$$ExternalSyntheticLambda1.f$2 = cropBoundaries;
        appClipsViewModel$$ExternalSyntheticLambda1.f$3 = user;
        VarHandle.storeStoreFence();
        executor.execute(appClipsViewModel$$ExternalSyntheticLambda1);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.android.systemui.screenshot.appclips.AppClipsActivity$1] */
    public AppClipsActivity(AppClipsViewModel.Factory factory, PackageManager packageManager, UserTracker userTracker, UiEventLogger uiEventLogger) {
        this.mViewModelFactory = factory;
        this.mPackageManager = packageManager;
        this.mUserTracker = userTracker;
        this.mUiEventLogger = uiEventLogger;
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i = 0;
        overridePendingTransition(0, 0);
        super.onCreate(bundle);
        registerReceiver(this.mBroadcastReceiver, this.mIntentFilter, "com.android.systemui.permission.SELF", null, 4);
        Intent intent = getIntent();
        String stringExtra = intent.getStringExtra(AppClipsTrampolineActivity.EXTRA_CALLING_PACKAGE_NAME);
        this.mCallingPackageName = stringExtra;
        this.mCallingPackageUid = 0;
        try {
            this.mCallingPackageUid = this.mPackageManager.getApplicationInfoAsUser(stringExtra, APPLICATION_INFO_FLAGS, ((UserTrackerImpl) this.mUserTracker).getUserId()).uid;
        } catch (PackageManager.NameNotFoundException e) {
            Log.d("AppClipsActivity", "Couldn't find notes app UID " + e);
        }
        ResultReceiver resultReceiver = (ResultReceiver) intent.getParcelableExtra(AppClipsTrampolineActivity.EXTRA_RESULT_RECEIVER, ResultReceiver.class);
        this.mResultReceiver = resultReceiver;
        int i2 = 1;
        if (resultReceiver == null) {
            setError(1);
            finish();
            return;
        }
        View viewInflate = getLayoutInflater().inflate(R.layout.app_clips_screenshot, (ViewGroup) null);
        this.mLayout = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.root);
        this.mRoot = viewFindViewById;
        AppClipsActivity$$ExternalSyntheticLambda0 appClipsActivity$$ExternalSyntheticLambda0 = new AppClipsActivity$$ExternalSyntheticLambda0();
        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
        ViewCompat.Api21Impl.setOnApplyWindowInsetsListener(viewFindViewById, appClipsActivity$$ExternalSyntheticLambda0);
        this.mSave = (Button) this.mLayout.findViewById(R.id.save);
        this.mCancel = (Button) this.mLayout.findViewById(R.id.cancel);
        Button button = this.mSave;
        AppClipsActivity$$ExternalSyntheticLambda1 appClipsActivity$$ExternalSyntheticLambda1 = new AppClipsActivity$$ExternalSyntheticLambda1(i);
        appClipsActivity$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        button.setOnClickListener(appClipsActivity$$ExternalSyntheticLambda1);
        Button button2 = this.mCancel;
        AppClipsActivity$$ExternalSyntheticLambda1 appClipsActivity$$ExternalSyntheticLambda12 = new AppClipsActivity$$ExternalSyntheticLambda1(i);
        appClipsActivity$$ExternalSyntheticLambda12.f$0 = this;
        VarHandle.storeStoreFence();
        button2.setOnClickListener(appClipsActivity$$ExternalSyntheticLambda12);
        this.mCropView = (CropView) this.mLayout.findViewById(R.id.crop_view);
        ImageView imageView = (ImageView) this.mLayout.findViewById(R.id.preview);
        this.mPreview = imageView;
        AppClipsActivity$$ExternalSyntheticLambda2 appClipsActivity$$ExternalSyntheticLambda2 = new AppClipsActivity$$ExternalSyntheticLambda2();
        appClipsActivity$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        imageView.addOnLayoutChangeListener(appClipsActivity$$ExternalSyntheticLambda2);
        this.mBacklinksDataTextView = (TextView) this.mLayout.findViewById(R.id.backlinks_data);
        CheckBox checkBox = (CheckBox) this.mLayout.findViewById(R.id.backlinks_include_data);
        this.mBacklinksIncludeDataCheckBox = checkBox;
        AppClipsActivity$$ExternalSyntheticLambda3 appClipsActivity$$ExternalSyntheticLambda3 = new AppClipsActivity$$ExternalSyntheticLambda3();
        appClipsActivity$$ExternalSyntheticLambda3.f$0 = this;
        VarHandle.storeStoreFence();
        checkBox.setOnCheckedChangeListener(appClipsActivity$$ExternalSyntheticLambda3);
        this.mBacklinksCrossProfileError = (TextView) this.mLayout.findViewById(R.id.backlinks_cross_profile_error);
        AppClipsViewModel appClipsViewModel = (AppClipsViewModel) new ViewModelProvider(this, this.mViewModelFactory).get(Reflection.getOrCreateKotlinClass(AppClipsViewModel.class));
        this.mViewModel = appClipsViewModel;
        MutableLiveData mutableLiveData = appClipsViewModel.mScreenshotLiveData;
        AppClipsActivity$$ExternalSyntheticLambda5 appClipsActivity$$ExternalSyntheticLambda5 = new AppClipsActivity$$ExternalSyntheticLambda5(i2);
        appClipsActivity$$ExternalSyntheticLambda5.f$0 = this;
        VarHandle.storeStoreFence();
        mutableLiveData.observe(this, appClipsActivity$$ExternalSyntheticLambda5);
        MutableLiveData mutableLiveData2 = this.mViewModel.mResultLiveData;
        AppClipsActivity$$ExternalSyntheticLambda5 appClipsActivity$$ExternalSyntheticLambda52 = new AppClipsActivity$$ExternalSyntheticLambda5(i);
        appClipsActivity$$ExternalSyntheticLambda52.f$0 = this;
        VarHandle.storeStoreFence();
        mutableLiveData2.observe(this, appClipsActivity$$ExternalSyntheticLambda52);
        MutableLiveData mutableLiveData3 = this.mViewModel.mErrorLiveData;
        AppClipsActivity$$ExternalSyntheticLambda5 appClipsActivity$$ExternalSyntheticLambda53 = new AppClipsActivity$$ExternalSyntheticLambda5(2);
        appClipsActivity$$ExternalSyntheticLambda53.f$0 = this;
        VarHandle.storeStoreFence();
        mutableLiveData3.observe(this, appClipsActivity$$ExternalSyntheticLambda53);
        MutableLiveData mutableLiveData4 = this.mViewModel.mBacklinksLiveData;
        AppClipsActivity$$ExternalSyntheticLambda5 appClipsActivity$$ExternalSyntheticLambda54 = new AppClipsActivity$$ExternalSyntheticLambda5(3);
        appClipsActivity$$ExternalSyntheticLambda54.f$0 = this;
        VarHandle.storeStoreFence();
        mutableLiveData4.observe(this, appClipsActivity$$ExternalSyntheticLambda54);
        MutableLiveData mutableLiveData5 = this.mViewModel.mSelectedBacklinksLiveData;
        AppClipsActivity$$ExternalSyntheticLambda5 appClipsActivity$$ExternalSyntheticLambda55 = new AppClipsActivity$$ExternalSyntheticLambda5(4);
        appClipsActivity$$ExternalSyntheticLambda55.f$0 = this;
        VarHandle.storeStoreFence();
        mutableLiveData5.observe(this, appClipsActivity$$ExternalSyntheticLambda55);
        if (bundle == null) {
            int displayId = getDisplayId();
            AppClipsViewModel appClipsViewModel2 = this.mViewModel;
            Executor executor = appClipsViewModel2.mBgExecutor;
            AppClipsViewModel$$ExternalSyntheticLambda0 appClipsViewModel$$ExternalSyntheticLambda0 = new AppClipsViewModel$$ExternalSyntheticLambda0();
            appClipsViewModel$$ExternalSyntheticLambda0.f$0 = appClipsViewModel2;
            appClipsViewModel$$ExternalSyntheticLambda0.f$1 = displayId;
            VarHandle.storeStoreFence();
            executor.execute(appClipsViewModel$$ExternalSyntheticLambda0);
            Set setOf = Set.of(Integer.valueOf(getTaskId()), Integer.valueOf(intent.getIntExtra(AppClipsTrampolineActivity.EXTRA_CALLING_PACKAGE_TASK_ID, -1)));
            AppClipsViewModel appClipsViewModel3 = this.mViewModel;
            appClipsViewModel3.getClass();
            boolean z = Build.IS_DEBUGGABLE;
            String simpleName = Reflection.getOrCreateKotlinClass(AppClipsViewModel.class).getSimpleName();
            if (simpleName == null) {
                simpleName = "";
            }
            if (z) {
                Log.println(3, simpleName, "Backlinks triggered");
            }
            SettableFuture settableFuture = new SettableFuture();
            Executor executor2 = appClipsViewModel3.mBgExecutor;
            AppClipsViewModel$$ExternalSyntheticLambda6 appClipsViewModel$$ExternalSyntheticLambda6 = new AppClipsViewModel$$ExternalSyntheticLambda6();
            appClipsViewModel$$ExternalSyntheticLambda6.f$0 = appClipsViewModel3;
            appClipsViewModel$$ExternalSyntheticLambda6.f$1 = displayId;
            appClipsViewModel$$ExternalSyntheticLambda6.f$2 = settableFuture;
            VarHandle.storeStoreFence();
            executor2.execute(appClipsViewModel$$ExternalSyntheticLambda6);
            TimeUnit timeUnit = TimeUnit.SECONDS;
            ListenableFuture listenableFutureWithTimeout = Futures.withTimeout(settableFuture, Executors.newSingleThreadScheduledExecutor());
            AppClipsViewModel$$ExternalSyntheticLambda4 appClipsViewModel$$ExternalSyntheticLambda4 = new AppClipsViewModel$$ExternalSyntheticLambda4();
            appClipsViewModel$$ExternalSyntheticLambda4.f$0 = appClipsViewModel3;
            appClipsViewModel$$ExternalSyntheticLambda4.f$1 = setOf;
            VarHandle.storeStoreFence();
            AbstractTransformFuture.TransformFuture transformFutureTransform = Futures.transform(listenableFutureWithTimeout, appClipsViewModel$$ExternalSyntheticLambda4, appClipsViewModel3.mBgExecutor);
            AppClipsViewModel$$ExternalSyntheticLambda5 appClipsViewModel$$ExternalSyntheticLambda5 = new AppClipsViewModel$$ExternalSyntheticLambda5();
            Executor executor3 = appClipsViewModel3.mBgExecutor;
            int i3 = AbstractTransformFuture.$r8$clinit;
            executor3.getClass();
            AbstractTransformFuture.AsyncTransformFuture asyncTransformFuture = new AbstractTransformFuture.AsyncTransformFuture();
            asyncTransformFuture.inputFuture = transformFutureTransform;
            asyncTransformFuture.function = appClipsViewModel$$ExternalSyntheticLambda5;
            transformFutureTransform.addListener(asyncTransformFuture, MoreExecutors.rejectionPropagatingExecutor(executor3, asyncTransformFuture));
            AppClipsViewModel.AnonymousClass1 anonymousClass1 = new AppClipsViewModel.AnonymousClass1();
            anonymousClass1.this$0 = appClipsViewModel3;
            VarHandle.storeStoreFence();
            Futures.addCallback(asyncTransformFuture, anonymousClass1, appClipsViewModel3.mMainExecutor);
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        unregisterReceiver(this.mBroadcastReceiver);
        if (isFinishing() && this.mViewModel.mErrorLiveData.getValue() == null && this.mViewModel.mResultLiveData.getValue() == null) {
            setError(1);
        }
    }

    public final void setError(int i) {
        if (this.mResultReceiver == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("android.intent.extra.CAPTURE_CONTENT_FOR_NOTE_STATUS_CODE", i);
        try {
            this.mResultReceiver.send(-1, bundle);
            if (i == 2) {
                this.mUiEventLogger.log(AppClipsEvent.SCREENSHOT_FOR_NOTE_CANCELLED, this.mCallingPackageUid, this.mCallingPackageName);
            }
        } catch (Exception e) {
            Log.e("AppClipsActivity", "Error while sending trampoline activity error code: " + i, e);
        }
        this.mResultReceiver = null;
    }

    public final void updateImageDimensions() {
        Drawable drawable = this.mPreview.getDrawable();
        if (drawable == null) {
            return;
        }
        Rect bounds = drawable.getBounds();
        float fWidth = bounds.width() / bounds.height();
        int width = (this.mPreview.getWidth() - this.mPreview.getPaddingLeft()) - this.mPreview.getPaddingRight();
        int height = (this.mPreview.getHeight() - this.mPreview.getPaddingTop()) - this.mPreview.getPaddingBottom();
        float f = height;
        float f2 = width / f;
        if (fWidth > f2) {
            int i = (height - ((int) ((f * f2) / fWidth))) / 2;
            CropView cropView = this.mCropView;
            cropView.mExtraTopPadding = i;
            cropView.mExtraBottomPadding = i;
            cropView.invalidate();
            CropView cropView2 = this.mCropView;
            cropView2.mImageWidth = width;
            cropView2.invalidate();
            return;
        }
        CropView cropView3 = this.mCropView;
        int paddingTop = this.mPreview.getPaddingTop();
        int paddingBottom = this.mPreview.getPaddingBottom();
        cropView3.mExtraTopPadding = paddingTop;
        cropView3.mExtraBottomPadding = paddingBottom;
        cropView3.invalidate();
        CropView cropView4 = this.mCropView;
        cropView4.mImageWidth = (int) (f * fWidth);
        cropView4.invalidate();
    }
}
