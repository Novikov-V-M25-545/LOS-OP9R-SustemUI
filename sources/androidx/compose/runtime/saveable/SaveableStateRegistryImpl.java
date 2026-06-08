package androidx.compose.runtime.saveable;

import androidx.collection.MutableScatterMap;
import androidx.collection.ScatterMapKt;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.CharsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SaveableStateRegistryImpl implements SaveableStateRegistry {
    public Function1 canBeSaved;
    public MutableScatterMap restored;
    public MutableScatterMap valueProviders;

    /* JADX INFO: renamed from: androidx.compose.runtime.saveable.SaveableStateRegistryImpl$registerProvider$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 {
        public /* synthetic */ String $key;
        public /* synthetic */ Function0 $valueProvider;
        public /* synthetic */ MutableScatterMap $valueProviders;

        public final void unregister() {
            MutableScatterMap mutableScatterMap = this.$valueProviders;
            String str = this.$key;
            List list = (List) mutableScatterMap.remove(str);
            if (list != null) {
                list.remove(this.$valueProvider);
            }
            if (list == null || list.isEmpty()) {
                return;
            }
            mutableScatterMap.set(str, list);
        }
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final boolean canBeSaved(Object obj) {
        return ((Boolean) this.canBeSaved.invoke(obj)).booleanValue();
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final Object consumeRestored(String str) {
        MutableScatterMap mutableScatterMap = this.restored;
        List list = mutableScatterMap != null ? (List) mutableScatterMap.remove(str) : null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (list.size() > 1 && mutableScatterMap != null) {
            List listSubList = list.subList(1, list.size());
            int iFindInsertIndex = mutableScatterMap.findInsertIndex(str);
            if (iFindInsertIndex < 0) {
                iFindInsertIndex = ~iFindInsertIndex;
            }
            Object[] objArr = mutableScatterMap.values;
            Object obj = objArr[iFindInsertIndex];
            mutableScatterMap.keys[iFindInsertIndex] = str;
            objArr[iFindInsertIndex] = listSubList;
        }
        return list.get(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map performSave() {
        /*
            Method dump skipped, instruction units count: 357
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.saveable.SaveableStateRegistryImpl.performSave():java.util.Map");
    }

    @Override // androidx.compose.runtime.saveable.SaveableStateRegistry
    public final AnonymousClass3 registerProvider(String str, Function0 function0) {
        int length = str.length();
        for (int i = 0; i < length; i++) {
            if (!CharsKt.isWhitespace(str.charAt(i))) {
                MutableScatterMap mutableScatterMap = this.valueProviders;
                if (mutableScatterMap == null) {
                    long[] jArr = ScatterMapKt.EmptyGroup;
                    mutableScatterMap = new MutableScatterMap();
                    this.valueProviders = mutableScatterMap;
                }
                Object arrayList = mutableScatterMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    mutableScatterMap.set(str, arrayList);
                }
                ((List) arrayList).add(function0);
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.$valueProviders = mutableScatterMap;
                anonymousClass3.$key = str;
                anonymousClass3.$valueProvider = function0;
                VarHandle.storeStoreFence();
                return anonymousClass3;
            }
        }
        throw new IllegalArgumentException("Registered key is empty or blank");
    }
}
