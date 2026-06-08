package kotlin.collections;

import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class MapsKt__MapWithDefaultKt {
    public static Map withDefault(Map map, Function1 function1) {
        if (map instanceof MapWithDefaultImpl) {
            return withDefault(((MapWithDefaultImpl) map).map, function1);
        }
        MapWithDefaultImpl mapWithDefaultImpl = new MapWithDefaultImpl();
        mapWithDefaultImpl.map = map;
        mapWithDefaultImpl.f66default = function1;
        VarHandle.storeStoreFence();
        return mapWithDefaultImpl;
    }
}
