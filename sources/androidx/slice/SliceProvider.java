package androidx.slice;

import android.app.slice.SliceManager;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Process;
import androidx.collection.ArraySet;
import androidx.slice.compat.CompatPermissionManager;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SliceProvider extends ContentProvider {
    public static ArraySet sSpecs;
    public String[] mAutoGrantPermissions;
    public Context mContext;
    public List mPinnedSliceUris;
    public Object mPinnedSliceUrisLock;

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        String str;
        super.attachInfo(context, providerInfo);
        if (this.mContext == null) {
            this.mContext = context;
            if (providerInfo == null || (str = providerInfo.authority) == null || str.indexOf(59) == -1) {
                return;
            }
            str.split(";");
        }
    }

    @Override // android.content.ContentProvider
    public final int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Uri canonicalize(Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public final List getPinnedSlices() {
        synchronized (this.mPinnedSliceUrisLock) {
            try {
                if (this.mPinnedSliceUris == null) {
                    this.mPinnedSliceUris = new ArrayList(((SliceManager) getContext().getSystemService(SliceManager.class)).getPinnedSlices());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.mPinnedSliceUris;
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return "vnd.android.slice";
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    public abstract Slice onBindSlice();

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        return onCreateSliceProvider();
    }

    public CompatPermissionManager onCreatePermissionManager(String[] strArr) {
        getContext();
        Process.myUid();
        return new CompatPermissionManager();
    }

    public abstract boolean onCreateSliceProvider();

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, Bundle bundle, CancellationSignal cancellationSignal) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
        return null;
    }
}
