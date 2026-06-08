package androidx.datastore.preferences.core;

import java.io.File;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PreferenceDataStoreFactory$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Function0 f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        File file = (File) this.f$0.invoke();
        if (Intrinsics.areEqual(StringsKt.substringAfterLast('.', file.getName(), ""), "preferences_pb")) {
            return file.getAbsoluteFile();
        }
        throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
    }
}
