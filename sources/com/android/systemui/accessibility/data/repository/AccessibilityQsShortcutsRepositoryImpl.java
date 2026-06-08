package com.android.systemui.accessibility.data.repository;

import android.content.Context;
import android.util.SparseArray;
import android.view.accessibility.AccessibilityManager;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.internal.accessibility.AccessibilityShortcutController;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class AccessibilityQsShortcutsRepositoryImpl {
    public static final Map TILE_SPEC_TO_COMPONENT_MAPPING = MapsKt.mapOf(new Pair("color_correction", AccessibilityShortcutController.DALTONIZER_TILE_COMPONENT_NAME), new Pair("inversion", AccessibilityShortcutController.COLOR_INVERSION_TILE_COMPONENT_NAME), new Pair("onehanded", AccessibilityShortcutController.ONE_HANDED_TILE_COMPONENT_NAME), new Pair("reduce_brightness", AccessibilityShortcutController.REDUCE_BRIGHT_COLORS_TILE_SERVICE_COMPONENT_NAME), new Pair("font_scaling", AccessibilityShortcutController.FONT_SIZE_TILE_COMPONENT_NAME), new Pair("hearing_devices", AccessibilityShortcutController.ACCESSIBILITY_HEARING_AIDS_TILE_COMPONENT_NAME));
    public final ReadonlyStateFlow a11yUserInitializationCompleteState;
    public final CoroutineDispatcher backgroundDispatcher;
    public final LogBuffer logBuffer;
    public final AccessibilityManager manager;
    public final StateFlowImpl pendingExecution = StateFlowKt.MutableStateFlow(null);
    public final SparseArray userA11yQsShortcutsRepositories;
    public final DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass180 userA11yQsShortcutsRepositoryFactory;

    /* JADX INFO: renamed from: com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepositoryImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepositoryImpl$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C00381 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ AccessibilityQsShortcutsRepositoryImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00381(AccessibilityQsShortcutsRepositoryImpl accessibilityQsShortcutsRepositoryImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = accessibilityQsShortcutsRepositoryImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C00381 c00381 = new C00381(this.this$0, continuation);
                c00381.L$0 = obj;
                return c00381;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C00381) create((Integer) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Integer num = (Integer) this.L$0;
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
                Pair pair = (Pair) this.this$0.pendingExecution.getValue();
                if (pair != null) {
                    Context context = (Context) pair.component1();
                    List list = (List) pair.component2();
                    LogBuffer logBuffer = this.this$0.logBuffer;
                    LogMessage logMessageObtain = logBuffer.obtain("AccessibilityQsShortcutsRepository", LogLevel.DEBUG, new AccessibilityQsShortcutsRepositoryImpl$$ExternalSyntheticLambda0(2), null);
                    LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                    logMessageImpl.int1 = context.getUserId();
                    logMessageImpl.str1 = String.valueOf(num);
                    logBuffer.commit(logMessageObtain);
                    int userId = context.getUserId();
                    if (num != null && userId == num.intValue()) {
                        AccessibilityQsShortcutsRepositoryImpl accessibilityQsShortcutsRepositoryImpl = this.this$0;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 1;
                        if (accessibilityQsShortcutsRepositoryImpl.notifyAccessibilityManagerTilesChanged(context, list, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    }
                }
                return unit;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AccessibilityQsShortcutsRepositoryImpl.this.new AnonymousClass1(continuation);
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
                AccessibilityQsShortcutsRepositoryImpl accessibilityQsShortcutsRepositoryImpl = AccessibilityQsShortcutsRepositoryImpl.this;
                ReadonlyStateFlow readonlyStateFlow = accessibilityQsShortcutsRepositoryImpl.a11yUserInitializationCompleteState;
                C00381 c00381 = new C00381(accessibilityQsShortcutsRepositoryImpl, null);
                this.label = 1;
                if (FlowKt.collectLatest(readonlyStateFlow, c00381, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepositoryImpl$notifyAccessibilityManagerTilesChanged$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C05721 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C05721(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            return AccessibilityQsShortcutsRepositoryImpl.this.notifyAccessibilityManagerTilesChanged(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepositoryImpl$notifyAccessibilityManagerTilesChanged$7, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass7 extends SuspendLambda implements Function2 {
        final /* synthetic */ List $newTiles;
        final /* synthetic */ Context $userContext;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(Context context, List list, Continuation continuation) {
            super(2, continuation);
            this.$userContext = context;
            this.$newTiles = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AccessibilityQsShortcutsRepositoryImpl.this.new AnonymousClass7(this.$userContext, this.$newTiles, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass7 anonymousClass7 = (AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass7.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AccessibilityQsShortcutsRepositoryImpl.this.manager.notifyQuickSettingsTilesChanged(this.$userContext.getUserId(), this.$newTiles);
            return Unit.INSTANCE;
        }
    }

    public AccessibilityQsShortcutsRepositoryImpl(AccessibilityManager accessibilityManager, DaggerReferenceGlobalRootComponent.ReferenceSysUIComponentImpl.SwitchingProvider.AnonymousClass180 anonymousClass180, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope, LogBuffer logBuffer) {
        this.manager = accessibilityManager;
        this.userA11yQsShortcutsRepositoryFactory = anonymousClass180;
        this.backgroundDispatcher = coroutineDispatcher;
        this.logBuffer = logBuffer;
        this.a11yUserInitializationCompleteState = FlowKt.stateIn(FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new AccessibilityQsShortcutsRepositoryImpl$a11yUserInitializationCompleteState$1(this, null)), coroutineDispatcher), coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        BuildersKt.launch$default(coroutineScope, coroutineDispatcher, null, new AnonymousClass1(null), 2);
        this.userA11yQsShortcutsRepositories = new SparseArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x018a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object notifyAccessibilityManagerTilesChanged(android.content.Context r18, java.util.List r19, kotlin.coroutines.jvm.internal.ContinuationImpl r20) {
        /*
            Method dump skipped, instruction units count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.data.repository.AccessibilityQsShortcutsRepositoryImpl.notifyAccessibilityManagerTilesChanged(android.content.Context, java.util.List, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
