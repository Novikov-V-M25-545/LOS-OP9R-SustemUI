package com.android.systemui.kairos;

import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.util.NameData;
import com.android.systemui.log.table.DiffableExtensionsKairosKt$$ExternalSyntheticLambda3;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class BuildScopeKt$$ExternalSyntheticLambda8 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ BuildScopeKt$$ExternalSyntheticLambda8(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                DisposableHandle disposableHandle = (DisposableHandle) this.f$0;
                Job job = (Job) this.f$1;
                disposableHandle.dispose();
                job.cancel(null);
                return Unit.INSTANCE;
            case 1:
                NameData nameData = (NameData) this.f$0;
                DiffableExtensionsKairosKt$$ExternalSyntheticLambda3 diffableExtensionsKairosKt$$ExternalSyntheticLambda3 = (DiffableExtensionsKairosKt$$ExternalSyntheticLambda3) this.f$1;
                BuildScopeImpl buildScopeImpl = (BuildScopeImpl) ((BuildScope) obj);
                Events now = buildScopeImpl.getNow();
                BuildScopeKt$$ExternalSyntheticLambda16 buildScopeKt$$ExternalSyntheticLambda16 = new BuildScopeKt$$ExternalSyntheticLambda16(1);
                buildScopeKt$$ExternalSyntheticLambda16.f$0 = diffableExtensionsKairosKt$$ExternalSyntheticLambda3;
                VarHandle.storeStoreFence();
                return buildScopeImpl.observeSync(now, nameData, buildScopeKt$$ExternalSyntheticLambda16);
            default:
                NameData nameData2 = (NameData) this.f$0;
                Function1 function1 = (Function1) this.f$1;
                BuildScopeImpl buildScopeImpl2 = (BuildScopeImpl) ((BuildScope) obj);
                Events now2 = buildScopeImpl2.getNow();
                BuildScopeKt$$ExternalSyntheticLambda5 buildScopeKt$$ExternalSyntheticLambda5 = new BuildScopeKt$$ExternalSyntheticLambda5(1);
                buildScopeKt$$ExternalSyntheticLambda5.f$0 = function1;
                VarHandle.storeStoreFence();
                return buildScopeImpl2.observe(now2, EmptyCoroutineContext.INSTANCE, nameData2, buildScopeKt$$ExternalSyntheticLambda5);
        }
    }
}
