package com.android.systemui.education.dagger;

import com.android.systemui.CoreStartable;
import dagger.Lazy;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ContextualEducationModule_Companion_ProvideContextualEducationInteractorFactory implements Provider {
    public static CoreStartable provideContextualEducationInteractor(Lazy lazy) {
        Object obj = lazy.get();
        obj.getClass();
        return (CoreStartable) obj;
    }
}
