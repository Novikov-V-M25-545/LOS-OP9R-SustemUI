package androidx.lifecycle;

import androidx.arch.core.internal.SafeIterableMap;
import androidx.lifecycle.LiveData;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public class MutableLiveData extends LiveData {
    public MutableLiveData(Object obj) {
        this.mDataLock = new Object();
        this.mObservers = new SafeIterableMap();
        this.mActiveCount = 0;
        this.mPendingData = LiveData.NOT_SET;
        this.mPostValueRunnable = new LiveData.AnonymousClass1();
        this.mData = obj;
        this.mVersion = 0;
    }
}
