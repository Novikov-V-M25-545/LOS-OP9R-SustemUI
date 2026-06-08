package com.android.systemui.statusbar.notification.row.icon;

import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import com.android.systemui.Dumpable;
import com.android.systemui.statusbar.notification.collection.NotifCollectionCache;
import com.android.systemui.util.DumpUtilsKt;
import com.android.systemui.util.time.SystemClock;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class AppIconCache implements Dumpable {
    public final NotifCollectionCache bitmapInfoCache;
    public final NotifCollectionCache drawableCache;

    public AppIconCache(SystemClock systemClock) {
        this.bitmapInfoCache = new NotifCollectionCache(systemClock);
        this.drawableCache = new NotifCollectionCache(systemClock);
    }

    public static String createKey(UserHandle userHandle, String str, String str2) {
        return str + "|" + (userHandle != null ? Integer.valueOf(userHandle.getIdentifier()) : null) + "|" + str2;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        PrintWriter printWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        printWriterAsIndenting.append("BitmapInfo cache information").println(":");
        printWriterAsIndenting.increaseIndent();
        try {
            this.bitmapInfoCache.dump(printWriterAsIndenting, strArr);
            printWriterAsIndenting.decreaseIndent();
            printWriterAsIndenting.append("Drawable cache information").println(":");
            printWriterAsIndenting.increaseIndent();
            try {
                this.drawableCache.dump(printWriterAsIndenting, strArr);
            } finally {
            }
        } finally {
        }
    }

    public final Drawable getOrFetchAppIcon(String str, UserHandle userHandle, String str2, Function1 function1, Function0 function0) {
        String strCreateKey = createKey(userHandle, str, str2);
        AppIconCache$$ExternalSyntheticLambda0 appIconCache$$ExternalSyntheticLambda0 = new AppIconCache$$ExternalSyntheticLambda0();
        appIconCache$$ExternalSyntheticLambda0.f$0 = this;
        appIconCache$$ExternalSyntheticLambda0.f$1 = str;
        appIconCache$$ExternalSyntheticLambda0.f$2 = userHandle;
        appIconCache$$ExternalSyntheticLambda0.f$3 = function1;
        appIconCache$$ExternalSyntheticLambda0.f$4 = function0;
        VarHandle.storeStoreFence();
        return (Drawable) this.drawableCache.getOrFetch(strCreateKey, appIconCache$$ExternalSyntheticLambda0);
    }

    public final void purgeCache(Collection collection) {
        AppIconCache$$ExternalSyntheticLambda1 appIconCache$$ExternalSyntheticLambda1 = new AppIconCache$$ExternalSyntheticLambda1(0);
        appIconCache$$ExternalSyntheticLambda1.f$0 = collection;
        appIconCache$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        this.bitmapInfoCache.purgeUnless(appIconCache$$ExternalSyntheticLambda1);
        AppIconCache$$ExternalSyntheticLambda1 appIconCache$$ExternalSyntheticLambda12 = new AppIconCache$$ExternalSyntheticLambda1(1);
        appIconCache$$ExternalSyntheticLambda12.f$0 = collection;
        appIconCache$$ExternalSyntheticLambda12.f$1 = this;
        VarHandle.storeStoreFence();
        this.drawableCache.purgeUnless(appIconCache$$ExternalSyntheticLambda12);
    }
}
