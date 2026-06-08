package androidx.compose.runtime.saveable;

import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class SaverKt {
    public static final AnonymousClass1 AutoSaver = Saver(new SaverKt$$ExternalSyntheticLambda0(), new SaverKt$$ExternalSyntheticLambda1());

    /* JADX INFO: renamed from: androidx.compose.runtime.saveable.SaverKt$Saver$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Saver {
        public /* synthetic */ Function1 $restore;
        public /* synthetic */ Function2 $save;

        @Override // androidx.compose.runtime.saveable.Saver
        public final Object restore(Object obj) {
            return this.$restore.invoke(obj);
        }

        @Override // androidx.compose.runtime.saveable.Saver
        public final Object save(SaveableHolder saveableHolder, Object obj) {
            return this.$save.invoke(saveableHolder, obj);
        }
    }

    public static final AnonymousClass1 Saver(Function2 function2, Function1 function1) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$save = function2;
        anonymousClass1.$restore = function1;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
