package com.android.systemui.kairos;

import com.android.systemui.kairos.util.NameData;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public interface EffectScope extends KairosScope {
    Job launch(CoroutineContext coroutineContext, CoroutineStart coroutineStart, NameData nameData, Function2 function2);
}
