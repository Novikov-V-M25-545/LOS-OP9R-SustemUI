package com.android.systemui.statusbar.notification.row.icon;

import android.R;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import com.android.launcher3.icons.BaseIconFactory;
import com.android.launcher3.icons.BitmapInfo;
import com.android.launcher3.icons.FastBitmapDrawable;
import com.android.launcher3.util.UserIconInfo;
import com.android.settingslib.Utils;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.time.SystemClock;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import lineageos.hardware.LineageHardwareManager;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppIconProviderImpl implements AppIconProvider, Dumpable {
    public final AppIconCache skeletonCache;
    public final AppIconCache standardCache;
    public final Context sysuiContext;

    public AppIconProviderImpl(Context context, DumpManager dumpManager, SystemClock systemClock) {
        this.sysuiContext = context;
        dumpManager.registerNormalDumpable("AppIconProviderImpl", this);
        this.standardCache = new AppIconCache(systemClock);
        this.skeletonCache = new AppIconCache(systemClock);
    }

    public final Drawable createAppIconForTest(String str, int i) throws Exception {
        PackageManager packageManager = this.sysuiContext.getPackageManager();
        UserHandle userHandleOf = UserHandle.of(packageManager.getUserId());
        Drawable drawableLoadUnbadgedIcon = packageManager.getApplicationInfo(str, 0).loadUnbadgedIcon(packageManager);
        userHandleOf.getClass();
        UserIconInfo userIconInfo = new UserIconInfo(userHandleOf, i);
        BaseIconFactory.IconOptions iconOptions = new BaseIconFactory.IconOptions();
        iconOptions.userIconInfo = userIconInfo;
        iconOptions.setBitmapGenerationMode(2);
        iconOptions.extractedColor = -16776961;
        FastBitmapDrawable fastBitmapDrawableNewIcon$default = BitmapInfo.newIcon$default(getStandardIconFactory().createBadgedIconBitmap(drawableLoadUnbadgedIcon, iconOptions), this.sysuiContext, 0, 4);
        fastBitmapDrawableNewIcon$default.isAnimationEnabled = false;
        return fastBitmapDrawableNewIcon$default;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        printWriterAsIndenting.append("standard cache").println(":");
        printWriterAsIndenting.increaseIndent();
        try {
            this.standardCache.dump(printWriterAsIndenting, strArr);
            printWriterAsIndenting.decreaseIndent();
            printWriterAsIndenting.append("skeleton cache").println(":");
            printWriterAsIndenting.increaseIndent();
            try {
                this.skeletonCache.dump(printWriterAsIndenting, strArr);
                printWriterAsIndenting.decreaseIndent();
                printWriterAsIndenting.append("icon factory info").println(":");
                printWriterAsIndenting.increaseIndent();
                try {
                    BaseIconFactory standardIconFactory = getStandardIconFactory();
                    printWriterAsIndenting.println("fullResIconDpi = " + standardIconFactory.fullResIconDpi);
                    printWriterAsIndenting.println("iconSize = " + standardIconFactory.iconBitmapSize);
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public final BitmapInfo fetchAppIconBitmapInfo(BaseIconFactory baseIconFactory, String str, UserHandle userHandle, boolean z) {
        PackageManager packageManager = this.sysuiContext.getPackageManager();
        Drawable drawableLoadUnbadgedIcon = packageManager.getApplicationInfoAsUser(str, LineageHardwareManager.FEATURE_DISPLAY_MODES, userHandle.getIdentifier()).loadUnbadgedIcon(packageManager);
        UserIconInfo userIconInfoFetchUserIconInfo = z ? Utils.fetchUserIconInfo(this.sysuiContext, userHandle) : new UserIconInfo(userHandle, 0);
        BaseIconFactory.IconOptions iconOptions = new BaseIconFactory.IconOptions();
        iconOptions.userIconInfo = userIconInfoFetchUserIconInfo;
        iconOptions.setBitmapGenerationMode(2);
        iconOptions.extractedColor = -16776961;
        return baseIconFactory.createBadgedIconBitmap(drawableLoadUnbadgedIcon, iconOptions);
    }

    @Override // com.android.systemui.statusbar.notification.row.icon.AppIconProvider
    public final Drawable getOrFetchAppIcon(UserHandle userHandle, String str, String str2) {
        int i = 1;
        AppIconProviderImpl$$ExternalSyntheticLambda0 appIconProviderImpl$$ExternalSyntheticLambda0 = new AppIconProviderImpl$$ExternalSyntheticLambda0(i);
        appIconProviderImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AppIconProviderImpl$$ExternalSyntheticLambda1 appIconProviderImpl$$ExternalSyntheticLambda1 = new AppIconProviderImpl$$ExternalSyntheticLambda1(i);
        appIconProviderImpl$$ExternalSyntheticLambda1.f$0 = this;
        appIconProviderImpl$$ExternalSyntheticLambda1.f$1 = str;
        appIconProviderImpl$$ExternalSyntheticLambda1.f$2 = userHandle;
        VarHandle.storeStoreFence();
        return this.standardCache.getOrFetchAppIcon(str, userHandle, str2, appIconProviderImpl$$ExternalSyntheticLambda0, appIconProviderImpl$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.statusbar.notification.row.icon.AppIconProvider
    public final Drawable getOrFetchSkeletonAppIcon(String str, UserHandle userHandle) {
        int i = 0;
        AppIconProviderImpl$$ExternalSyntheticLambda0 appIconProviderImpl$$ExternalSyntheticLambda0 = new AppIconProviderImpl$$ExternalSyntheticLambda0(i);
        appIconProviderImpl$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        AppIconProviderImpl$$ExternalSyntheticLambda1 appIconProviderImpl$$ExternalSyntheticLambda1 = new AppIconProviderImpl$$ExternalSyntheticLambda1(i);
        appIconProviderImpl$$ExternalSyntheticLambda1.f$0 = this;
        appIconProviderImpl$$ExternalSyntheticLambda1.f$1 = str;
        appIconProviderImpl$$ExternalSyntheticLambda1.f$2 = userHandle;
        VarHandle.storeStoreFence();
        return this.skeletonCache.getOrFetchAppIcon(str, null, "SKELETON", appIconProviderImpl$$ExternalSyntheticLambda0, appIconProviderImpl$$ExternalSyntheticLambda1);
    }

    public final BaseIconFactory getStandardIconFactory() {
        Context context = this.sysuiContext;
        return new BaseIconFactory(context, context.getResources().getConfiguration().densityDpi, this.sysuiContext.getResources().getDimensionPixelSize(ActivityManager.isLowRamDeviceStatic() ? R.dimen.preference_child_padding_side : R.dimen.preference_breadcrumbs_padding_start_material), null, 8);
    }

    @Override // com.android.systemui.statusbar.notification.row.icon.AppIconProvider
    public final void purgeCache(Collection collection) {
        this.standardCache.purgeCache(collection);
        this.skeletonCache.purgeCache(collection);
    }
}
