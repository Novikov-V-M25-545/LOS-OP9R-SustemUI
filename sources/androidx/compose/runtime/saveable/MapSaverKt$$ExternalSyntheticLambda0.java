package androidx.compose.runtime.saveable;

import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState$Companion$$ExternalSyntheticLambda0;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MapSaverKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ TutorialActionState$Companion$$ExternalSyntheticLambda0 f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((Map) this.f$0.invoke((SaveableHolder) obj, obj2)).entrySet()) {
            arrayList.add(entry.getKey());
            arrayList.add(entry.getValue());
        }
        return arrayList;
    }
}
