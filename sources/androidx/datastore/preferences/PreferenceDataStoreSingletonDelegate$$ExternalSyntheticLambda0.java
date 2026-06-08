package androidx.datastore.preferences;

import android.content.Context;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class PreferenceDataStoreSingletonDelegate$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ Context f$0;
    public /* synthetic */ PreferenceDataStoreSingletonDelegate f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Context context = this.f$0;
        PreferenceDataStoreSingletonDelegate preferenceDataStoreSingletonDelegate = this.f$1;
        context.getClass();
        preferenceDataStoreSingletonDelegate.getClass();
        return PreferenceDataStoreFile.preferencesDataStoreFile(context, "TutorialScheduler");
    }
}
