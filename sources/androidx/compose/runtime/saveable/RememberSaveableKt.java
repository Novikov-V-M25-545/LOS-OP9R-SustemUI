package androidx.compose.runtime.saveable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.saveable.SaverKt;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class RememberSaveableKt {
    public static final String generateCannotBeSavedErrorMessage(Object obj) {
        return obj + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable().";
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object rememberSaveable(java.lang.Object[] r6, androidx.compose.runtime.saveable.Saver r7, java.lang.String r8, kotlin.jvm.functions.Function0 r9, androidx.compose.runtime.Composer r10, int r11, int r12) {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable(java.lang.Object[], androidx.compose.runtime.saveable.Saver, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.Composer, int, int):java.lang.Object");
    }

    public static final Object rememberSaveable(Object[] objArr, Function0 function0, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:135)");
        }
        Object objRememberSaveable = rememberSaveable(Arrays.copyOf(objArr, objArr.length), SaverKt.AutoSaver, null, function0, composer, ((i << 6) & 7168) | 384, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return objRememberSaveable;
    }

    public static final Object rememberSaveable(Object[] objArr, Saver saver, Function0 function0, Composer composer, int i) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:180)");
        }
        Object objRememberSaveable = rememberSaveable(Arrays.copyOf(objArr, objArr.length), saver, null, function0, composer, 384 | ((i << 3) & 7168), 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return objRememberSaveable;
    }

    public static final MutableState rememberSaveable(Object[] objArr, SaverKt.AnonymousClass1 anonymousClass1, Function0 function0, Composer composer) {
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart("androidx.compose.runtime.saveable.rememberSaveable (RememberSaveable.kt:208)");
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        RememberSaveableKt$$ExternalSyntheticLambda0 rememberSaveableKt$$ExternalSyntheticLambda0 = new RememberSaveableKt$$ExternalSyntheticLambda0();
        rememberSaveableKt$$ExternalSyntheticLambda0.f$0 = anonymousClass1;
        VarHandle.storeStoreFence();
        RememberSaveableKt$mutableStateSaver$1$2 rememberSaveableKt$mutableStateSaver$1$2 = new RememberSaveableKt$mutableStateSaver$1$2();
        rememberSaveableKt$mutableStateSaver$1$2.$this_with = anonymousClass1;
        VarHandle.storeStoreFence();
        MutableState mutableState = (MutableState) rememberSaveable(objArrCopyOf, SaverKt.Saver(rememberSaveableKt$$ExternalSyntheticLambda0, rememberSaveableKt$mutableStateSaver$1$2), null, function0, composer, 3456, 0);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return mutableState;
    }
}
