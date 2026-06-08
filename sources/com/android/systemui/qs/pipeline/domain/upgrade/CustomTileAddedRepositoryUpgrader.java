package com.android.systemui.qs.pipeline.domain.upgrade;

import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.qs.pipeline.data.repository.CustomTileAddedRepository;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger;
import com.android.systemui.qs.pipeline.shared.logging.QSPipelineLogger$$ExternalSyntheticLambda0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import kotlin.Function;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class CustomTileAddedRepositoryUpgrader {
    public final CoroutineScope backgroundScope;
    public final CustomTileAddedRepository customTileAddedRepository;
    public final QSPipelineLogger qsPipelineLogger;
    public final List sortedUpgrades;

    /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedRepositoryUpgrader$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Flow $userFlow;
        int label;
        final /* synthetic */ CustomTileAddedRepositoryUpgrader this$0;

        /* JADX INFO: renamed from: com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedRepositoryUpgrader$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final /* synthetic */ class C02781 implements FlowCollector, FunctionAdapter {
            public /* synthetic */ CustomTileAddedRepositoryUpgrader $tmp0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                Object objAccess$upgradeUser = CustomTileAddedRepositoryUpgrader.access$upgradeUser(this.$tmp0, ((Number) obj).intValue(), continuation);
                return objAccess$upgradeUser == CoroutineSingletons.COROUTINE_SUSPENDED ? objAccess$upgradeUser : Unit.INSTANCE;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                    return getFunctionDelegate().equals(((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function getFunctionDelegate() {
                return new FunctionReferenceImpl(2, this.$tmp0, CustomTileAddedRepositoryUpgrader.class, "upgradeUser", "upgradeUser(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Flow flow, CustomTileAddedRepositoryUpgrader customTileAddedRepositoryUpgrader, Continuation continuation) {
            super(2, continuation);
            this.$userFlow = flow;
            this.this$0 = customTileAddedRepositoryUpgrader;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$userFlow, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flow = this.$userFlow;
                CustomTileAddedRepositoryUpgrader customTileAddedRepositoryUpgrader = this.this$0;
                C02781 c02781 = new C02781();
                c02781.$tmp0 = customTileAddedRepositoryUpgrader;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flow.collect(c02781, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public CustomTileAddedRepositoryUpgrader(CustomTileAddedRepository customTileAddedRepository, Set set, CoroutineScope coroutineScope, QSPipelineLogger qSPipelineLogger) {
        this.customTileAddedRepository = customTileAddedRepository;
        this.backgroundScope = coroutineScope;
        this.qsPipelineLogger = qSPipelineLogger;
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            RemoveAlreadyRemovedTiles removeAlreadyRemovedTiles = (RemoveAlreadyRemovedTiles) ((Optional) it.next()).orElse(null);
            if (removeAlreadyRemovedTiles != null) {
                arrayList.add(removeAlreadyRemovedTiles);
            }
        }
        List listSortedWith = CollectionsKt.sortedWith(arrayList, new CustomTileAddedRepositoryUpgrader$special$$inlined$sortedBy$1());
        this.sortedUpgrades = listSortedWith;
        if (!listSortedWith.isEmpty()) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
            Iterator it2 = listSortedWith.iterator();
            while (it2.hasNext()) {
                ((RemoveAlreadyRemovedTiles) it2.next()).getClass();
                arrayList2.add(2);
            }
            ((RemoveAlreadyRemovedTiles) CollectionsKt.last(this.sortedUpgrades)).getClass();
            if (!arrayList2.equals(CollectionsKt.toList(new IntRange(2, 2, 1)))) {
                throw new IllegalStateException("Upgrade versions must all be different and sequential 2..N. Found: ".concat(CollectionsKt.joinToString$default(this.sortedUpgrades, ",", null, null, new CustomTileAddedRepositoryUpgrader$$ExternalSyntheticLambda0(), 30)).toString());
            }
        }
        QSPipelineLogger qSPipelineLogger2 = this.qsPipelineLogger;
        List list = this.sortedUpgrades;
        LogBuffer logBuffer = qSPipelineLogger2.upgraderLogBuffer;
        LogMessage logMessageObtain = logBuffer.obtain("CustomTileAddedRepositoryUpgrader", LogLevel.DEBUG, new QSPipelineLogger$$ExternalSyntheticLambda0(9), null);
        ((LogMessageImpl) logMessageObtain).str1 = CollectionsKt.joinToString$default(list, ",", null, null, new QSPipelineLogger$$ExternalSyntheticLambda0(10), 30);
        logBuffer.commit(logMessageObtain);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:(1:80)|31|32|84|33|34|86|35|72|36|76|37|38|82|39|(1:93)(13:42|88|43|44|74|45|46|47|48|49|69|19|(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:11|(3:78|12|13)|88|43|44|74|45|46|47|48|49|69|19|(4:21|(2:22|(2:24|(1:91)(1:92))(2:90|27))|28|(16:80|31|32|84|33|34|86|35|72|36|76|37|38|82|39|(1:93)(13:42|88|43|44|74|45|46|47|48|49|69|19|(0))))|70|71) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:80|31|32|84|33|34|86|35|72|36|76|37|38|82|39|(1:93)(13:42|88|43|44|74|45|46|47|48|49|69|19|(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(18:11|78|12|13|88|43|44|74|45|46|47|48|49|69|19|(4:21|(2:22|(2:24|(1:91)(1:92))(2:90|27))|28|(16:80|31|32|84|33|34|86|35|72|36|76|37|38|82|39|(1:93)(13:42|88|43|44|74|45|46|47|48|49|69|19|(0))))|70|71) */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0111, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0114, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0116, code lost:
    
        r18 = r6;
        r6 = r4;
        r4 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x011c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x011f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0122, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0124, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00d0 -> B:88:0x00d5). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x012b -> B:69:0x016d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object access$upgradeUser(com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedRepositoryUpgrader r19, int r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instruction units count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedRepositoryUpgrader.access$upgradeUser(com.android.systemui.qs.pipeline.domain.upgrade.CustomTileAddedRepositoryUpgrader, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void start(ReadonlyStateFlow readonlyStateFlow) {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(readonlyStateFlow, this, null), 3);
    }
}
