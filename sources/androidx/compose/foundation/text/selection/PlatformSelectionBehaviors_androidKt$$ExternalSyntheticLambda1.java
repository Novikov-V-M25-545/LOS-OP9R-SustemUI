package androidx.compose.foundation.text.selection;

import android.content.Context;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.text.intl.LocaleList;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function4;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PlatformSelectionBehaviors_androidKt$$ExternalSyntheticLambda1 implements Function4 {
    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        PlatformSelectionBehaviorsImpl platformSelectionBehaviorsImpl = new PlatformSelectionBehaviorsImpl();
        platformSelectionBehaviorsImpl.coroutineContext = (CoroutineContext) obj;
        platformSelectionBehaviorsImpl.context = (Context) obj2;
        platformSelectionBehaviorsImpl.selectedTextType = (SelectedTextType) obj3;
        platformSelectionBehaviorsImpl.localeList = (LocaleList) obj4;
        platformSelectionBehaviorsImpl.mutex = MutexKt.Mutex(false);
        platformSelectionBehaviorsImpl.textClassificationResult$delegate = SnapshotStateKt.mutableStateOf$default(null);
        platformSelectionBehaviorsImpl.AssistantItemKey = new Object();
        VarHandle.storeStoreFence();
        return platformSelectionBehaviorsImpl;
    }
}
