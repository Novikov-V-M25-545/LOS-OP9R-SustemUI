package kotlin.collections;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class AbstractMap$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ AbstractMap f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AbstractMap abstractMap = this.f$0;
        Map.Entry entry = (Map.Entry) obj;
        StringBuilder sb = new StringBuilder();
        Object key = entry.getKey();
        sb.append(key == abstractMap ? "(this Map)" : String.valueOf(key));
        sb.append('=');
        Object value = entry.getValue();
        sb.append(value != abstractMap ? String.valueOf(value) : "(this Map)");
        return sb.toString();
    }
}
