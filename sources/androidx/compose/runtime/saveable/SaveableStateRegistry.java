package androidx.compose.runtime.saveable;

import androidx.compose.runtime.saveable.SaveableStateRegistryImpl;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface SaveableStateRegistry {
    boolean canBeSaved(Object obj);

    Object consumeRestored(String str);

    Map performSave();

    SaveableStateRegistryImpl.AnonymousClass3 registerProvider(String str, Function0 function0);
}
