package androidx.slice;

import android.app.slice.SliceManager;
import android.content.Context;
import android.net.Uri;
import androidx.collection.ArraySet;
import androidx.collection.IndexBasedArrayIterator;
import androidx.slice.Slice;
import androidx.slice.SliceViewManager;
import androidx.slice.widget.SliceLiveData;
import java.lang.invoke.VarHandle;
import java.util.Iterator;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SliceViewManagerBase$SliceListenerImpl {
    public SliceViewManager.SliceCallback mCallback;
    public SliceViewManagerBase$1 mExecutor;
    public AnonymousClass2 mObserver;
    public boolean mPinned;
    public AnonymousClass1 mUpdateSlice;
    public Uri mUri;
    public /* synthetic */ SliceViewManagerWrapper this$0;

    /* JADX INFO: renamed from: androidx.slice.SliceViewManagerBase$SliceListenerImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ SliceViewManagerBase$SliceListenerImpl this$1;

        /* JADX INFO: renamed from: androidx.slice.SliceViewManagerBase$SliceListenerImpl$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class RunnableC00311 implements Runnable {
            public /* synthetic */ AnonymousClass1 this$2;
            public /* synthetic */ Slice val$s;

            @Override // java.lang.Runnable
            public final void run() {
                this.this$2.this$1.mCallback.onSliceUpdated(this.val$s);
            }
        }

        @Override // java.lang.Runnable
        public final void run() {
            SliceViewManagerBase$SliceListenerImpl sliceViewManagerBase$SliceListenerImpl = this.this$1;
            if (!sliceViewManagerBase$SliceListenerImpl.mPinned) {
                try {
                    sliceViewManagerBase$SliceListenerImpl.this$0.pinSlice(sliceViewManagerBase$SliceListenerImpl.mUri);
                    sliceViewManagerBase$SliceListenerImpl.mPinned = true;
                } catch (SecurityException unused) {
                }
            }
            SliceViewManagerBase$SliceListenerImpl sliceViewManagerBase$SliceListenerImpl2 = this.this$1;
            Context context = sliceViewManagerBase$SliceListenerImpl2.this$0.mContext;
            Uri uri = sliceViewManagerBase$SliceListenerImpl2.mUri;
            ArraySet arraySet = SliceLiveData.SUPPORTED_SPECS;
            SliceManager sliceManager = (SliceManager) Slice.Api23Impl.getSystemService(context, SliceManager.class);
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
            Slice sliceWrap = SliceConvert.wrap(Slice.Api28Impl.bindSlice(sliceManager, uri, arraySet2), context);
            SliceViewManagerBase$1 sliceViewManagerBase$1 = this.this$1.mExecutor;
            RunnableC00311 runnableC00311 = new RunnableC00311();
            runnableC00311.this$2 = this;
            runnableC00311.val$s = sliceWrap;
            VarHandle.storeStoreFence();
            sliceViewManagerBase$1.execute(runnableC00311);
        }
    }

    public final void stopListening() {
        SliceViewManagerWrapper sliceViewManagerWrapper = this.this$0;
        sliceViewManagerWrapper.mContext.getContentResolver().unregisterContentObserver(this.mObserver);
        if (this.mPinned) {
            try {
                sliceViewManagerWrapper.mManager.unpinSlice(this.mUri);
            } catch (IllegalStateException unused) {
            }
            this.mPinned = false;
        }
    }
}
