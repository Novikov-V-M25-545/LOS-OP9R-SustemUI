package com.android.systemui.scene;

import dagger.internal.Provider;
import kotlin.collections.EmptySet;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class EmptySceneModule_EmptySceneSetFactory implements Provider {
    public static EmptySet emptySceneSet() {
        EmptySet emptySet = EmptySet.INSTANCE;
        emptySet.getClass();
        return emptySet;
    }
}
