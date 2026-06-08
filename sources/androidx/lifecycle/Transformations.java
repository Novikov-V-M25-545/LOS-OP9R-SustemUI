package androidx.lifecycle;

import androidx.arch.core.internal.SafeIterableMap;
import androidx.lifecycle.MediatorLiveData;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class Transformations {
    public static final MediatorLiveData map(LiveData liveData, Function1 function1) {
        MediatorLiveData mediatorLiveData;
        Object obj;
        if (liveData.mData != LiveData.NOT_SET) {
            mediatorLiveData = new MediatorLiveData(function1.invoke(liveData.getValue()));
            mediatorLiveData.mSources = new SafeIterableMap();
        } else {
            mediatorLiveData = new MediatorLiveData();
            mediatorLiveData.mSources = new SafeIterableMap();
        }
        Transformations$$ExternalSyntheticLambda0 transformations$$ExternalSyntheticLambda0 = new Transformations$$ExternalSyntheticLambda0();
        transformations$$ExternalSyntheticLambda0.f$0 = mediatorLiveData;
        transformations$$ExternalSyntheticLambda0.f$1 = function1;
        VarHandle.storeStoreFence();
        Transformations$sam$androidx_lifecycle_Observer$0 transformations$sam$androidx_lifecycle_Observer$0 = new Transformations$sam$androidx_lifecycle_Observer$0();
        transformations$sam$androidx_lifecycle_Observer$0.function = transformations$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        MediatorLiveData.Source source = new MediatorLiveData.Source();
        source.mVersion = -1;
        source.mLiveData = liveData;
        source.mObserver = transformations$sam$androidx_lifecycle_Observer$0;
        VarHandle.storeStoreFence();
        SafeIterableMap safeIterableMap = mediatorLiveData.mSources;
        SafeIterableMap.Entry entry = safeIterableMap.get(liveData);
        if (entry != null) {
            obj = entry.mValue;
        } else {
            safeIterableMap.put(liveData, source);
            obj = null;
        }
        MediatorLiveData.Source source2 = (MediatorLiveData.Source) obj;
        if (source2 != null && source2.mObserver != transformations$sam$androidx_lifecycle_Observer$0) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (source2 == null && mediatorLiveData.mActiveCount > 0) {
            liveData.observeForever(source);
        }
        return mediatorLiveData;
    }
}
