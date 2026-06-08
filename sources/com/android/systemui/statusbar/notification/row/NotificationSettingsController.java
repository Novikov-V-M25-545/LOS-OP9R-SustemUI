package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Trace;
import com.android.systemui.Dumpable;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.util.settings.SecureSettings;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class NotificationSettingsController implements Dumpable {
    public Handler mBackgroundHandler;
    public AnonymousClass1 mContentObserver;
    public UserTracker.Callback mCurrentUserTrackerCallback;
    public HashMap mListeners;
    public Handler mMainHandler;
    public SecureSettings mSecureSettings;
    public UserTracker mUserTracker;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.NotificationSettingsController$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements UserTracker.Callback {
        public /* synthetic */ NotificationSettingsController this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            Trace.traceBegin(4096L, "NotificationSettingsController.UserTracker.Callback.onUserChanged");
            synchronized (this.this$0.mListeners) {
                try {
                    if (this.this$0.mListeners.size() > 0) {
                        NotificationSettingsController notificationSettingsController = this.this$0;
                        notificationSettingsController.mSecureSettings.unregisterContentObserverSync(notificationSettingsController.mContentObserver);
                        for (Uri uri : this.this$0.mListeners.keySet()) {
                            NotificationSettingsController notificationSettingsController2 = this.this$0;
                            notificationSettingsController2.mSecureSettings.registerContentObserverForUserSync(uri, false, (ContentObserver) notificationSettingsController2.mContentObserver, i);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            Trace.traceEnd(4096L);
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Listener {
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        Trace.traceBegin(4096L, "NotificationSettingsController.dump");
        synchronized (this.mListeners) {
            try {
                printWriter.println("Settings Uri Listener List:");
                for (Uri uri : this.mListeners.keySet()) {
                    printWriter.println("   Uri=" + uri);
                    ArrayList arrayList = (ArrayList) this.mListeners.get(uri);
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        printWriter.println("      Listener=" + ((Listener) obj).getClass().getName());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Trace.traceEnd(4096L);
    }
}
