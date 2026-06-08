package androidx.slice.widget;

import android.content.Context;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import androidx.collection.ArraySet;
import androidx.lifecycle.LiveData;
import androidx.slice.Slice;
import androidx.slice.SliceSpec;
import androidx.slice.SliceSpecs;
import androidx.slice.SliceViewManager;
import androidx.slice.SliceViewManagerWrapper;
import com.android.systemui.volume.VolumePanelDialog$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SliceLiveData {
    public static final ArraySet SUPPORTED_SPECS;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class SliceLiveDataImpl extends LiveData {
        public final VolumePanelDialog$$ExternalSyntheticLambda0 mListener;
        public final SliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0 mSliceCallback;
        public final SliceViewManagerWrapper mSliceViewManager;
        public final AnonymousClass1 mUpdateSlice;
        public Uri mUri;

        /* JADX INFO: renamed from: androidx.slice.widget.SliceLiveData$SliceLiveDataImpl$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements Runnable {
            public /* synthetic */ SliceLiveDataImpl this$0;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    SliceLiveDataImpl sliceLiveDataImpl = this.this$0;
                    SliceViewManagerWrapper sliceViewManagerWrapper = sliceLiveDataImpl.mSliceViewManager;
                    Uri uri = sliceLiveDataImpl.mUri;
                    if (uri == null) {
                        sliceViewManagerWrapper.getClass();
                        throw null;
                    }
                    Slice sliceBindSlice = sliceViewManagerWrapper.bindSlice(uri);
                    SliceLiveDataImpl sliceLiveDataImpl2 = this.this$0;
                    if (sliceLiveDataImpl2.mUri == null && sliceBindSlice != null) {
                        sliceLiveDataImpl2.mUri = Uri.parse(sliceBindSlice.mUri);
                        SliceLiveDataImpl sliceLiveDataImpl3 = this.this$0;
                        sliceLiveDataImpl3.mSliceViewManager.registerSliceCallback(sliceLiveDataImpl3.mUri, sliceLiveDataImpl3.mSliceCallback);
                    }
                    this.this$0.postValue(sliceBindSlice);
                } catch (IllegalArgumentException e) {
                    VolumePanelDialog$$ExternalSyntheticLambda0 volumePanelDialog$$ExternalSyntheticLambda0 = this.this$0.mListener;
                    Log.e("SliceLiveData", "Error binding slice", e);
                    this.this$0.postValue(null);
                } catch (Exception e2) {
                    VolumePanelDialog$$ExternalSyntheticLambda0 volumePanelDialog$$ExternalSyntheticLambda02 = this.this$0.mListener;
                    Log.e("SliceLiveData", "Error binding slice", e2);
                    this.this$0.postValue(null);
                }
            }
        }

        public SliceLiveDataImpl(Context context, Uri uri, VolumePanelDialog$$ExternalSyntheticLambda0 volumePanelDialog$$ExternalSyntheticLambda0) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            this.mUpdateSlice = anonymousClass1;
            SliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0 sliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0 = new SliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0();
            sliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            this.mSliceCallback = sliceLiveData$SliceLiveDataImpl$$ExternalSyntheticLambda0;
            this.mSliceViewManager = SliceViewManager.getInstance(context);
            this.mUri = uri;
            this.mListener = volumePanelDialog$$ExternalSyntheticLambda0;
        }

        @Override // androidx.lifecycle.LiveData
        public final void onActive() {
            AsyncTask.execute(this.mUpdateSlice);
            Uri uri = this.mUri;
            if (uri != null) {
                this.mSliceViewManager.registerSliceCallback(uri, this.mSliceCallback);
            }
        }

        @Override // androidx.lifecycle.LiveData
        public final void onInactive() {
            Uri uri = this.mUri;
            if (uri != null) {
                this.mSliceViewManager.unregisterSliceCallback(uri, this.mSliceCallback);
            }
        }
    }

    static {
        SliceSpec sliceSpec = new SliceSpec("androidx.app.slice.BASIC", 1);
        SliceSpec sliceSpec2 = new SliceSpec("androidx.app.slice.LIST", 1);
        List listAsList = Arrays.asList(SliceSpecs.BASIC, SliceSpecs.LIST, SliceSpecs.LIST_V2, sliceSpec, sliceSpec2);
        ArraySet arraySet = new ArraySet(0);
        if (listAsList != null) {
            arraySet.addAll(listAsList);
        }
        SUPPORTED_SPECS = arraySet;
    }
}
