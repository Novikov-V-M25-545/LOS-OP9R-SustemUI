package com.android.systemui.mediaprojection.permission;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.AlertDialog;
import android.app.KeyguardManager;
import android.app.StatusBarManager;
import android.app.compat.CompatChanges;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.hardware.display.DisplayManager;
import android.media.projection.IMediaProjection;
import android.media.projection.IMediaProjectionManager;
import android.media.projection.MediaProjectionConfig;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.BidiFormatter;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Display;
import com.android.systemui.flags.FeatureFlags;
import com.android.systemui.mediaprojection.MediaProjectionMetricsLogger;
import com.android.systemui.mediaprojection.MediaProjectionServiceHelper;
import com.android.systemui.mediaprojection.SessionCreationSource;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDevicePolicyResolver;
import com.android.systemui.mediaprojection.devicepolicy.ScreenCaptureDisabledDialogDelegate;
import com.android.systemui.screencapture.domain.interactor.ScreenCaptureUiInteractor;
import com.android.systemui.statusbar.phone.AlertDialogWithDelegate;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.util.Utils;
import com.android.wm.shell.R;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.EmptyList;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public class MediaProjectionPermissionActivity extends Activity {
    public static final /* synthetic */ int $r8$clinit = 0;
    public AlertDialogWithDelegate mDialog;
    public final KeyguardManager mKeyguardManager;
    public final MediaProjectionMetricsLogger mMediaProjectionMetricsLogger;
    public String mPackageName;
    public final Lazy mScreenCaptureDevicePolicyResolver;
    public final ScreenCaptureDisabledDialogDelegate mScreenCaptureDisabledDialogDelegate;
    public final StatusBarManager mStatusBarManager;
    public int mUid;
    public boolean mReviewGrantedConsentRequired = false;
    public boolean mUserSelectingTask = false;

    public MediaProjectionPermissionActivity(FeatureFlags featureFlags, Lazy lazy, StatusBarManager statusBarManager, KeyguardManager keyguardManager, MediaProjectionMetricsLogger mediaProjectionMetricsLogger, ScreenCaptureDisabledDialogDelegate screenCaptureDisabledDialogDelegate, ScreenCaptureUiInteractor screenCaptureUiInteractor) {
        this.mScreenCaptureDevicePolicyResolver = lazy;
        this.mStatusBarManager = statusBarManager;
        this.mKeyguardManager = keyguardManager;
        this.mMediaProjectionMetricsLogger = mediaProjectionMetricsLogger;
        this.mScreenCaptureDisabledDialogDelegate = screenCaptureDisabledDialogDelegate;
    }

    @Override // android.app.Activity
    public final void finish() {
        if (this.mUserSelectingTask) {
            super.finish();
        } else {
            finish(0, null);
        }
    }

    public final void finishAsCancelled() {
        setResult(0);
        finish(0, null);
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        Iterable<Display> iterable;
        BaseMediaProjectionPermissionDialogDelegate baseMediaProjectionPermissionDialogDelegate;
        Iterable<Display> iterable2;
        super.onCreate(bundle);
        Intent intent = getIntent();
        this.mReviewGrantedConsentRequired = intent.getBooleanExtra("extra_media_projection_user_consent_required", false);
        this.mPackageName = getLaunchedFromPackage();
        if (getCallingPackage() == null) {
            if (!intent.hasExtra("extra_media_projection_package_reusing_consent")) {
                finishAsCancelled();
                return;
            }
            this.mPackageName = intent.getStringExtra("extra_media_projection_package_reusing_consent");
        }
        PackageManager packageManager = getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(this.mPackageName, 0);
            int i = applicationInfo.uid;
            this.mUid = i;
            try {
                String str = this.mPackageName;
                IMediaProjectionManager iMediaProjectionManager = MediaProjectionServiceHelper.service;
                boolean zHasProjectionPermission = iMediaProjectionManager.hasProjectionPermission(i, str);
                MediaProjectionMetricsLogger mediaProjectionMetricsLogger = this.mMediaProjectionMetricsLogger;
                if (zHasProjectionPermission) {
                    if (bundle == null) {
                        mediaProjectionMetricsLogger.notifyProjectionInitiated(this.mUid, SessionCreationSource.APP);
                    }
                    int i2 = this.mUid;
                    String str2 = this.mPackageName;
                    IMediaProjection projection = this.mReviewGrantedConsentRequired ? iMediaProjectionManager.getProjection(i2, str2) : null;
                    if (projection == null) {
                        projection = iMediaProjectionManager.createProjection(i2, str2, 0, false, 0);
                    }
                    ActivityOptions.LaunchCookie launchCookie = (ActivityOptions.LaunchCookie) intent.getParcelableExtra("android.media.projection.extra.EXTRA_LAUNCH_COOKIE", ActivityOptions.LaunchCookie.class);
                    if (launchCookie != null) {
                        projection.setLaunchCookie(launchCookie);
                    }
                    Intent intent2 = new Intent();
                    intent2.putExtra("android.media.projection.extra.EXTRA_MEDIA_PROJECTION", projection.asBinder());
                    setResult(-1, intent2);
                    finish(1, projection);
                    return;
                }
                if (((ScreenCaptureDevicePolicyResolver) this.mScreenCaptureDevicePolicyResolver.get()).isScreenCaptureCompletelyDisabled(UserHandle.getUserHandleForUid(getLaunchedFromUid()))) {
                    ScreenCaptureDisabledDialogDelegate screenCaptureDisabledDialogDelegate = this.mScreenCaptureDisabledDialogDelegate;
                    screenCaptureDisabledDialogDelegate.getClass();
                    AlertDialog alertDialogCreate = new AlertDialog.Builder(screenCaptureDisabledDialogDelegate.context, R.style.Theme_SystemUI_Dialog).create();
                    alertDialogCreate.getClass();
                    screenCaptureDisabledDialogDelegate.initDialog(alertDialogCreate);
                    setUpDialog(alertDialogCreate);
                    alertDialogCreate.show();
                    finishAsCancelled();
                    return;
                }
                String string = applicationInfo.loadLabel(packageManager).toString();
                int length = string.length();
                int iCharCount = 0;
                while (iCharCount < length) {
                    int iCodePointAt = string.codePointAt(iCharCount);
                    int type = Character.getType(iCodePointAt);
                    if (type == 13 || type == 15 || type == 14) {
                        string = string.substring(0, iCharCount).concat("…");
                        break;
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                if (string.isEmpty()) {
                    string = this.mPackageName;
                }
                TextPaint textPaint = new TextPaint();
                textPaint.setTextSize(42.0f);
                String strUnicodeWrap = BidiFormatter.getInstance().unicodeWrap(TextUtils.ellipsize(string, textPaint, 500.0f, TextUtils.TruncateAt.END).toString());
                if (strUnicodeWrap == null || strUnicodeWrap.isEmpty()) {
                    strUnicodeWrap = this.mPackageName;
                }
                String str3 = strUnicodeWrap;
                boolean zIsHeadlessRemoteDisplayProvider = Utils.isHeadlessRemoteDisplayProvider(packageManager, this.mPackageName);
                if (bundle == null) {
                    mediaProjectionMetricsLogger.notifyProjectionInitiated(this.mUid, zIsHeadlessRemoteDisplayProvider ? SessionCreationSource.CAST : SessionCreationSource.APP);
                }
                Context contextCreateDisplayContext = createDisplayContext(getDisplay());
                boolean zIsChangeEnabled = CompatChanges.isChangeEnabled(316897322L, this.mPackageName, UserHandle.getUserHandleForUid(getLaunchedFromUid()));
                Intent intent3 = getIntent();
                MediaProjectionConfig mediaProjectionConfig = intent3 == null ? null : (MediaProjectionConfig) intent3.getParcelableExtra("android.media.projection.extra.EXTRA_MEDIA_PROJECTION_CONFIG");
                MediaProjectionPermissionActivity$$ExternalSyntheticLambda1 mediaProjectionPermissionActivity$$ExternalSyntheticLambda1 = new MediaProjectionPermissionActivity$$ExternalSyntheticLambda1();
                mediaProjectionPermissionActivity$$ExternalSyntheticLambda1.f$0 = this;
                mediaProjectionPermissionActivity$$ExternalSyntheticLambda1.f$1 = zIsHeadlessRemoteDisplayProvider;
                VarHandle.storeStoreFence();
                MediaProjectionPermissionActivity$$ExternalSyntheticLambda2 mediaProjectionPermissionActivity$$ExternalSyntheticLambda2 = new MediaProjectionPermissionActivity$$ExternalSyntheticLambda2(0);
                mediaProjectionPermissionActivity$$ExternalSyntheticLambda2.f$0 = this;
                VarHandle.storeStoreFence();
                int[] iArr = MediaProjectionPermissionUtils.RECORDABLE_DISPLAY_TYPES;
                if (zIsHeadlessRemoteDisplayProvider) {
                    int i3 = this.mUid;
                    String string2 = (zIsChangeEnabled || mediaProjectionConfig == null || mediaProjectionConfig.getRegionToCapture() != 1) ? null : contextCreateDisplayContext.getString(R.string.media_projection_entry_app_permission_dialog_single_app_disabled, str3);
                    List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new ScreenShareOption(1, R.string.media_projection_entry_cast_permission_dialog_option_text_entire_screen, R.string.media_projection_entry_cast_permission_dialog_warning_entire_screen, R.string.media_projection_entry_cast_permission_dialog_continue_entire_screen, 0, 112, null, null));
                    DisplayManager displayManager = (DisplayManager) contextCreateDisplayContext.getSystemService(DisplayManager.class);
                    if (displayManager == null) {
                        iterable2 = EmptyList.INSTANCE;
                    } else {
                        Display[] displays = displayManager.getDisplays();
                        ArrayList arrayList = new ArrayList();
                        for (Display display : displays) {
                            if (display.getDisplayId() != 0 && ArraysKt.indexOf(display.getType(), iArr) >= 0) {
                                arrayList.add(display);
                            }
                        }
                        iterable2 = arrayList;
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable2, 10));
                    for (Display display2 : iterable2) {
                        arrayList2.add(new ScreenShareOption(1, R.string.media_projection_entry_cast_permission_dialog_option_text_entire_screen_for_display, R.string.media_projection_entry_app_permission_dialog_warning_entire_screen, R.string.media_projection_entry_app_permission_dialog_continue_entire_screen, display2.getDisplayId(), 32, null, display2.getName()));
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList2, listMutableListOf);
                    ScreenShareOption screenShareOption = new ScreenShareOption(0, R.string.media_projection_entry_cast_permission_dialog_option_text_single_app, R.string.media_projection_entry_cast_permission_dialog_warning_single_app, R.string.media_projection_entry_generic_permission_dialog_continue_single_app, 0, 80, string2, null);
                    if (string2 != null) {
                        listMutableListOf.add(screenShareOption);
                    } else {
                        listMutableListOf.add(0, screenShareOption);
                    }
                    SystemCastPermissionDialogDelegate systemCastPermissionDialogDelegate = new SystemCastPermissionDialogDelegate(CollectionsKt.toList(listMutableListOf), str3, i3, this.mMediaProjectionMetricsLogger, Integer.valueOf(R.drawable.ic_cast_connected));
                    systemCastPermissionDialogDelegate.onStartRecordingClicked = mediaProjectionPermissionActivity$$ExternalSyntheticLambda1;
                    systemCastPermissionDialogDelegate.onCancelClicked = mediaProjectionPermissionActivity$$ExternalSyntheticLambda2;
                    VarHandle.storeStoreFence();
                    baseMediaProjectionPermissionDialogDelegate = systemCastPermissionDialogDelegate;
                } else {
                    int i4 = this.mUid;
                    String string3 = (zIsChangeEnabled || mediaProjectionConfig == null || mediaProjectionConfig.getRegionToCapture() != 1) ? null : contextCreateDisplayContext.getString(R.string.media_projection_entry_app_permission_dialog_single_app_disabled, str3);
                    List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(new ScreenShareOption(1, R.string.media_projection_entry_app_permission_dialog_option_text_entire_screen, R.string.media_projection_entry_app_permission_dialog_warning_entire_screen, R.string.media_projection_entry_app_permission_dialog_continue_entire_screen, 0, 112, null, null));
                    DisplayManager displayManager2 = (DisplayManager) contextCreateDisplayContext.getSystemService(DisplayManager.class);
                    if (displayManager2 == null) {
                        iterable = EmptyList.INSTANCE;
                    } else {
                        Display[] displays2 = displayManager2.getDisplays();
                        ArrayList arrayList3 = new ArrayList();
                        for (Display display3 : displays2) {
                            if (display3.getDisplayId() != 0 && ArraysKt.indexOf(display3.getType(), iArr) >= 0) {
                                arrayList3.add(display3);
                            }
                        }
                        iterable = arrayList3;
                    }
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                    for (Display display4 : iterable) {
                        arrayList4.add(new ScreenShareOption(1, R.string.screen_share_permission_dialog_option_text_entire_screen_for_display, R.string.media_projection_entry_app_permission_dialog_warning_entire_screen, R.string.media_projection_entry_app_permission_dialog_continue_entire_screen, display4.getDisplayId(), 32, null, display4.getName()));
                    }
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList4, listMutableListOf2);
                    ScreenShareOption screenShareOption2 = new ScreenShareOption(0, R.string.media_projection_entry_app_permission_dialog_option_text_single_app, R.string.media_projection_entry_app_permission_dialog_warning_single_app, R.string.media_projection_entry_generic_permission_dialog_continue_single_app, 0, 80, string3, null);
                    if (string3 != null) {
                        listMutableListOf2.add(screenShareOption2);
                    } else {
                        listMutableListOf2.add(0, screenShareOption2);
                    }
                    ShareToAppPermissionDialogDelegate shareToAppPermissionDialogDelegate = new ShareToAppPermissionDialogDelegate(listMutableListOf2, str3, i4, this.mMediaProjectionMetricsLogger, Integer.valueOf(R.drawable.ic_present_to_all));
                    shareToAppPermissionDialogDelegate.onStartRecordingClicked = mediaProjectionPermissionActivity$$ExternalSyntheticLambda1;
                    shareToAppPermissionDialogDelegate.onCancelClicked = mediaProjectionPermissionActivity$$ExternalSyntheticLambda2;
                    VarHandle.storeStoreFence();
                    baseMediaProjectionPermissionDialogDelegate = shareToAppPermissionDialogDelegate;
                }
                AlertDialogWithDelegate alertDialogWithDelegate = new AlertDialogWithDelegate(contextCreateDisplayContext, baseMediaProjectionPermissionDialogDelegate);
                this.mDialog = alertDialogWithDelegate;
                setUpDialog(alertDialogWithDelegate);
                AlertDialogWithDelegate alertDialogWithDelegate2 = this.mDialog;
                Objects.requireNonNull(alertDialogWithDelegate2);
                final MediaProjectionPermissionActivity$$ExternalSyntheticLambda2 mediaProjectionPermissionActivity$$ExternalSyntheticLambda22 = new MediaProjectionPermissionActivity$$ExternalSyntheticLambda2(2);
                mediaProjectionPermissionActivity$$ExternalSyntheticLambda22.f$0 = alertDialogWithDelegate2;
                VarHandle.storeStoreFence();
                if (this.mKeyguardManager.isDeviceLocked()) {
                    this.mKeyguardManager.requestDismissKeyguard(this, new KeyguardManager.KeyguardDismissCallback() { // from class: com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity.1
                        @Override // android.app.KeyguardManager.KeyguardDismissCallback
                        public final void onDismissCancelled() {
                            MediaProjectionPermissionActivity mediaProjectionPermissionActivity = MediaProjectionPermissionActivity.this;
                            int i5 = MediaProjectionPermissionActivity.$r8$clinit;
                            mediaProjectionPermissionActivity.finishAsCancelled();
                        }

                        @Override // android.app.KeyguardManager.KeyguardDismissCallback
                        public final void onDismissError() {
                            MediaProjectionPermissionActivity mediaProjectionPermissionActivity = MediaProjectionPermissionActivity.this;
                            int i5 = MediaProjectionPermissionActivity.$r8$clinit;
                            mediaProjectionPermissionActivity.finishAsCancelled();
                        }

                        @Override // android.app.KeyguardManager.KeyguardDismissCallback
                        public final void onDismissSucceeded() {
                            mediaProjectionPermissionActivity$$ExternalSyntheticLambda22.run();
                        }
                    });
                } else {
                    mediaProjectionPermissionActivity$$ExternalSyntheticLambda22.run();
                }
                if (bundle == null) {
                    mediaProjectionMetricsLogger.notifyPermissionRequestDisplayed(this.mUid);
                }
            } catch (RemoteException e) {
                Log.e("MediaProjectionPermissionActivity", "Error checking projection permissions", e);
                finishAsCancelled();
            }
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("MediaProjectionPermissionActivity", "Unable to look up package name", e2);
            finishAsCancelled();
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AlertDialogWithDelegate alertDialogWithDelegate = this.mDialog;
        if (alertDialogWithDelegate != null) {
            alertDialogWithDelegate.setOnDismissListener(null);
            this.mDialog.setOnCancelListener(null);
            this.mDialog.dismiss();
        }
    }

    public final void setUpDialog(AlertDialog alertDialog) {
        MediaProjectionPermissionActivity$$ExternalSyntheticLambda2 mediaProjectionPermissionActivity$$ExternalSyntheticLambda2 = new MediaProjectionPermissionActivity$$ExternalSyntheticLambda2(1);
        mediaProjectionPermissionActivity$$ExternalSyntheticLambda2.f$0 = this;
        VarHandle.storeStoreFence();
        SystemUIDialog.registerDismissListener(alertDialog, mediaProjectionPermissionActivity$$ExternalSyntheticLambda2);
        SystemUIDialog.applyFlags(alertDialog, false);
        SystemUIDialog.setDialogSize(alertDialog);
        MediaProjectionPermissionActivity$$ExternalSyntheticLambda4 mediaProjectionPermissionActivity$$ExternalSyntheticLambda4 = new MediaProjectionPermissionActivity$$ExternalSyntheticLambda4();
        mediaProjectionPermissionActivity$$ExternalSyntheticLambda4.f$0 = this;
        VarHandle.storeStoreFence();
        alertDialog.setOnCancelListener(mediaProjectionPermissionActivity$$ExternalSyntheticLambda4);
        alertDialog.create();
        alertDialog.getButton(-1).setFilterTouchesWhenObscured(true);
        alertDialog.getWindow().addSystemFlags(LineageHardwareManager.FEATURE_TOUCHSCREEN_GESTURES);
    }

    public final void finish(int i, IMediaProjection iMediaProjection) {
        boolean z = this.mReviewGrantedConsentRequired;
        IMediaProjectionManager iMediaProjectionManager = MediaProjectionServiceHelper.service;
        MediaProjectionServiceHelper.Companion.setReviewedConsentIfNeeded(i, z, iMediaProjection);
        super.finish();
    }
}
