package com.android.systemui.statusbar.notification.collection.notifcollection;

import android.os.Handler;
import android.util.ArrayMap;
import android.util.Log;
import com.android.systemui.Dumpable;
import com.android.systemui.statusbar.notification.collection.NotifCollection$$ExternalSyntheticLambda12;
import com.android.systemui.statusbar.notification.collection.NotificationEntry;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SelfTrackingLifetimeExtender implements NotifLifetimeExtender, Dumpable {
    public final boolean debug;
    public NotifCollection$$ExternalSyntheticLambda12 mCallback;
    public boolean mEnding;
    public final ArrayMap mEntriesExtended = new ArrayMap();
    public final Handler mainHandler;
    public final String name;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.notifcollection.SelfTrackingLifetimeExtender$endLifetimeExtensionAfterDelay$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ String $key;
        public /* synthetic */ SelfTrackingLifetimeExtender this$0;

        @Override // java.lang.Runnable
        public final void run() {
            SelfTrackingLifetimeExtender selfTrackingLifetimeExtender = this.this$0;
            String str = this.$key;
            if (selfTrackingLifetimeExtender.debug) {
                Log.d("RemoteInputCoordinator", selfTrackingLifetimeExtender.name + ".endLifetimeExtension(key=" + str + ") isExtending=" + selfTrackingLifetimeExtender.mEntriesExtended.containsKey(str));
            }
            selfTrackingLifetimeExtender.warnIfEnding();
            selfTrackingLifetimeExtender.mEnding = true;
            NotificationEntry notificationEntry = (NotificationEntry) selfTrackingLifetimeExtender.mEntriesExtended.remove(str);
            if (notificationEntry != null) {
                NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12 = selfTrackingLifetimeExtender.mCallback;
                if (notifCollection$$ExternalSyntheticLambda12 == null) {
                    notifCollection$$ExternalSyntheticLambda12 = null;
                }
                notifCollection$$ExternalSyntheticLambda12.onEndLifetimeExtension(selfTrackingLifetimeExtender, notificationEntry);
            }
            selfTrackingLifetimeExtender.mEnding = false;
        }
    }

    public SelfTrackingLifetimeExtender(Handler handler, String str, boolean z) {
        this.name = str;
        this.debug = z;
        this.mainHandler = handler;
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final void cancelLifetimeExtension$1(NotificationEntry notificationEntry) {
        if (this.debug) {
            String str = notificationEntry.key;
            Log.d("RemoteInputCoordinator", this.name + ".cancelLifetimeExtension(key=" + str + ") isExtending=" + this.mEntriesExtended.containsKey(str));
        }
        warnIfEnding();
        this.mEntriesExtended.remove(notificationEntry.key);
        onCanceledLifetimeExtension(notificationEntry);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        throw r1;
     */
    @Override // com.android.systemui.Dumpable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void dump(java.io.PrintWriter r2, java.lang.String[] r3) {
        /*
            r1 = this;
            android.util.IndentingPrintWriter r2 = com.android.systemui.util.DumpUtilsKt.asIndenting(r2)
            java.lang.String r3 = "LifetimeExtender"
            java.lang.String r0 = r1.name
            com.android.systemui.util.DumpUtilsKt.println(r2, r3, r0)
            r2.increaseIndent()
            java.lang.String r3 = "mEntriesExtended"
            android.util.ArrayMap r1 = r1.mEntriesExtended     // Catch: java.lang.Throwable -> L49
            java.util.Set r1 = r1.keySet()     // Catch: java.lang.Throwable -> L49
            java.util.Collection r1 = (java.util.Collection) r1     // Catch: java.lang.Throwable -> L49
            java.io.PrintWriter r3 = r2.append(r3)     // Catch: java.lang.Throwable -> L49
            java.lang.String r0 = ": "
            java.io.PrintWriter r3 = r3.append(r0)     // Catch: java.lang.Throwable -> L49
            int r0 = r1.size()     // Catch: java.lang.Throwable -> L49
            r3.println(r0)     // Catch: java.lang.Throwable -> L49
            r2.increaseIndent()     // Catch: java.lang.Throwable -> L49
            java.lang.Iterable r1 = (java.lang.Iterable) r1     // Catch: java.lang.Throwable -> L40
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L40
        L32:
            boolean r3 = r1.hasNext()     // Catch: java.lang.Throwable -> L40
            if (r3 == 0) goto L42
            java.lang.Object r3 = r1.next()     // Catch: java.lang.Throwable -> L40
            r2.println(r3)     // Catch: java.lang.Throwable -> L40
            goto L32
        L40:
            r1 = move-exception
            goto L4b
        L42:
            r2.decreaseIndent()     // Catch: java.lang.Throwable -> L49
            r2.decreaseIndent()
            return
        L49:
            r1 = move-exception
            goto L4f
        L4b:
            r2.decreaseIndent()     // Catch: java.lang.Throwable -> L49
            throw r1     // Catch: java.lang.Throwable -> L49
        L4f:
            r2.decreaseIndent()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.collection.notifcollection.SelfTrackingLifetimeExtender.dump(java.io.PrintWriter, java.lang.String[]):void");
    }

    public final void endLifetimeExtensionAfterDelay(String str, long j) {
        if (this.debug) {
            Log.d("RemoteInputCoordinator", this.name + ".endLifetimeExtensionAfterDelay(key=" + str + ", delayMillis=" + j + ") isExtending=" + this.mEntriesExtended.containsKey(str));
        }
        if (this.mEntriesExtended.containsKey(str)) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            anonymousClass1.$key = str;
            VarHandle.storeStoreFence();
            this.mainHandler.postDelayed(anonymousClass1, j);
        }
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final String getName() {
        return this.name;
    }

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final boolean maybeExtendLifetime(NotificationEntry notificationEntry, int i) {
        boolean zQueryShouldExtendLifetime = queryShouldExtendLifetime(notificationEntry);
        if (this.debug) {
            String str = notificationEntry.key;
            Log.d("RemoteInputCoordinator", this.name + ".shouldExtendLifetime(key=" + str + ", reason=" + i + ") isExtending=" + this.mEntriesExtended.containsKey(str) + " shouldExtend=" + zQueryShouldExtendLifetime);
        }
        warnIfEnding();
        if (zQueryShouldExtendLifetime && this.mEntriesExtended.put(notificationEntry.key, notificationEntry) == null) {
            onStartedLifetimeExtension(notificationEntry);
        }
        return zQueryShouldExtendLifetime;
    }

    public abstract boolean queryShouldExtendLifetime(NotificationEntry notificationEntry);

    @Override // com.android.systemui.statusbar.notification.collection.notifcollection.NotifLifetimeExtender
    public final void setCallback(NotifCollection$$ExternalSyntheticLambda12 notifCollection$$ExternalSyntheticLambda12) {
        this.mCallback = notifCollection$$ExternalSyntheticLambda12;
    }

    public final void warnIfEnding() {
        if (this.debug && this.mEnding) {
            Log.w("RemoteInputCoordinator", "reentrant code while ending a lifetime extension");
        }
    }

    public void onCanceledLifetimeExtension(NotificationEntry notificationEntry) {
    }

    public void onStartedLifetimeExtension(NotificationEntry notificationEntry) {
    }
}
