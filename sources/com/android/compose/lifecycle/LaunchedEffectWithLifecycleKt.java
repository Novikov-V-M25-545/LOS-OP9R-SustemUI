package com.android.compose.lifecycle;

import java.lang.invoke.VarHandle;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.StandaloneCoroutine;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public abstract class LaunchedEffectWithLifecycleKt {
    public static final LaunchedEffectWithLifecycleKt$launchEffect$$inlined$onDispose$1 launchEffect(CoroutineContext coroutineContext, CoroutineContext coroutineContext2, Function2 function2) {
        StandaloneCoroutine standaloneCoroutineLaunch$default = BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(coroutineContext), coroutineContext2, null, function2, 2);
        LaunchedEffectWithLifecycleKt$launchEffect$$inlined$onDispose$1 launchedEffectWithLifecycleKt$launchEffect$$inlined$onDispose$1 = new LaunchedEffectWithLifecycleKt$launchEffect$$inlined$onDispose$1();
        launchedEffectWithLifecycleKt$launchEffect$$inlined$onDispose$1.$job$inlined = standaloneCoroutineLaunch$default;
        VarHandle.storeStoreFence();
        return launchedEffectWithLifecycleKt$launchEffect$$inlined$onDispose$1;
    }
}
