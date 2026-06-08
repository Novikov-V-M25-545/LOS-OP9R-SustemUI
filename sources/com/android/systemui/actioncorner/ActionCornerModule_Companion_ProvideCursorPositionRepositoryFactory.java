package com.android.systemui.actioncorner;

import com.android.app.displaylib.PerDisplayInstanceRepositoryImpl;
import com.android.systemui.cursorposition.data.repository.SingleDisplayCursorPositionRepositoryFactory;
import dagger.internal.Provider;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class ActionCornerModule_Companion_ProvideCursorPositionRepositoryFactory implements Provider {
    public static PerDisplayInstanceRepositoryImpl provideCursorPositionRepository(PerDisplayInstanceRepositoryImpl.Factory factory, SingleDisplayCursorPositionRepositoryFactory singleDisplayCursorPositionRepositoryFactory) {
        return factory.create("CursorPositionRepositoryPerDisplayRepo", singleDisplayCursorPositionRepositoryFactory, null, false);
    }
}
