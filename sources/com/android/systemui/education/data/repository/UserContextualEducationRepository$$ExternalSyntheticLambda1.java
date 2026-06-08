package com.android.systemui.education.data.repository;

import androidx.datastore.preferences.PreferenceDataStoreFile;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class UserContextualEducationRepository$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ UserContextualEducationRepository f$0;
    public /* synthetic */ int f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return PreferenceDataStoreFile.preferencesDataStoreFile(this.f$0.applicationContext, String.format("education/USER%s_ContextualEducation", Arrays.copyOf(new Object[]{Integer.valueOf(this.f$1)}, 1)));
    }
}
