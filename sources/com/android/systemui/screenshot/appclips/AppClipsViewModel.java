package com.android.systemui.screenshot.appclips;

import android.app.IActivityTaskManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.util.Log;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.android.systemui.screenshot.AssistContentRequester;
import com.android.systemui.screenshot.ImageExporter;
import com.google.common.util.concurrent.FutureCallback;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppClipsViewModel extends ViewModel {
    public AppClipsCrossProcessHelper mAppClipsCrossProcessHelper;
    public AssistContentRequester mAssistContentRequester;
    public IActivityTaskManager mAtmService;
    public MutableLiveData mBacklinksLiveData;
    public Executor mBgExecutor;
    public Context mContext;
    public MutableLiveData mErrorLiveData;
    public ImageExporter mImageExporter;
    public Executor mMainExecutor;
    public MutableLiveData mResultLiveData;
    public MutableLiveData mScreenshotLiveData;
    public MutableLiveData mSelectedBacklinksLiveData;

    /* JADX INFO: renamed from: com.android.systemui.screenshot.appclips.AppClipsViewModel$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements FutureCallback {
        public /* synthetic */ AppClipsViewModel this$0;

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onFailure(Throwable th) {
            Log.e("AppClipsViewModel", "Error querying for Backlinks data", th);
        }

        @Override // com.google.common.util.concurrent.FutureCallback
        public final void onSuccess(Object obj) {
            List list = (List) obj;
            AppClipsViewModel appClipsViewModel = this.this$0;
            if (list == null || list.isEmpty()) {
                return;
            }
            appClipsViewModel.mBacklinksLiveData.setValue(list);
            appClipsViewModel.mSelectedBacklinksLiveData.setValue((InternalBacklinksData) list.get(0));
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory implements ViewModelProvider.Factory {
        public AppClipsCrossProcessHelper mAppClipsCrossProcessHelper;
        public AssistContentRequester mAssistContentRequester;
        public IActivityTaskManager mAtmService;
        public Executor mBgExecutor;
        public Context mContext;
        public ImageExporter mImageExporter;
        public Executor mMainExecutor;

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final ViewModel create(Class cls) {
            if (cls != AppClipsViewModel.class) {
                throw new IllegalArgumentException();
            }
            AppClipsCrossProcessHelper appClipsCrossProcessHelper = this.mAppClipsCrossProcessHelper;
            ImageExporter imageExporter = this.mImageExporter;
            IActivityTaskManager iActivityTaskManager = this.mAtmService;
            AssistContentRequester assistContentRequester = this.mAssistContentRequester;
            Context context = this.mContext;
            Executor executor = this.mMainExecutor;
            Executor executor2 = this.mBgExecutor;
            AppClipsViewModel appClipsViewModel = new AppClipsViewModel();
            appClipsViewModel.mAppClipsCrossProcessHelper = appClipsCrossProcessHelper;
            appClipsViewModel.mImageExporter = imageExporter;
            appClipsViewModel.mAtmService = iActivityTaskManager;
            appClipsViewModel.mAssistContentRequester = assistContentRequester;
            appClipsViewModel.mContext = context;
            appClipsViewModel.mMainExecutor = executor;
            appClipsViewModel.mBgExecutor = executor2;
            appClipsViewModel.mScreenshotLiveData = new MutableLiveData();
            appClipsViewModel.mResultLiveData = new MutableLiveData();
            appClipsViewModel.mErrorLiveData = new MutableLiveData();
            appClipsViewModel.mBacklinksLiveData = new MutableLiveData();
            appClipsViewModel.mSelectedBacklinksLiveData = new MutableLiveData();
            VarHandle.storeStoreFence();
            return appClipsViewModel;
        }
    }

    public static Intent getMainLauncherIntentForTask(PackageManager packageManager, String str) {
        Intent intent = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.LAUNCHER").setPackage(str);
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
        if (resolveInfoResolveActivity != null) {
            intent.setComponent(resolveInfoResolveActivity.getComponentInfo().getComponentName());
        }
        return intent;
    }

    public final BacklinkDisplayInfo getInfoThatResolvesIntent(Intent intent, InternalTaskInfo internalTaskInfo) {
        String str;
        PackageManager packageManager = internalTaskInfo.packageManager;
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
        if (listQueryIntentActivities.isEmpty()) {
            boolean z = Build.IS_DEBUGGABLE;
            String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            str = simpleName != null ? simpleName : "";
            if (z) {
                Log.println(3, str, "getInfoThatResolvesIntent: could not resolve backlink intent");
            }
            return null;
        }
        ActivityInfo activityInfo = listQueryIntentActivities.get(0).activityInfo;
        if (activityInfo == null) {
            boolean z2 = Build.IS_DEBUGGABLE;
            String simpleName2 = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
            str = simpleName2 != null ? simpleName2 : "";
            if (z2) {
                Log.println(3, str, "getInfoThatResolvesIntent: could not find activity info for backlink intent");
            }
            return null;
        }
        if (getMainLauncherIntentForTask(packageManager, activityInfo.packageName).resolveActivity(packageManager) != null) {
            return new BacklinkDisplayInfo(activityInfo.loadIcon(packageManager), activityInfo.loadLabel(packageManager).toString());
        }
        boolean z3 = Build.IS_DEBUGGABLE;
        String simpleName3 = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        str = simpleName3 != null ? simpleName3 : "";
        if (z3) {
            Log.println(3, str, "getInfoThatResolvesIntent: ignoring resolved backlink app as it cannot start through launcher");
        }
        return null;
    }
}
