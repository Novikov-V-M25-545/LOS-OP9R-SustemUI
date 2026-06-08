package com.android.systemui.qs;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.internal.logging.InstanceIdSequence;
import com.android.internal.logging.UiEventLoggerImpl;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.qs.external.TileRequestDialogEventLogger;
import com.android.systemui.qs.external.TileServiceRequestController;
import com.android.systemui.qs.external.TileServiceRequestController$$ExternalSyntheticLambda0;
import com.android.systemui.qs.external.TileServiceRequestController$commandQueueCallback$1;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractor;
import com.android.systemui.qs.pipeline.domain.interactor.CurrentTilesInteractorImpl;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.commandline.CommandRegistry;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class QSHostAdapter {
    public final Map callbacksMap = new LinkedHashMap();
    public final Context context;
    public final CurrentTilesInteractor interactor;
    public final CoroutineScope scope;
    public final TileServiceRequestController.Builder tileServiceRequestControllerBuilder;

    /* JADX INFO: renamed from: com.android.systemui.qs.QSHostAdapter$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return QSHostAdapter.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            QSHostAdapter qSHostAdapter = QSHostAdapter.this;
            TileServiceRequestController.Builder builder = qSHostAdapter.tileServiceRequestControllerBuilder;
            CommandQueue commandQueue = builder.commandQueue;
            CommandRegistry commandRegistry = builder.commandRegistry;
            TileRequestDialogEventLogger tileRequestDialogEventLogger = new TileRequestDialogEventLogger(new UiEventLoggerImpl(), new InstanceIdSequence(1048576));
            DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass43 anonymousClass43 = builder.tileRequestDialogComposeDelegateFactory;
            TileServiceRequestController tileServiceRequestController = new TileServiceRequestController();
            tileServiceRequestController.qsHost = qSHostAdapter;
            tileServiceRequestController.eventLogger = tileRequestDialogEventLogger;
            tileServiceRequestController.tileRequestDialogComposeDelegateFactory = anonymousClass43;
            TileServiceRequestController$commandQueueCallback$1 tileServiceRequestController$commandQueueCallback$1 = new TileServiceRequestController$commandQueueCallback$1();
            tileServiceRequestController$commandQueueCallback$1.this$0 = tileServiceRequestController;
            VarHandle.storeStoreFence();
            VarHandle.storeStoreFence();
            TileServiceRequestController$$ExternalSyntheticLambda0 tileServiceRequestController$$ExternalSyntheticLambda0 = new TileServiceRequestController$$ExternalSyntheticLambda0();
            tileServiceRequestController$$ExternalSyntheticLambda0.f$0 = tileServiceRequestController;
            VarHandle.storeStoreFence();
            commandRegistry.registerCommand("tile-service-add", tileServiceRequestController$$ExternalSyntheticLambda0);
            commandQueue.addCallback((CommandQueue.Callbacks) tileServiceRequestController$commandQueueCallback$1);
            return Unit.INSTANCE;
        }
    }

    public QSHostAdapter(CurrentTilesInteractor currentTilesInteractor, Context context, TileServiceRequestController.Builder builder, CoroutineScope coroutineScope, DumpManager dumpManager) {
        this.interactor = currentTilesInteractor;
        this.context = context;
        this.tileServiceRequestControllerBuilder = builder;
        this.scope = coroutineScope;
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(null), 7);
        dumpManager.registerCriticalDumpable("QSTileHost", currentTilesInteractor);
    }

    public final void addCallback(QSHost$Callback qSHost$Callback) {
        Job jobLaunchTraced$default = CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new QSHostAdapter$addCallback$job$1(this, qSHost$Callback, null), 7);
        synchronized (this.callbacksMap) {
        }
    }

    public final void changeTilesByUser(List list) {
        CurrentTilesInteractor currentTilesInteractor = this.interactor;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(TileSpec.Companion.create((String) it.next()));
        }
        ((CurrentTilesInteractorImpl) currentTilesInteractor).setTiles(arrayList);
    }

    public final List getSpecs() {
        List currentTilesSpecs = this.interactor.getCurrentTilesSpecs();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(currentTilesSpecs, 10));
        Iterator it = currentTilesSpecs.iterator();
        while (it.hasNext()) {
            arrayList.add(((TileSpec) it.next()).getSpec());
        }
        return arrayList;
    }

    public final Context getUserContext() {
        return (Context) ((CurrentTilesInteractorImpl) this.interactor).userContext.$$delegate_0.getValue();
    }

    public final int getUserId() {
        return ((Number) ((CurrentTilesInteractorImpl) this.interactor).userId.$$delegate_0.getValue()).intValue();
    }

    public final void removeCallback(QSHost$Callback qSHost$Callback) {
        synchronized (this.callbacksMap) {
            Job job = (Job) this.callbacksMap.remove(qSHost$Callback);
            if (job != null) {
                job.cancel(null);
            }
        }
    }

    public final void removeTile(String str) {
        ((CurrentTilesInteractorImpl) this.interactor).removeTiles(Collections.singletonList(TileSpec.Companion.create(str)));
    }
}
