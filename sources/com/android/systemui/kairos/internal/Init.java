package com.android.systemui.kairos.internal;

import com.android.systemui.kairos.util.NameData;
import com.android.systemui.kairos.util.TaggingKt;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Init {
    public Function1 block;
    public final CompletableLazy cache;
    public final NameData nameData;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Initialized {
        public Object networkId;
        public Object value;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Initialized)) {
                return false;
            }
            Initialized initialized = (Initialized) obj;
            return Intrinsics.areEqual(this.networkId, initialized.networkId) && Intrinsics.areEqual(this.value, initialized.value);
        }

        public final int hashCode() {
            int iHashCode = this.networkId.hashCode() * 31;
            Object obj = this.value;
            return iHashCode + (obj == null ? 0 : obj.hashCode());
        }

        public final String toString() {
            return "Initialized(networkId=" + this.networkId + ", value=" + this.value + ")";
        }
    }

    public Init(NameData nameData, Function1 function1) {
        this.nameData = nameData;
        TaggingKt.forceInit(nameData);
        this.block = function1;
        this.cache = new CompletableLazy(3);
    }

    public final Object connect(NetworkScope networkScope) {
        Function1 function1 = this.block;
        CompletableLazy completableLazy = this.cache;
        if (function1 == null) {
            Initialized initialized = (Initialized) completableLazy.getValue();
            Object obj = initialized.networkId;
            Object obj2 = initialized.value;
            if (Intrinsics.areEqual(obj, networkScope.getNetworkId())) {
                return obj2;
            }
            throw new IllegalStateException("Network mismatch");
        }
        Object objInvoke = function1.invoke(networkScope);
        Object networkId = networkScope.getNetworkId();
        Initialized initialized2 = new Initialized();
        initialized2.networkId = networkId;
        initialized2.value = objInvoke;
        VarHandle.storeStoreFence();
        completableLazy.setValue(initialized2);
        this.block = null;
        return objInvoke;
    }

    public final String toString() {
        return super.toString() + "[" + this.nameData + "]";
    }
}
