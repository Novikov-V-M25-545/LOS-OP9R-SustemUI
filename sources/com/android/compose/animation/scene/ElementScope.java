package com.android.compose.animation.scene;

import androidx.compose.runtime.Composer;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface ElementScope {
    AnimatedState animateElementValueAsState(Object obj, ValueKey valueKey, SharedValueType sharedValueType, boolean z, Composer composer, int i);

    void content(Function3 function3, Composer composer, int i);
}
