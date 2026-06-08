package androidx.room;

import androidx.room.AmbiguousColumnResolver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class AmbiguousColumnResolver$$ExternalSyntheticLambda0 implements Function3 {
    public /* synthetic */ String[] f$0;
    public /* synthetic */ List f$1;
    public /* synthetic */ int f$2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Object next;
        String[] strArr = this.f$0;
        List list = this.f$1;
        int i = this.f$2;
        int iIntValue = ((Integer) obj).intValue();
        int iIntValue2 = ((Integer) obj2).intValue();
        List list2 = (List) obj3;
        ArrayList arrayList = new ArrayList(strArr.length);
        int length = strArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                ((List) list.get(i)).add(new AmbiguousColumnResolver.Match(new IntRange(iIntValue, iIntValue2 - 1, 1), arrayList));
                break;
            }
            String str = strArr[i2];
            Iterator it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(str, ((AmbiguousColumnResolver.ResultColumn) next).name)) {
                    break;
                }
            }
            AmbiguousColumnResolver.ResultColumn resultColumn = (AmbiguousColumnResolver.ResultColumn) next;
            if (resultColumn == null) {
                break;
            }
            arrayList.add(Integer.valueOf(resultColumn.index));
            i2++;
        }
        return Unit.INSTANCE;
    }
}
