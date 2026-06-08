package com.android.systemui.clock.ui.viewmodel;

import android.icu.text.DateTimePatternGenerator;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.clock.domain.interactor.ClockInteractor;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.util.time.DateFormatUtil;
import java.util.Date;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class ClockViewModel extends ExclusiveActivatable {
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 _clockText;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 _contentDescriptionText;
    public final AmPmStyle amPmStyle;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 clockTextFormat;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 contentDescriptionFormat;
    public final DateFormatUtil dateFormatUtil;
    public DateTimePatternGenerator dateTimePatternGenerator;
    public final Hydrator hydrator;
    public final ParcelableSnapshotMutableState longerDateText$delegate;
    public final ParcelableSnapshotMutableState shorterDateText$delegate;

    /* JADX INFO: renamed from: com.android.systemui.clock.ui.viewmodel.ClockViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            ClockViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.clock.ui.viewmodel.ClockViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.clock.ui.viewmodel.ClockViewModel$onActivated$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ClockViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ClockViewModel clockViewModel, Continuation continuation) {
                super(2, continuation);
                this.this$0 = clockViewModel;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
                }
                ResultKt.throwOnFailure(obj);
                Hydrator hydrator = this.this$0.hydrator;
                this.label = 1;
                hydrator.activate(this);
                return coroutineSingletons;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = ClockViewModel.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                throw AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(obj);
            }
            ResultKt.throwOnFailure(obj);
            CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass1(ClockViewModel.this, null), 7);
            this.L$0 = null;
            this.label = 1;
            DelayKt.awaitCancellation(this);
            return coroutineSingletons;
        }
    }

    public ClockViewModel(ClockInteractor clockInteractor, DateFormatUtil dateFormatUtil, AmPmStyle amPmStyle) {
        this.dateFormatUtil = dateFormatUtil;
        this.amPmStyle = amPmStyle;
        Hydrator hydrator = new Hydrator("ClockViewModel.hydrator", null);
        this.hydrator = hydrator;
        FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 = clockInteractor.onTimezoneOrLocaleChanged;
        ReadonlyStateFlow readonlyStateFlow = clockInteractor.showSeconds;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(flowKt__EmittersKt$onStart$$inlined$unsafeFlow$1, readonlyStateFlow, new ClockViewModel$contentDescriptionFormat$1(this, null));
        this.contentDescriptionFormat = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        ReadonlyStateFlow readonlyStateFlow2 = clockInteractor.currentTime;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2 = FlowKt.flowCombine(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, readonlyStateFlow2, new ClockViewModel$_contentDescriptionText$1(3, null));
        this._contentDescriptionText = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2;
        hydrator.hydratedStateOf("clockContentDescriptionText", ((Date) readonlyStateFlow2.$$delegate_0.getValue()).toString(), flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine2);
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine3 = FlowKt.flowCombine(clockInteractor.onTimezoneOrLocaleChanged, readonlyStateFlow, new ClockViewModel$clockTextFormat$1(this, null));
        this.clockTextFormat = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine3;
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine4 = FlowKt.flowCombine(flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine3, readonlyStateFlow2, new ClockViewModel$_clockText$1(3, null));
        this._clockText = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine4;
        hydrator.hydratedStateOf("clockText", ((Date) readonlyStateFlow2.$$delegate_0.getValue()).toString(), flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine4);
        this.longerDateText$delegate = hydrator.hydratedStateOf("longerDateText", "", FlowKt.flowCombine(clockInteractor.longerDateFormat, readonlyStateFlow2, new ClockViewModel$longerDateText$2(3, null)));
        this.shorterDateText$delegate = hydrator.hydratedStateOf("shorterDateText", "", FlowKt.flowCombine(clockInteractor.shorterDateFormat, readonlyStateFlow2, new ClockViewModel$shorterDateText$2(3, null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.clock.ui.viewmodel.ClockViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.clock.ui.viewmodel.ClockViewModel$onActivated$1 r0 = (com.android.systemui.clock.ui.viewmodel.ClockViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.clock.ui.viewmodel.ClockViewModel$onActivated$1 r0 = new com.android.systemui.clock.ui.viewmodel.ClockViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L43
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.clock.ui.viewmodel.ClockViewModel$onActivated$2 r5 = new com.android.systemui.clock.ui.viewmodel.ClockViewModel$onActivated$2
            r2 = 0
            r5.<init>(r2)
            r0.label = r3
            java.lang.Object r4 = kotlinx.coroutines.CoroutineScopeKt.coroutineScope(r0, r5)
            if (r4 != r1) goto L43
            return r1
        L43:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.clock.ui.viewmodel.ClockViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
