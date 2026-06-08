package androidx.slice;

import android.app.slice.SliceManager;
import android.content.ContentProviderClient;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.slice.SliceViewManager;
import androidx.slice.SliceViewManagerBase$SliceListenerImpl;
import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliceViewManagerWrapper extends SliceViewManager {
    public ArrayMap mCachedAuthorities;
    public ArrayMap mCachedSuspendFlags;
    public Context mContext;
    public android.util.ArrayMap mListenerLookup;
    public SliceManager mManager;
    public ArraySet mSpecs;

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004b A[PHI: r1
  0x004b: PHI (r1v3 java.lang.Boolean) = (r1v2 java.lang.Boolean), (r1v5 java.lang.Boolean) binds: [B:9:0x0029, B:16:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.slice.SliceViewManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final androidx.slice.Slice bindSlice(android.net.Uri r6) {
        /*
            r5 = this;
            java.lang.String r0 = r6.getAuthority()
            androidx.collection.ArrayMap r1 = r5.mCachedAuthorities
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L21
            android.content.Context r2 = r5.mContext
            android.content.pm.PackageManager r2 = r2.getPackageManager()
            r3 = 0
            android.content.pm.ProviderInfo r2 = r2.resolveContentProvider(r0, r3)
            if (r2 != 0) goto L1c
            goto L50
        L1c:
            java.lang.String r2 = r2.packageName
            r1.put(r0, r2)
        L21:
            androidx.collection.ArrayMap r0 = r5.mCachedSuspendFlags
            java.lang.Object r1 = r0.get(r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 != 0) goto L4b
            r1 = 0
            android.content.Context r3 = r5.mContext     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L49
            android.content.pm.PackageManager r3 = r3.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L49
            android.content.pm.ApplicationInfo r3 = r3.getApplicationInfo(r2, r1)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L49
            int r3 = r3.flags     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L49
            r4 = 1073741824(0x40000000, float:2.0)
            r3 = r3 & r4
            if (r3 == 0) goto L3f
            r3 = 1
            goto L40
        L3f:
            r3 = r1
        L40:
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L49
            r0.put(r2, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L49
            r1 = r3
            goto L4b
        L49:
            r3 = r1
            goto L50
        L4b:
            boolean r0 = r1.booleanValue()
            r3 = r0
        L50:
            if (r3 == 0) goto L54
            r5 = 0
            return r5
        L54:
            android.app.slice.SliceManager r0 = r5.mManager
            androidx.collection.ArraySet r1 = r5.mSpecs
            android.app.slice.Slice r6 = r0.bindSlice(r6, r1)
            android.content.Context r5 = r5.mContext
            androidx.slice.Slice r5 = androidx.slice.SliceConvert.wrap(r6, r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.slice.SliceViewManagerWrapper.bindSlice(android.net.Uri):androidx.slice.Slice");
    }

    public final void pinSlice(Uri uri) {
        try {
            this.mManager.pinSlice(uri, this.mSpecs);
        } catch (RuntimeException e) {
            ContentProviderClient contentProviderClientAcquireContentProviderClient = this.mContext.getContentResolver().acquireContentProviderClient(uri);
            if (contentProviderClientAcquireContentProviderClient != null) {
                contentProviderClientAcquireContentProviderClient.release();
                throw e;
            }
            throw new IllegalArgumentException("No provider found for " + uri);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.database.ContentObserver, androidx.slice.SliceViewManagerBase$SliceListenerImpl$2] */
    @Override // androidx.slice.SliceViewManager
    public final void registerSliceCallback(Uri uri, SliceViewManager.SliceCallback sliceCallback) {
        Handler handler = new Handler(Looper.getMainLooper());
        SliceViewManagerBase$1 sliceViewManagerBase$1 = new SliceViewManagerBase$1();
        sliceViewManagerBase$1.val$h = handler;
        VarHandle.storeStoreFence();
        final SliceViewManagerBase$SliceListenerImpl sliceViewManagerBase$SliceListenerImpl = new SliceViewManagerBase$SliceListenerImpl();
        sliceViewManagerBase$SliceListenerImpl.this$0 = this;
        SliceViewManagerBase$SliceListenerImpl.AnonymousClass1 anonymousClass1 = new SliceViewManagerBase$SliceListenerImpl.AnonymousClass1();
        anonymousClass1.this$1 = sliceViewManagerBase$SliceListenerImpl;
        VarHandle.storeStoreFence();
        sliceViewManagerBase$SliceListenerImpl.mUpdateSlice = anonymousClass1;
        final Handler handler2 = new Handler(Looper.getMainLooper());
        ?? r2 = new ContentObserver(handler2) { // from class: androidx.slice.SliceViewManagerBase$SliceListenerImpl.2
            public AnonymousClass2(final Handler handler22) {
                super(handler22);
            }

            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                AsyncTask.execute(SliceViewManagerBase$SliceListenerImpl.this.mUpdateSlice);
            }
        };
        sliceViewManagerBase$SliceListenerImpl.mObserver = r2;
        sliceViewManagerBase$SliceListenerImpl.mUri = uri;
        sliceViewManagerBase$SliceListenerImpl.mExecutor = sliceViewManagerBase$1;
        sliceViewManagerBase$SliceListenerImpl.mCallback = sliceCallback;
        VarHandle.storeStoreFence();
        Pair pair = new Pair(uri, sliceCallback);
        synchronized (this.mListenerLookup) {
            try {
                SliceViewManagerBase$SliceListenerImpl sliceViewManagerBase$SliceListenerImpl2 = (SliceViewManagerBase$SliceListenerImpl) this.mListenerLookup.put(pair, sliceViewManagerBase$SliceListenerImpl);
                if (sliceViewManagerBase$SliceListenerImpl2 != null) {
                    sliceViewManagerBase$SliceListenerImpl2.stopListening();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ContentProviderClient contentProviderClientAcquireContentProviderClient = this.mContext.getContentResolver().acquireContentProviderClient(uri);
        if (contentProviderClientAcquireContentProviderClient != null) {
            contentProviderClientAcquireContentProviderClient.release();
            this.mContext.getContentResolver().registerContentObserver(uri, true, r2);
            if (sliceViewManagerBase$SliceListenerImpl.mPinned) {
                return;
            }
            try {
                pinSlice(uri);
                sliceViewManagerBase$SliceListenerImpl.mPinned = true;
            } catch (SecurityException unused) {
            }
        }
    }

    @Override // androidx.slice.SliceViewManager
    public final void unregisterSliceCallback(Uri uri, SliceViewManager.SliceCallback sliceCallback) {
        synchronized (this.mListenerLookup) {
            try {
                SliceViewManagerBase$SliceListenerImpl sliceViewManagerBase$SliceListenerImpl = (SliceViewManagerBase$SliceListenerImpl) this.mListenerLookup.remove(new Pair(uri, sliceCallback));
                if (sliceViewManagerBase$SliceListenerImpl != null) {
                    sliceViewManagerBase$SliceListenerImpl.stopListening();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
