package com.android.systemui.scene.data.model;

import java.lang.invoke.VarHandle;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class SceneStackKt {
    public static final SceneStackKt$asIterable$$inlined$Iterable$1 asIterable(SceneStack sceneStack) {
        SceneStackKt$asIterable$$inlined$Iterable$1 sceneStackKt$asIterable$$inlined$Iterable$1 = new SceneStackKt$asIterable$$inlined$Iterable$1();
        sceneStackKt$asIterable$$inlined$Iterable$1.$this_asIterable$inlined = sceneStack;
        VarHandle.storeStoreFence();
        return sceneStackKt$asIterable$$inlined$Iterable$1;
    }
}
