package androidx.compose.runtime;

import androidx.collection.MutableScatterMap;
import androidx.compose.runtime.collection.MultiValueMap;
import com.android.systemui.compose.EnableCommand$enableCompositionTracing$1;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class Pending$keyMap$2 implements Function0 {
    public /* synthetic */ Pending this$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Pending pending = this.this$0;
        int size = pending.keyInfos.size();
        EnableCommand$enableCompositionTracing$1 enableCommand$enableCompositionTracing$1 = ComposerKt.compositionTracer;
        MutableScatterMap mutableScatterMap = new MutableScatterMap(size);
        int size2 = pending.keyInfos.size();
        for (int i = 0; i < size2; i++) {
            KeyInfo keyInfo = (KeyInfo) pending.keyInfos.get(i);
            Object obj = keyInfo.objectKey;
            int i2 = keyInfo.key;
            MultiValueMap.m332addimpl(mutableScatterMap, obj != null ? new JoinedKey(Integer.valueOf(i2), keyInfo.objectKey) : Integer.valueOf(i2), keyInfo);
        }
        MultiValueMap multiValueMap = new MultiValueMap();
        multiValueMap.map = mutableScatterMap;
        VarHandle.storeStoreFence();
        return multiValueMap;
    }
}
