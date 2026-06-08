package com.android.systemui.communal.data.repository;

import android.content.SharedPreferences;
import android.content.pm.UserInfo;
import com.android.systemui.settings.UserFileManagerImpl;
import com.android.systemui.util.kotlin.SharedPreferencesExt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class CommunalPrefsRepositoryImpl$readKeyForUser$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ String $key$inlined;
    final /* synthetic */ UserInfo $user$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ CommunalPrefsRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommunalPrefsRepositoryImpl$readKeyForUser$$inlined$flatMapLatest$1(Continuation continuation, CommunalPrefsRepositoryImpl communalPrefsRepositoryImpl, UserInfo userInfo, String str) {
        super(3, continuation);
        this.this$0 = communalPrefsRepositoryImpl;
        this.$user$inlined = userInfo;
        this.$key$inlined = str;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        CommunalPrefsRepositoryImpl$readKeyForUser$$inlined$flatMapLatest$1 communalPrefsRepositoryImpl$readKeyForUser$$inlined$flatMapLatest$1 = new CommunalPrefsRepositoryImpl$readKeyForUser$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$user$inlined, this.$key$inlined);
        communalPrefsRepositoryImpl$readKeyForUser$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        communalPrefsRepositoryImpl$readKeyForUser$$inlined$flatMapLatest$1.L$1 = obj2;
        return communalPrefsRepositoryImpl$readKeyForUser$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        Unit unit = Unit.INSTANCE;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return unit;
        }
        ResultKt.throwOnFailure(obj);
        SharedPreferences sharedPreferences$1 = ((UserFileManagerImpl) this.this$0.userFileManager).getSharedPreferences$1(this.$user$inlined.id, "communal_hub_prefs");
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SharedPreferencesExt.observe(sharedPreferences$1), new CommunalPrefsRepositoryImpl$readKeyForUser$lambda$2$$inlined$emitOnStart$1(2, null));
        String str = this.$key$inlined;
        this.L$0 = null;
        this.L$1 = null;
        this.label = 1;
        FlowKt.ensureActive(flowCollector);
        CommunalPrefsRepositoryImpl$readKeyForUser$lambda$2$$inlined$map$1$2 communalPrefsRepositoryImpl$readKeyForUser$lambda$2$$inlined$map$1$2 = new CommunalPrefsRepositoryImpl$readKeyForUser$lambda$2$$inlined$map$1$2();
        communalPrefsRepositoryImpl$readKeyForUser$lambda$2$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
        communalPrefsRepositoryImpl$readKeyForUser$lambda$2$$inlined$map$1$2.$sharedPrefs$inlined = sharedPreferences$1;
        communalPrefsRepositoryImpl$readKeyForUser$lambda$2$$inlined$map$1$2.$key$inlined = str;
        VarHandle.storeStoreFence();
        Object objCollect = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart.collect(communalPrefsRepositoryImpl$readKeyForUser$lambda$2$$inlined$map$1$2, this);
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        return objCollect == coroutineSingletons ? coroutineSingletons : unit;
    }
}
