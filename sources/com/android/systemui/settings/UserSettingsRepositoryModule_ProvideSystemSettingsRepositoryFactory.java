package com.android.systemui.settings;

import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.util.settings.SystemSettingsImpl;
import com.android.systemui.util.settings.repository.UserAwareSystemSettingsRepository;
import dagger.Lazy;
import dagger.internal.Provider;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class UserSettingsRepositoryModule_ProvideSystemSettingsRepositoryFactory implements Provider {
    public static UserAwareSystemSettingsRepository provideSystemSettingsRepository(Lazy lazy, Lazy lazy2, CoroutineDispatcher coroutineDispatcher, CoroutineContext coroutineContext) {
        return new UserAwareSystemSettingsRepository((SystemSettingsImpl) lazy.get(), (UserRepositoryImpl) lazy2.get(), coroutineDispatcher, coroutineContext);
    }
}
