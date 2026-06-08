package com.android.systemui.dreams.homecontrols.system.domain.interactor;

import android.content.SharedPreferences;
import android.content.pm.UserInfo;
import com.android.systemui.controls.panels.AuthorizedPanelsRepository;
import com.android.systemui.controls.panels.AuthorizedPanelsRepositoryImpl;
import com.android.systemui.controls.panels.AuthorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$emitOnStart$1;
import com.android.systemui.controls.panels.AuthorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$map$1$2;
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
public final class HomeControlsComponentInteractor$special$$inlined$flatMapLatest$2 extends SuspendLambda implements Function3 {
    final /* synthetic */ AuthorizedPanelsRepository $authorizedPanelsRepository$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeControlsComponentInteractor$special$$inlined$flatMapLatest$2(Continuation continuation, AuthorizedPanelsRepository authorizedPanelsRepository) {
        super(3, continuation);
        this.$authorizedPanelsRepository$inlined = authorizedPanelsRepository;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        HomeControlsComponentInteractor$special$$inlined$flatMapLatest$2 homeControlsComponentInteractor$special$$inlined$flatMapLatest$2 = new HomeControlsComponentInteractor$special$$inlined$flatMapLatest$2((Continuation) obj3, this.$authorizedPanelsRepository$inlined);
        homeControlsComponentInteractor$special$$inlined$flatMapLatest$2.L$0 = (FlowCollector) obj;
        homeControlsComponentInteractor$special$$inlined$flatMapLatest$2.L$1 = obj2;
        return homeControlsComponentInteractor$special$$inlined$flatMapLatest$2.invokeSuspend(Unit.INSTANCE);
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
        AuthorizedPanelsRepositoryImpl authorizedPanelsRepositoryImpl = (AuthorizedPanelsRepositoryImpl) this.$authorizedPanelsRepository$inlined;
        SharedPreferences sharedPreferencesInstantiateSharedPrefs = authorizedPanelsRepositoryImpl.instantiateSharedPrefs(((UserInfo) obj2).getUserHandle());
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart = FlowKt.onStart(SharedPreferencesExt.observe(sharedPreferencesInstantiateSharedPrefs), new AuthorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$emitOnStart$1(2, null));
        this.L$0 = null;
        this.L$1 = null;
        this.label = 1;
        FlowKt.ensureActive(flowCollector);
        AuthorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$map$1$2 authorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$map$1$2 = new AuthorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$map$1$2();
        authorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$map$1$2.$this_unsafeFlow = flowCollector;
        authorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$map$1$2.this$0 = authorizedPanelsRepositoryImpl;
        authorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$map$1$2.$prefs$inlined = sharedPreferencesInstantiateSharedPrefs;
        VarHandle.storeStoreFence();
        Object objCollect = flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1OnStart.collect(authorizedPanelsRepositoryImpl$observeAuthorizedPanels$$inlined$map$1$2, this);
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        if (objCollect != coroutineSingletons) {
            objCollect = unit;
        }
        return objCollect == coroutineSingletons ? coroutineSingletons : unit;
    }
}
