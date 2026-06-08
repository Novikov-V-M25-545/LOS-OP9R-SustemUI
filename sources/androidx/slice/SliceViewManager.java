package androidx.slice;

import android.app.slice.SliceManager;
import android.content.Context;
import android.net.Uri;
import android.util.ArrayMap;
import androidx.collection.ArraySet;
import androidx.collection.IndexBasedArrayIterator;
import androidx.slice.widget.SliceLiveData;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SliceViewManager {

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface SliceCallback {
        void onSliceUpdated(Slice slice);
    }

    public static SliceViewManagerWrapper getInstance(Context context) {
        SliceManager sliceManager = (SliceManager) context.getSystemService(SliceManager.class);
        SliceViewManagerWrapper sliceViewManagerWrapper = new SliceViewManagerWrapper();
        sliceViewManagerWrapper.mListenerLookup = new ArrayMap();
        sliceViewManagerWrapper.mContext = context;
        sliceViewManagerWrapper.mCachedSuspendFlags = new androidx.collection.ArrayMap(null);
        sliceViewManagerWrapper.mCachedAuthorities = new androidx.collection.ArrayMap(null);
        sliceViewManagerWrapper.mManager = sliceManager;
        ArraySet arraySet = SliceLiveData.SUPPORTED_SPECS;
        ArraySet arraySet2 = new ArraySet(0);
        if (arraySet != null) {
            Iterator it = arraySet.iterator();
            while (true) {
                IndexBasedArrayIterator indexBasedArrayIterator = (IndexBasedArrayIterator) it;
                if (!indexBasedArrayIterator.hasNext()) {
                    break;
                }
                SliceSpec sliceSpec = (SliceSpec) indexBasedArrayIterator.next();
                arraySet2.add(sliceSpec == null ? null : new android.app.slice.SliceSpec(sliceSpec.mType, sliceSpec.mRevision));
            }
        }
        sliceViewManagerWrapper.mSpecs = arraySet2;
        VarHandle.storeStoreFence();
        return sliceViewManagerWrapper;
    }

    public abstract Slice bindSlice(Uri uri);

    public abstract void registerSliceCallback(Uri uri, SliceCallback sliceCallback);

    public abstract void unregisterSliceCallback(Uri uri, SliceCallback sliceCallback);
}
