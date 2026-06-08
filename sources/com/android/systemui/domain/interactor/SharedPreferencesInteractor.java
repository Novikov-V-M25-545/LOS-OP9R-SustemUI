package com.android.systemui.domain.interactor;

import com.android.systemui.settings.UserFileManager;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class SharedPreferencesInteractor {
    public CoroutineDispatcher bgDispatcher;
    public UserFileManager userFileManager;
    public SelectedUserInteractor userInteractor;
}
