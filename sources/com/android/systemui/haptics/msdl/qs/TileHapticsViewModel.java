package com.android.systemui.haptics.msdl.qs;

import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.animation.Expandable;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.qs.panels.ui.viewmodel.TileViewModel;
import com.google.android.msdl.data.model.MSDLToken;
import com.google.android.msdl.domain.MSDLPlayer;
import java.lang.invoke.VarHandle;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class TileHapticsViewModel extends ExclusiveActivatable {
    public final ChannelLimitedFlowMerge hapticsState;
    public final MSDLPlayer msdlPlayer;
    public final StateFlowImpl tileAnimationState;
    public final StateFlowImpl tileInteractionState;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TileAnimationState {
        public static final /* synthetic */ TileAnimationState[] $VALUES;
        public static final TileAnimationState ACTIVITY_LAUNCH;
        public static final TileAnimationState DIALOG_LAUNCH;
        public static final TileAnimationState IDLE;

        static {
            TileAnimationState tileAnimationState = new TileAnimationState("IDLE", 0);
            IDLE = tileAnimationState;
            TileAnimationState tileAnimationState2 = new TileAnimationState("DIALOG_LAUNCH", 1);
            DIALOG_LAUNCH = tileAnimationState2;
            TileAnimationState tileAnimationState3 = new TileAnimationState("ACTIVITY_LAUNCH", 2);
            ACTIVITY_LAUNCH = tileAnimationState3;
            TileAnimationState[] tileAnimationStateArr = {tileAnimationState, tileAnimationState2, tileAnimationState3};
            $VALUES = tileAnimationStateArr;
            EnumEntriesKt.enumEntries(tileAnimationStateArr);
        }

        public static TileAnimationState valueOf(String str) {
            return (TileAnimationState) Enum.valueOf(TileAnimationState.class, str);
        }

        public static TileAnimationState[] values() {
            return (TileAnimationState[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TileHapticsState {
        public static final /* synthetic */ TileHapticsState[] $VALUES;
        public static final TileHapticsState LONG_PRESS;
        public static final TileHapticsState NO_HAPTICS;
        public static final TileHapticsState TOGGLE_OFF;
        public static final TileHapticsState TOGGLE_ON;

        static {
            TileHapticsState tileHapticsState = new TileHapticsState("TOGGLE_ON", 0);
            TOGGLE_ON = tileHapticsState;
            TileHapticsState tileHapticsState2 = new TileHapticsState("TOGGLE_OFF", 1);
            TOGGLE_OFF = tileHapticsState2;
            TileHapticsState tileHapticsState3 = new TileHapticsState("LONG_PRESS", 2);
            LONG_PRESS = tileHapticsState3;
            TileHapticsState tileHapticsState4 = new TileHapticsState("NO_HAPTICS", 3);
            NO_HAPTICS = tileHapticsState4;
            TileHapticsState[] tileHapticsStateArr = {tileHapticsState, tileHapticsState2, tileHapticsState3, tileHapticsState4};
            $VALUES = tileHapticsStateArr;
            EnumEntriesKt.enumEntries(tileHapticsStateArr);
        }

        public static TileHapticsState valueOf(String str) {
            return (TileHapticsState) Enum.valueOf(TileHapticsState.class, str);
        }

        public static TileHapticsState[] values() {
            return (TileHapticsState[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class TileInteractionState {
        public static final /* synthetic */ TileInteractionState[] $VALUES;
        public static final TileInteractionState CLICKED;
        public static final TileInteractionState IDLE;
        public static final TileInteractionState LONG_CLICKED;

        static {
            TileInteractionState tileInteractionState = new TileInteractionState("IDLE", 0);
            IDLE = tileInteractionState;
            TileInteractionState tileInteractionState2 = new TileInteractionState("CLICKED", 1);
            CLICKED = tileInteractionState2;
            TileInteractionState tileInteractionState3 = new TileInteractionState("LONG_CLICKED", 2);
            LONG_CLICKED = tileInteractionState3;
            TileInteractionState[] tileInteractionStateArr = {tileInteractionState, tileInteractionState2, tileInteractionState3};
            $VALUES = tileInteractionStateArr;
            EnumEntriesKt.enumEntries(tileInteractionStateArr);
        }

        public static TileInteractionState valueOf(String str) {
            return (TileInteractionState) Enum.valueOf(TileInteractionState.class, str);
        }

        public static TileInteractionState[] values() {
            return (TileInteractionState[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$createStateAwareExpandable$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            StateFlowImpl stateFlowImpl = ((TileHapticsViewModel) this.receiver).tileAnimationState;
            TileAnimationState tileAnimationState = TileAnimationState.DIALOG_LAUNCH;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, tileAnimationState);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$createStateAwareExpandable$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            StateFlowImpl stateFlowImpl = ((TileHapticsViewModel) this.receiver).tileAnimationState;
            TileAnimationState tileAnimationState = TileAnimationState.IDLE;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, tileAnimationState);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$createStateAwareExpandable$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            StateFlowImpl stateFlowImpl = ((TileHapticsViewModel) this.receiver).tileAnimationState;
            TileAnimationState tileAnimationState = TileAnimationState.ACTIVITY_LAUNCH;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, tileAnimationState);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$createStateAwareExpandable$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            StateFlowImpl stateFlowImpl = ((TileHapticsViewModel) this.receiver).tileAnimationState;
            TileAnimationState tileAnimationState = TileAnimationState.IDLE;
            stateFlowImpl.getClass();
            stateFlowImpl.updateState(null, tileAnimationState);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$onActivated$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C06541 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C06541(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            TileHapticsViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$onActivated$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class C06552 implements FlowCollector {
        public /* synthetic */ TileHapticsViewModel this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            MSDLToken mSDLToken;
            int iOrdinal = ((TileHapticsState) obj).ordinal();
            if (iOrdinal == 0) {
                mSDLToken = MSDLToken.SWITCH_ON;
            } else if (iOrdinal == 1) {
                mSDLToken = MSDLToken.SWITCH_OFF;
            } else if (iOrdinal == 2) {
                mSDLToken = MSDLToken.LONG_PRESS;
            } else {
                if (iOrdinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                mSDLToken = null;
            }
            if (mSDLToken != null) {
                TileHapticsViewModel tileHapticsViewModel = this.this$0;
                MSDLPlayer mSDLPlayer = tileHapticsViewModel.msdlPlayer;
                MSDLPlayer.Companion companion = MSDLPlayer.Companion;
                mSDLPlayer.playToken(mSDLToken, null);
                StateFlowImpl stateFlowImpl = tileHapticsViewModel.tileInteractionState;
                TileInteractionState tileInteractionState = TileInteractionState.IDLE;
                stateFlowImpl.getClass();
                stateFlowImpl.updateState(null, tileInteractionState);
                StateFlowImpl stateFlowImpl2 = tileHapticsViewModel.tileAnimationState;
                TileAnimationState tileAnimationState = TileAnimationState.IDLE;
                stateFlowImpl2.getClass();
                stateFlowImpl2.updateState(null, tileAnimationState);
            }
            return Unit.INSTANCE;
        }
    }

    public TileHapticsViewModel(MSDLPlayer mSDLPlayer, TileViewModel tileViewModel) {
        this.msdlPlayer = mSDLPlayer;
        StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(TileInteractionState.IDLE);
        this.tileInteractionState = stateFlowImplMutableStateFlow;
        this.tileAnimationState = StateFlowKt.MutableStateFlow(TileAnimationState.IDLE);
        this.hapticsState = FlowKt.merge(FlowKt.distinctUntilChanged(FlowKt.flow(new TileHapticsViewModel$special$$inlined$transform$1(com.android.systemui.util.kotlin.FlowKt.pairwise(FlowKt.mapLatest(tileViewModel.state, new TileHapticsViewModel$toggleHapticsState$1(2, null))), null, this))), FlowKt.distinctUntilChanged(FlowKt.mapLatest(stateFlowImplMutableStateFlow, new TileHapticsViewModel$interactionHapticsState$1(2, null))));
    }

    public final StateAwareExpandableKt$withStateAwareness$3 createStateAwareExpandable(Expandable expandable) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0, this, TileHapticsViewModel.class, "onDialogDrawingStart", "onDialogDrawingStart()V", 0);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0, this, TileHapticsViewModel.class, "onDialogDrawingEnd", "onDialogDrawingEnd()V", 0);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(0, this, TileHapticsViewModel.class, "onActivityLaunchTransitionStart", "onActivityLaunchTransitionStart()V", 0);
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(0, this, TileHapticsViewModel.class, "onActivityLaunchTransitionEnd", "onActivityLaunchTransitionEnd()V", 0);
        StateAwareExpandableKt$withStateAwareness$3 stateAwareExpandableKt$withStateAwareness$3 = new StateAwareExpandableKt$withStateAwareness$3();
        stateAwareExpandableKt$withStateAwareness$3.$delegate = expandable;
        stateAwareExpandableKt$withStateAwareness$3.$onActivityLaunchTransitionStart = anonymousClass3;
        stateAwareExpandableKt$withStateAwareness$3.$onActivityLaunchTransitionEnd = anonymousClass4;
        stateAwareExpandableKt$withStateAwareness$3.$onDialogDrawingStart = anonymousClass1;
        stateAwareExpandableKt$withStateAwareness$3.$onDialogDrawingEnd = anonymousClass2;
        VarHandle.storeStoreFence();
        return stateAwareExpandableKt$withStateAwareness$3;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.C06541
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$onActivated$1 r0 = (com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.C06541) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$onActivated$1 r0 = new com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r6 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r6
            r0.<init>(r6)
        L1a:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L3b
            if (r2 == r3) goto L30
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L30:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L39
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L39
            r6.<init>()     // Catch: java.lang.Throwable -> L39
            throw r6     // Catch: java.lang.Throwable -> L39
        L39:
            r6 = move-exception
            goto L5d
        L3b:
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L39
            goto L57
        L3f:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge r6 = r5.hapticsState     // Catch: java.lang.Throwable -> L39
            com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$onActivated$2 r2 = new com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$onActivated$2     // Catch: java.lang.Throwable -> L39
            r2.<init>()     // Catch: java.lang.Throwable -> L39
            r2.this$0 = r5     // Catch: java.lang.Throwable -> L39
            java.lang.invoke.VarHandle.storeStoreFence()     // Catch: java.lang.Throwable -> L39
            r0.label = r4     // Catch: java.lang.Throwable -> L39
            java.lang.Object r6 = r6.collect(r2, r0)     // Catch: java.lang.Throwable -> L39
            if (r6 != r1) goto L57
            return r1
        L57:
            r0.label = r3     // Catch: java.lang.Throwable -> L39
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)     // Catch: java.lang.Throwable -> L39
            return r1
        L5d:
            com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$TileInteractionState r0 = com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.TileInteractionState.IDLE
            kotlinx.coroutines.flow.StateFlowImpl r1 = r5.tileInteractionState
            r1.getClass()
            r2 = 0
            r1.updateState(r2, r0)
            com.android.systemui.haptics.msdl.qs.TileHapticsViewModel$TileAnimationState r0 = com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.TileAnimationState.IDLE
            kotlinx.coroutines.flow.StateFlowImpl r5 = r5.tileAnimationState
            r5.getClass()
            r5.updateState(r2, r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.haptics.msdl.qs.TileHapticsViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
