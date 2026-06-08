package androidx.compose.runtime.saveable;

import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState$Companion$$ExternalSyntheticLambda1;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class MapSaverKt$$ExternalSyntheticLambda1 implements Function1 {
    public /* synthetic */ TutorialActionState$Companion$$ExternalSyntheticLambda1 f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TutorialActionState$Companion$$ExternalSyntheticLambda1 tutorialActionState$Companion$$ExternalSyntheticLambda1 = this.f$0;
        List list = (List) obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (list.size() % 2 != 0) {
            throw new IllegalStateException("non-zero remainder");
        }
        for (int i = 0; i < list.size(); i += 2) {
            linkedHashMap.put((String) list.get(i), list.get(i + 1));
        }
        return tutorialActionState$Companion$$ExternalSyntheticLambda1.invoke(linkedHashMap);
    }
}
