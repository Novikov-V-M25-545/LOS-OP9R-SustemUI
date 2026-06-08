package com.android.systemui.statusbar.pipeline.shared.ui.binder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.ActivityManager;
import android.app.WindowConfiguration;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.compose.animation.TransitionData$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.app.animation.Interpolators;
import com.android.keyguard.logging.BiometricUnlockLogger$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.shared.system.TaskStackChangeListeners;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.MediaProjectionStopDialogModel;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.MediaProjectionStopDialogModel$Shown$createAndShowDialog$1;
import com.android.systemui.statusbar.chips.mediaprojection.domain.model.MediaProjectionStopDialogModel$Shown$createAndShowDialog$2;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.events.shared.model.SystemEventAnimationState;
import com.android.systemui.statusbar.notification.icon.ui.viewbinder.ConnectedDisplaysStatusBarNotificationIconViewStore;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.phone.fragment.CollapsedStatusBarFragment;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl;
import com.android.systemui.statusbar.pipeline.shared.ui.model.SystemInfoCombinedVisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.model.VisibilityModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModel;
import com.android.systemui.statusbar.pipeline.shared.ui.viewmodel.HomeStatusBarViewModelImpl;
import com.android.systemui.statusbar.policy.Clock;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.StateFlowKt;
import lineageos.providers.LineageSettings;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class HomeStatusBarViewBinderImpl implements HomeStatusBarViewBinder {
    public ConnectedDisplaysStatusBarNotificationIconViewStore.Factory viewStoreFactory;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class ClockState {
        public final boolean autoHide;
        public final boolean denyListed;
        public final boolean hideForHun;
        public final int position;
        public final VisibilityModel visibilityModel;

        public ClockState(boolean z, boolean z2, boolean z3, int i, VisibilityModel visibilityModel) {
            this.autoHide = z;
            this.denyListed = z2;
            this.hideForHun = z3;
            this.position = i;
            this.visibilityModel = visibilityModel;
        }

        public static ClockState copy$default(ClockState clockState, boolean z, boolean z2, boolean z3, int i, VisibilityModel visibilityModel, int i2) {
            if ((i2 & 1) != 0) {
                z = clockState.autoHide;
            }
            boolean z4 = z;
            if ((i2 & 2) != 0) {
                z2 = clockState.denyListed;
            }
            boolean z5 = z2;
            if ((i2 & 4) != 0) {
                z3 = clockState.hideForHun;
            }
            boolean z6 = z3;
            if ((i2 & 8) != 0) {
                i = clockState.position;
            }
            int i3 = i;
            if ((i2 & 16) != 0) {
                visibilityModel = clockState.visibilityModel;
            }
            clockState.getClass();
            return new ClockState(z4, z5, z6, i3, visibilityModel);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClockState)) {
                return false;
            }
            ClockState clockState = (ClockState) obj;
            return this.autoHide == clockState.autoHide && this.denyListed == clockState.denyListed && this.hideForHun == clockState.hideForHun && this.position == clockState.position && Intrinsics.areEqual(this.visibilityModel, clockState.visibilityModel);
        }

        public final int hashCode() {
            return this.visibilityModel.hashCode() + KeyframesSpec$KeyframeEntity$$ExternalSyntheticOutline0.m(this.position, TransitionData$$ExternalSyntheticOutline0.m(TransitionData$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.autoHide) * 31, 31, this.denyListed), 31, this.hideForHun), 31);
        }

        public final String toString() {
            StringBuilder sbM = BiometricUnlockLogger$$ExternalSyntheticOutline0.m("ClockState(autoHide=", ", denyListed=", ", hideForHun=", this.autoHide, this.denyListed);
            sbM.append(this.hideForHun);
            sbM.append(", position=");
            sbM.append(this.position);
            sbM.append(", visibilityModel=");
            sbM.append(this.visibilityModel);
            sbM.append(")");
            return sbM.toString();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        final /* synthetic */ Clock $centerClock;
        final /* synthetic */ int $displayId;
        final /* synthetic */ Clock $leftClock;
        final /* synthetic */ StatusBarVisibilityChangeListener $listener;
        final /* synthetic */ View $networkTrafficCenterView;
        final /* synthetic */ View $networkTrafficStartView;
        final /* synthetic */ View $notificationIconsArea;
        final /* synthetic */ View $primaryChipView;
        final /* synthetic */ Clock $rightClock;
        final /* synthetic */ Function1 $systemEventChipAnimateIn;
        final /* synthetic */ Function1 $systemEventChipAnimateOut;
        final /* synthetic */ View $systemInfoView;
        final /* synthetic */ View $view;
        final /* synthetic */ HomeStatusBarViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ HomeStatusBarViewBinderImpl this$0;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C04231 extends SuspendLambda implements Function2 {
            final /* synthetic */ LifecycleOwner $$this$repeatWhenAttached;
            final /* synthetic */ Clock $centerClock;
            final /* synthetic */ int $displayId;
            final /* synthetic */ Clock $leftClock;
            final /* synthetic */ StatusBarVisibilityChangeListener $listener;
            final /* synthetic */ View $networkTrafficCenterView;
            final /* synthetic */ View $networkTrafficStartView;
            final /* synthetic */ View $notificationIconsArea;
            final /* synthetic */ View $primaryChipView;
            final /* synthetic */ Clock $rightClock;
            final /* synthetic */ Function1 $systemEventChipAnimateIn;
            final /* synthetic */ Function1 $systemEventChipAnimateOut;
            final /* synthetic */ View $systemInfoView;
            final /* synthetic */ View $view;
            final /* synthetic */ HomeStatusBarViewModel $viewModel;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ HomeStatusBarViewBinderImpl this$0;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$11, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass11 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $operatorNameView;
                final /* synthetic */ HomeStatusBarViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$11$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C04241 implements FlowCollector {
                    public /* synthetic */ Object $operatorNameView;
                    public final /* synthetic */ int $r8$classId;

                    public /* synthetic */ C04241(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        Object value;
                        switch (this.$r8$classId) {
                            case 0:
                                ((View) this.$operatorNameView).setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                                break;
                            default:
                                Pair pair = (Pair) obj;
                                VisibilityModel visibilityModel = (VisibilityModel) pair.component1();
                                boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                                MutableStateFlow mutableStateFlow = (MutableStateFlow) this.$operatorNameView;
                                do {
                                    value = mutableStateFlow.getValue();
                                } while (!mutableStateFlow.compareAndSet(value, ClockState.copy$default((ClockState) value, false, false, zBooleanValue, 0, visibilityModel, 11)));
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass11(HomeStatusBarViewModel homeStatusBarViewModel, View view, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = homeStatusBarViewModel;
                    this.$operatorNameView = view;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass11(this.$viewModel, this.$operatorNameView, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass11) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flow = ((HomeStatusBarViewModelImpl) this.$viewModel).shouldShowOperatorNameView;
                        View view = this.$operatorNameView;
                        C04241 c04241 = new C04241(0);
                        c04241.$operatorNameView = view;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flow.collect(c04241, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$12, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass12 extends SuspendLambda implements Function2 {
                final /* synthetic */ MutableStateFlow $clockState;
                final /* synthetic */ HomeStatusBarViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$12$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                final class C04251 extends SuspendLambda implements Function3 {
                    /* synthetic */ Object L$0;
                    /* synthetic */ boolean Z$0;
                    int label;

                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        C04251 c04251 = new C04251(3, (Continuation) obj3);
                        c04251.L$0 = (VisibilityModel) obj;
                        c04251.Z$0 = zBooleanValue;
                        return c04251.invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        VisibilityModel visibilityModel = (VisibilityModel) this.L$0;
                        boolean z = this.Z$0;
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (this.label != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return new Pair(visibilityModel, Boolean.valueOf(z));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass12(HomeStatusBarViewModel homeStatusBarViewModel, MutableStateFlow mutableStateFlow, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = homeStatusBarViewModel;
                    this.$clockState = mutableStateFlow;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass12(this.$viewModel, this.$clockState, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass12) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        HomeStatusBarViewModelImpl homeStatusBarViewModelImpl = (HomeStatusBarViewModelImpl) this.$viewModel;
                        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(homeStatusBarViewModelImpl.isClockVisible, homeStatusBarViewModelImpl.hideStartSideContentForHeadsUp, new C04251(3, null));
                        MutableStateFlow mutableStateFlow = this.$clockState;
                        AnonymousClass11.C04241 c04241 = new AnonymousClass11.C04241(i2);
                        c04241.$operatorNameView = mutableStateFlow;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine.collect(c04241, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$13, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass13 extends SuspendLambda implements Function2 {
                final /* synthetic */ Clock $centerClock;
                final /* synthetic */ MutableStateFlow $clockState;
                final /* synthetic */ Clock $leftClock;
                final /* synthetic */ Clock $rightClock;
                int label;
                final /* synthetic */ HomeStatusBarViewBinderImpl this$0;

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$13$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C04261 implements FlowCollector {
                    public /* synthetic */ Clock $centerClock;
                    public /* synthetic */ Clock $leftClock;
                    public /* synthetic */ Clock $rightClock;
                    public /* synthetic */ HomeStatusBarViewBinderImpl this$0;

                    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                        /*
                            r8 = this;
                            com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$ClockState r9 = (com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl.ClockState) r9
                            com.android.systemui.statusbar.policy.Clock r10 = r8.$rightClock
                            com.android.systemui.statusbar.policy.Clock r0 = r8.$centerClock
                            com.android.systemui.statusbar.policy.Clock r1 = r8.$leftClock
                            int r2 = r9.position
                            r3 = 2
                            r4 = 1
                            if (r2 != r3) goto L14
                            boolean r3 = r9.hideForHun
                            if (r3 == 0) goto L14
                            r3 = r4
                            goto L15
                        L14:
                            r3 = 0
                        L15:
                            com.android.systemui.statusbar.pipeline.shared.ui.model.VisibilityModel r5 = r9.visibilityModel
                            int r6 = r5.visibility
                            r7 = 8
                            if (r6 != 0) goto L28
                            if (r3 != 0) goto L28
                            boolean r3 = r9.autoHide
                            if (r3 != 0) goto L28
                            boolean r9 = r9.denyListed
                            if (r9 != 0) goto L28
                            goto L2f
                        L28:
                            boolean r9 = r5.shouldAnimateChange
                            com.android.systemui.statusbar.pipeline.shared.ui.model.VisibilityModel r5 = new com.android.systemui.statusbar.pipeline.shared.ui.model.VisibilityModel
                            r5.<init>(r7, r9)
                        L2f:
                            if (r2 == 0) goto L3a
                            if (r2 == r4) goto L35
                        L33:
                            r9 = r1
                            goto L3e
                        L35:
                            if (r0 != 0) goto L38
                            goto L33
                        L38:
                            r9 = r0
                            goto L3e
                        L3a:
                            if (r10 != 0) goto L3d
                            goto L33
                        L3d:
                            r9 = r10
                        L3e:
                            r1.setVisibility(r7)
                            r0.setVisibility(r7)
                            r10.setVisibility(r7)
                            com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl r8 = r8.this$0
                            r8.getClass()
                            com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl.adjustVisibility(r9, r5)
                            kotlin.Unit r8 = kotlin.Unit.INSTANCE
                            return r8
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl.AnonymousClass1.C04231.AnonymousClass13.C04261.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass13(MutableStateFlow mutableStateFlow, Clock clock, Clock clock2, Clock clock3, HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl, Continuation continuation) {
                    super(2, continuation);
                    this.$clockState = mutableStateFlow;
                    this.$centerClock = clock;
                    this.$leftClock = clock2;
                    this.$rightClock = clock3;
                    this.this$0 = homeStatusBarViewBinderImpl;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass13(this.$clockState, this.$centerClock, this.$leftClock, this.$rightClock, this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((AnonymousClass13) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        MutableStateFlow mutableStateFlow = this.$clockState;
                        Clock clock = this.$centerClock;
                        Clock clock2 = this.$leftClock;
                        Clock clock3 = this.$rightClock;
                        HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl = this.this$0;
                        C04261 c04261 = new C04261();
                        c04261.$centerClock = clock;
                        c04261.$leftClock = clock2;
                        c04261.$rightClock = clock3;
                        c04261.this$0 = homeStatusBarViewBinderImpl;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (mutableStateFlow.collect(c04261, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$14, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass14 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $notificationIconsArea;
                final /* synthetic */ HomeStatusBarViewModel $viewModel;
                int label;
                final /* synthetic */ HomeStatusBarViewBinderImpl this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass14(HomeStatusBarViewModel homeStatusBarViewModel, HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl, View view, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = homeStatusBarViewModel;
                    this.this$0 = homeStatusBarViewBinderImpl;
                    this.$notificationIconsArea = view;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass14(this.$viewModel, this.this$0, this.$notificationIconsArea, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass14) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flow = ((HomeStatusBarViewModelImpl) this.$viewModel).isNotificationIconContainerVisible;
                        HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl = this.this$0;
                        View view = this.$notificationIconsArea;
                        AnonymousClass5.C04281 c04281 = new AnonymousClass5.C04281(i2);
                        c04281.this$0 = homeStatusBarViewBinderImpl;
                        c04281.$lightsOutView = view;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flow.collect(c04281, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$15, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass15 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $networkTrafficCenterView;
                final /* synthetic */ View $networkTrafficStartView;
                final /* synthetic */ Function1 $systemEventChipAnimateIn;
                final /* synthetic */ Function1 $systemEventChipAnimateOut;
                final /* synthetic */ View $systemInfoView;
                final /* synthetic */ HomeStatusBarViewModel $viewModel;
                int label;
                final /* synthetic */ HomeStatusBarViewBinderImpl this$0;

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$15$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C04271 implements FlowCollector {
                    public /* synthetic */ View $networkTrafficCenterView;
                    public /* synthetic */ View $networkTrafficStartView;
                    public /* synthetic */ Function1 $systemEventChipAnimateIn;
                    public /* synthetic */ Function1 $systemEventChipAnimateOut;
                    public /* synthetic */ View $systemInfoView;
                    public /* synthetic */ HomeStatusBarViewBinderImpl this$0;

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        SystemInfoCombinedVisibilityModel systemInfoCombinedVisibilityModel = (SystemInfoCombinedVisibilityModel) obj;
                        Function1 function1 = this.$systemEventChipAnimateIn;
                        Function1 function12 = this.$systemEventChipAnimateOut;
                        VisibilityModel visibilityModel = systemInfoCombinedVisibilityModel.baseVisibility;
                        SystemEventAnimationState systemEventAnimationState = systemInfoCombinedVisibilityModel.animationState;
                        this.this$0.getClass();
                        int iOrdinal = systemEventAnimationState.ordinal();
                        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
                            View view = this.$networkTrafficCenterView;
                            int i = visibilityModel.visibility;
                            view.setVisibility(i);
                            this.$networkTrafficStartView.setVisibility(i);
                            this.$systemInfoView.setVisibility(i);
                            int iOrdinal2 = systemEventAnimationState.ordinal();
                            if (iOrdinal2 == 2) {
                                if (function1 != null) {
                                    View view2 = this.$networkTrafficCenterView;
                                    view2.getClass();
                                    function1.invoke(view2);
                                }
                                if (function1 != null) {
                                    View view3 = this.$networkTrafficStartView;
                                    view3.getClass();
                                    function1.invoke(view3);
                                }
                                if (function1 != null) {
                                    function1.invoke(this.$systemInfoView);
                                }
                            } else if (iOrdinal2 == 4) {
                                if (function12 != null) {
                                    View view4 = this.$networkTrafficCenterView;
                                    view4.getClass();
                                    function12.invoke(view4);
                                }
                                if (function12 != null) {
                                    View view5 = this.$networkTrafficStartView;
                                    view5.getClass();
                                    function12.invoke(view5);
                                }
                                if (function12 != null) {
                                    function12.invoke(this.$systemInfoView);
                                }
                            }
                        } else {
                            View view6 = this.$networkTrafficCenterView;
                            view6.getClass();
                            HomeStatusBarViewBinderImpl.adjustVisibility(view6, visibilityModel);
                            View view7 = this.$networkTrafficStartView;
                            view7.getClass();
                            HomeStatusBarViewBinderImpl.adjustVisibility(view7, visibilityModel);
                            HomeStatusBarViewBinderImpl.adjustVisibility(this.$systemInfoView, visibilityModel);
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass15(HomeStatusBarViewModel homeStatusBarViewModel, HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl, View view, View view2, View view3, Function1 function1, Function1 function12, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = homeStatusBarViewModel;
                    this.this$0 = homeStatusBarViewBinderImpl;
                    this.$networkTrafficCenterView = view;
                    this.$networkTrafficStartView = view2;
                    this.$systemInfoView = view3;
                    this.$systemEventChipAnimateIn = function1;
                    this.$systemEventChipAnimateOut = function12;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass15(this.$viewModel, this.this$0, this.$networkTrafficCenterView, this.$networkTrafficStartView, this.$systemInfoView, this.$systemEventChipAnimateIn, this.$systemEventChipAnimateOut, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((AnonymousClass15) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = ((HomeStatusBarViewModelImpl) this.$viewModel).systemInfoCombinedVis;
                        HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl = this.this$0;
                        View view = this.$networkTrafficCenterView;
                        View view2 = this.$networkTrafficStartView;
                        View view3 = this.$systemInfoView;
                        Function1 function1 = this.$systemEventChipAnimateIn;
                        Function1 function12 = this.$systemEventChipAnimateOut;
                        C04271 c04271 = new C04271();
                        c04271.this$0 = homeStatusBarViewBinderImpl;
                        c04271.$networkTrafficCenterView = view;
                        c04271.$networkTrafficStartView = view2;
                        c04271.$systemInfoView = view3;
                        c04271.$systemEventChipAnimateIn = function1;
                        c04271.$systemEventChipAnimateOut = function12;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(c04271, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                }
            }

            /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$5, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass5 extends SuspendLambda implements Function2 {
                final /* synthetic */ View $lightsOutView;
                final /* synthetic */ HomeStatusBarViewModel $viewModel;
                int label;
                final /* synthetic */ HomeStatusBarViewBinderImpl this$0;

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$5$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C04281 implements FlowCollector {
                    public /* synthetic */ View $lightsOutView;
                    public final /* synthetic */ int $r8$classId;
                    public /* synthetic */ HomeStatusBarViewBinderImpl this$0;

                    public /* synthetic */ C04281(int i) {
                        this.$r8$classId = i;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        switch (this.$r8$classId) {
                            case 0:
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl = this.this$0;
                                final View view = this.$lightsOutView;
                                homeStatusBarViewBinderImpl.getClass();
                                view.animate().cancel();
                                final float f = zBooleanValue ? 1.0f : 0.0f;
                                long j = zBooleanValue ? 750L : 250L;
                                final int i = zBooleanValue ? 0 : 8;
                                if (zBooleanValue) {
                                    view.setAlpha(0.0f);
                                    view.setVisibility(0);
                                }
                                view.animate().alpha(f).setDuration(j).setListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$animateLightsOutView$1
                                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                    public final void onAnimationEnd(Animator animator) {
                                        view.setAlpha(f);
                                        view.setVisibility(i);
                                        view.animate().setListener(null);
                                    }
                                }).start();
                                break;
                            default:
                                HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl2 = this.this$0;
                                View view2 = this.$lightsOutView;
                                homeStatusBarViewBinderImpl2.getClass();
                                HomeStatusBarViewBinderImpl.adjustVisibility(view2, (VisibilityModel) obj);
                                break;
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(HomeStatusBarViewModel homeStatusBarViewModel, HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl, View view, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = homeStatusBarViewModel;
                    this.this$0 = homeStatusBarViewBinderImpl;
                    this.$lightsOutView = view;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass5(this.$viewModel, this.this$0, this.$lightsOutView, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow flow = ((HomeStatusBarViewModelImpl) this.$viewModel).areNotificationsLightsOut;
                        HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl = this.this$0;
                        View view = this.$lightsOutView;
                        C04281 c04281 = new C04281(0);
                        c04281.this$0 = homeStatusBarViewBinderImpl;
                        c04281.$lightsOutView = view;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (flow.collect(c04281, this) == coroutineSingletons) {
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

            /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$6, reason: invalid class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            final class AnonymousClass6 extends SuspendLambda implements Function2 {
                final /* synthetic */ HomeStatusBarViewModel $viewModel;
                int label;

                /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$6$1, reason: invalid class name and collision with other inner class name */
                /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
                public final class C04291 implements FlowCollector {
                    public static final C04291 INSTANCE = new C04291();

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        MediaProjectionStopDialogModel mediaProjectionStopDialogModel = (MediaProjectionStopDialogModel) obj;
                        if (mediaProjectionStopDialogModel instanceof MediaProjectionStopDialogModel.Shown) {
                            MediaProjectionStopDialogModel.Shown shown = (MediaProjectionStopDialogModel.Shown) mediaProjectionStopDialogModel;
                            SystemUIDialog systemUIDialogCreateDialog = shown.dialogDelegate.createDialog();
                            systemUIDialogCreateDialog.setCanceledOnTouchOutside(false);
                            MediaProjectionStopDialogModel$Shown$createAndShowDialog$1 mediaProjectionStopDialogModel$Shown$createAndShowDialog$1 = new MediaProjectionStopDialogModel$Shown$createAndShowDialog$1();
                            mediaProjectionStopDialogModel$Shown$createAndShowDialog$1.this$0 = shown;
                            VarHandle.storeStoreFence();
                            systemUIDialogCreateDialog.setOnCancelListener(mediaProjectionStopDialogModel$Shown$createAndShowDialog$1);
                            MediaProjectionStopDialogModel$Shown$createAndShowDialog$2 mediaProjectionStopDialogModel$Shown$createAndShowDialog$2 = new MediaProjectionStopDialogModel$Shown$createAndShowDialog$2();
                            mediaProjectionStopDialogModel$Shown$createAndShowDialog$2.this$0 = shown;
                            VarHandle.storeStoreFence();
                            systemUIDialogCreateDialog.setOnDismissListener(mediaProjectionStopDialogModel$Shown$createAndShowDialog$2);
                            systemUIDialogCreateDialog.show();
                        }
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass6(HomeStatusBarViewModel homeStatusBarViewModel, Continuation continuation) {
                    super(2, continuation);
                    this.$viewModel = homeStatusBarViewModel;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass6(this.$viewModel, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                    return CoroutineSingletons.COROUTINE_SUSPENDED;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReadonlyStateFlow readonlyStateFlow = ((HomeStatusBarViewModelImpl) this.$viewModel).mediaProjectionStopDialogDueToCallEndedState;
                        this.label = 1;
                        if (readonlyStateFlow.$$delegate_0.collect(C04291.INSTANCE, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    throw new KotlinNothingValueException();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04231(View view, HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl, int i, StatusBarVisibilityChangeListener statusBarVisibilityChangeListener, View view2, HomeStatusBarViewModel homeStatusBarViewModel, LifecycleOwner lifecycleOwner, Clock clock, Clock clock2, Clock clock3, View view3, View view4, View view5, View view6, Function1 function1, Function1 function12, Continuation continuation) {
                super(2, continuation);
                this.$view = view;
                this.this$0 = homeStatusBarViewBinderImpl;
                this.$displayId = i;
                this.$listener = statusBarVisibilityChangeListener;
                this.$primaryChipView = view2;
                this.$viewModel = homeStatusBarViewModel;
                this.$$this$repeatWhenAttached = lifecycleOwner;
                this.$centerClock = clock;
                this.$leftClock = clock2;
                this.$rightClock = clock3;
                this.$notificationIconsArea = view3;
                this.$networkTrafficCenterView = view4;
                this.$networkTrafficStartView = view5;
                this.$systemInfoView = view6;
                this.$systemEventChipAnimateIn = function1;
                this.$systemEventChipAnimateOut = function12;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C04231 c04231 = new C04231(this.$view, this.this$0, this.$displayId, this.$listener, this.$primaryChipView, this.$viewModel, this.$$this$repeatWhenAttached, this.$centerClock, this.$leftClock, this.$rightClock, this.$notificationIconsArea, this.$networkTrafficCenterView, this.$networkTrafficStartView, this.$systemInfoView, this.$systemEventChipAnimateIn, this.$systemEventChipAnimateOut, continuation);
                c04231.L$0 = obj;
                return c04231;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                C04231 c04231 = (C04231) create((CoroutineScope) obj, (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                c04231.invokeSuspend(unit);
                return unit;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v2, types: [android.database.ContentObserver, com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$contentObserver$1] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                final Context context = this.$view.getContext();
                HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl = this.this$0;
                ContentResolver contentResolver = context.getContentResolver();
                homeStatusBarViewBinderImpl.getClass();
                final StateFlowImpl stateFlowImplMutableStateFlow = StateFlowKt.MutableStateFlow(new ClockState(false, false, false, LineageSettings.System.getIntForUser(contentResolver, "status_bar_clock", 2, -2), new VisibilityModel(8, true)));
                Uri uri = LineageSettings.System.CONTENT_URI;
                final Uri uriFor = Settings.NameValueTable.getUriFor(uri, "status_bar_clock_auto_hide");
                final Uri uriFor2 = Settings.Secure.getUriFor("icon_blacklist");
                final Uri uriFor3 = Settings.NameValueTable.getUriFor(uri, "status_bar_clock");
                HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl2 = this.this$0;
                final HomeStatusBarViewBinderImpl$bind$1$1$taskStackListener$1 homeStatusBarViewBinderImpl$bind$1$1$taskStackListener$1 = new HomeStatusBarViewBinderImpl$bind$1$1$taskStackListener$1();
                homeStatusBarViewBinderImpl$bind$1$1$taskStackListener$1.this$0 = homeStatusBarViewBinderImpl2;
                homeStatusBarViewBinderImpl$bind$1$1$taskStackListener$1.$clockState = stateFlowImplMutableStateFlow;
                VarHandle.storeStoreFence();
                final Handler handler = new Handler(Looper.getMainLooper());
                final HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl3 = this.this$0;
                ?? r3 = new ContentObserver(handler) { // from class: com.android.systemui.statusbar.pipeline.shared.ui.binder.HomeStatusBarViewBinderImpl$bind$1$1$contentObserver$1
                    @Override // android.database.ContentObserver
                    public final void onChange(boolean z, Uri uri2) {
                        Object value;
                        HomeStatusBarViewBinderImpl.ClockState clockStateCopy$default;
                        ActivityManager.RunningTaskInfo runningTask;
                        Configuration configuration;
                        WindowConfiguration windowConfiguration;
                        StateFlowImpl stateFlowImpl = stateFlowImplMutableStateFlow;
                        Uri uri3 = uriFor;
                        HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl4 = homeStatusBarViewBinderImpl3;
                        Context context2 = context;
                        HomeStatusBarViewBinderImpl$bind$1$1$taskStackListener$1 homeStatusBarViewBinderImpl$bind$1$1$taskStackListener$12 = homeStatusBarViewBinderImpl$bind$1$1$taskStackListener$1;
                        Uri uri4 = uriFor2;
                        Uri uri5 = uriFor3;
                        do {
                            value = stateFlowImpl.getValue();
                            clockStateCopy$default = (HomeStatusBarViewBinderImpl.ClockState) value;
                            if (Intrinsics.areEqual(uri2, uri3)) {
                                ContentResolver contentResolver2 = context2.getContentResolver();
                                homeStatusBarViewBinderImpl4.getClass();
                                boolean z2 = LineageSettings.System.getIntForUser(contentResolver2, "status_bar_clock_auto_hide", 0, -2) != 0;
                                if (z2) {
                                    TaskStackChangeListeners.INSTANCE.registerTaskStackListener(homeStatusBarViewBinderImpl$bind$1$1$taskStackListener$12);
                                } else {
                                    TaskStackChangeListeners.INSTANCE.unregisterTaskStackListener(homeStatusBarViewBinderImpl$bind$1$1$taskStackListener$12);
                                }
                                clockStateCopy$default = HomeStatusBarViewBinderImpl.ClockState.copy$default(clockStateCopy$default, (!z2 || (runningTask = ActivityManagerWrapper.sInstance.getRunningTask()) == null || (configuration = runningTask.configuration) == null || (windowConfiguration = configuration.windowConfiguration) == null || windowConfiguration.getActivityType() != 2) ? false : true, false, false, 0, null, 30);
                            } else if (Intrinsics.areEqual(uri2, uri4)) {
                                clockStateCopy$default = HomeStatusBarViewBinderImpl.ClockState.copy$default(clockStateCopy$default, false, StatusBarIconController.getIconHideList(context2, Settings.Secure.getString(context2.getContentResolver(), "icon_blacklist")).contains("clock"), false, 0, null, 29);
                            } else if (Intrinsics.areEqual(uri2, uri5)) {
                                ContentResolver contentResolver3 = context2.getContentResolver();
                                homeStatusBarViewBinderImpl4.getClass();
                                clockStateCopy$default = HomeStatusBarViewBinderImpl.ClockState.copy$default(clockStateCopy$default, false, false, false, LineageSettings.System.getIntForUser(contentResolver3, "status_bar_clock", 2, -2), null, 23);
                            }
                        } while (!stateFlowImpl.compareAndSet(value, clockStateCopy$default));
                    }
                };
                for (Uri uri2 : Arrays.asList(uriFor, uriFor2, uriFor3)) {
                    context.getContentResolver().registerContentObserver(uri2, false, r3, -1);
                    r3.onChange(false, uri2);
                }
                Job job = (Job) coroutineScope.getCoroutineContext().get(Job.Key.$$INSTANCE);
                if (job != null) {
                    HomeStatusBarViewBinderImpl$bind$1$1$$ExternalSyntheticLambda0 homeStatusBarViewBinderImpl$bind$1$1$$ExternalSyntheticLambda0 = new HomeStatusBarViewBinderImpl$bind$1$1$$ExternalSyntheticLambda0();
                    homeStatusBarViewBinderImpl$bind$1$1$$ExternalSyntheticLambda0.f$1 = context;
                    homeStatusBarViewBinderImpl$bind$1$1$$ExternalSyntheticLambda0.f$2 = r3;
                    homeStatusBarViewBinderImpl$bind$1$1$$ExternalSyntheticLambda0.f$3 = homeStatusBarViewBinderImpl$bind$1$1$taskStackListener$1;
                    VarHandle.storeStoreFence();
                    job.invokeOnCompletion(homeStatusBarViewBinderImpl$bind$1$1$$ExternalSyntheticLambda0);
                }
                if (StatusBarConnectedDisplays.FLAG.isTrue()) {
                    BuildersKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.$$this$repeatWhenAttached), null, null, new HomeStatusBarViewBinderImpl$bind$1$1$iconViewStore$1$1(this.this$0.viewStoreFactory.create(this.$displayId), null), 3);
                }
                StatusBarVisibilityChangeListener statusBarVisibilityChangeListener = this.$listener;
                if (statusBarVisibilityChangeListener != null) {
                    BuildersKt.launch$default(coroutineScope, null, null, new HomeStatusBarViewBinderImpl$bind$1$1$3$1(this.$viewModel, statusBarVisibilityChangeListener, null), 3);
                }
                StatusBarVisibilityChangeListener statusBarVisibilityChangeListener2 = this.$listener;
                if (statusBarVisibilityChangeListener2 != null) {
                    BuildersKt.launch$default(coroutineScope, null, null, new HomeStatusBarViewBinderImpl$bind$1$1$4$1(this.$viewModel, statusBarVisibilityChangeListener2, null), 3);
                }
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(this.$viewModel, this.this$0, this.$view.requireViewById(R.id.notification_lights_out), null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(this.$viewModel, null), 3);
                View viewRequireViewById = this.$view.requireViewById(R.id.operator_name_frame);
                viewRequireViewById.setVisibility(8);
                HomeStatusBarViewModelImpl homeStatusBarViewModelImpl = (HomeStatusBarViewModelImpl) this.$viewModel;
                RepeatWhenAttachedKt.repeatWhenAttached$default(viewRequireViewById, null, new StatusBarOperatorNameViewBinder$bind$1(viewRequireViewById, homeStatusBarViewModelImpl.operatorNameViewModel, homeStatusBarViewModelImpl.areaTint, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass11(this.$viewModel, viewRequireViewById, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass12(this.$viewModel, stateFlowImplMutableStateFlow, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass13(stateFlowImplMutableStateFlow, this.$centerClock, this.$leftClock, this.$rightClock, this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass14(this.$viewModel, this.this$0, this.$notificationIconsArea, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass15(this.$viewModel, this.this$0, this.$networkTrafficCenterView, this.$networkTrafficStartView, this.$systemInfoView, this.$systemEventChipAnimateIn, this.$systemEventChipAnimateOut, null), 3);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, HomeStatusBarViewBinderImpl homeStatusBarViewBinderImpl, int i, StatusBarVisibilityChangeListener statusBarVisibilityChangeListener, View view2, HomeStatusBarViewModel homeStatusBarViewModel, Clock clock, Clock clock2, Clock clock3, View view3, View view4, View view5, View view6, Function1 function1, Function1 function12, Continuation continuation) {
            super(3, continuation);
            this.$view = view;
            this.this$0 = homeStatusBarViewBinderImpl;
            this.$displayId = i;
            this.$listener = statusBarVisibilityChangeListener;
            this.$primaryChipView = view2;
            this.$viewModel = homeStatusBarViewModel;
            this.$centerClock = clock;
            this.$leftClock = clock2;
            this.$rightClock = clock3;
            this.$notificationIconsArea = view3;
            this.$networkTrafficCenterView = view4;
            this.$networkTrafficStartView = view5;
            this.$systemInfoView = view6;
            this.$systemEventChipAnimateIn = function1;
            this.$systemEventChipAnimateOut = function12;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$view, this.this$0, this.$displayId, this.$listener, this.$primaryChipView, this.$viewModel, this.$centerClock, this.$leftClock, this.$rightClock, this.$notificationIconsArea, this.$networkTrafficCenterView, this.$networkTrafficStartView, this.$systemInfoView, this.$systemEventChipAnimateIn, this.$systemEventChipAnimateOut, (Continuation) obj3);
            anonymousClass1.L$0 = (LifecycleOwner) obj;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            LifecycleOwner lifecycleOwner = (LifecycleOwner) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C04231 c04231 = new C04231(this.$view, this.this$0, this.$displayId, this.$listener, this.$primaryChipView, this.$viewModel, lifecycleOwner, this.$centerClock, this.$leftClock, this.$rightClock, this.$notificationIconsArea, this.$networkTrafficCenterView, this.$networkTrafficStartView, this.$systemInfoView, this.$systemEventChipAnimateIn, this.$systemEventChipAnimateOut, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c04231, this) == coroutineSingletons) {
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

    public static void adjustVisibility(View view, VisibilityModel visibilityModel) {
        int i = visibilityModel.visibility;
        boolean z = visibilityModel.shouldAnimateChange;
        if (i == 0) {
            view.animate().cancel();
            if (view.getVisibility() != 0 || view.getAlpha() < 1.0f) {
                view.setVisibility(0);
                if (z) {
                    view.animate().alpha(1.0f).setDuration(320L).setInterpolator(Interpolators.ALPHA_IN).setStartDelay(50L).withEndAction(null);
                    return;
                } else {
                    view.setAlpha(1.0f);
                    return;
                }
            }
            return;
        }
        view.animate().cancel();
        if (view.getVisibility() == 4 && i == 4) {
            return;
        }
        if (view.getVisibility() == 8 && i == 8) {
            return;
        }
        boolean z2 = view.getVisibility() == 4 || view.getVisibility() == 8;
        if (!z || z2) {
            view.setAlpha(0.0f);
            view.setVisibility(i);
            return;
        }
        ViewPropertyAnimator interpolator = view.animate().alpha(0.0f).setDuration(160L).setStartDelay(0L).setInterpolator(Interpolators.ALPHA_OUT);
        HomeStatusBarViewBinderImpl$hide$1 homeStatusBarViewBinderImpl$hide$1 = new HomeStatusBarViewBinderImpl$hide$1();
        homeStatusBarViewBinderImpl$hide$1.$this_hide = view;
        homeStatusBarViewBinderImpl$hide$1.$state = i;
        VarHandle.storeStoreFence();
        interpolator.withEndAction(homeStatusBarViewBinderImpl$hide$1);
    }

    public static void hideInitially(View view, int i) {
        if (view.getVisibility() == 4 || view.getVisibility() == 8) {
            return;
        }
        view.setAlpha(0.0f);
        view.setVisibility(i);
    }

    public final void bind(int i, View view, HomeStatusBarViewModel homeStatusBarViewModel, Function1 function1, Function1 function12, CollapsedStatusBarFragment.AnonymousClass5 anonymousClass5) {
        View viewRequireViewById = view.requireViewById(R.id.ongoing_activity_chip_primary);
        View viewRequireViewById2 = view.requireViewById(R.id.status_bar_end_side_content);
        Clock clock = (Clock) view.requireViewById(R.id.clock);
        Clock clock2 = (Clock) view.findViewById(R.id.clock_center);
        Clock clock3 = (Clock) view.findViewById(R.id.clock_right);
        View viewFindViewById = view.findViewById(R.id.network_traffic_holder_center);
        View viewFindViewById2 = view.findViewById(R.id.network_traffic_holder_start);
        View viewRequireViewById3 = view.requireViewById(R.id.notificationIcons);
        hideInitially(viewRequireViewById, 8);
        hideInitially(viewRequireViewById2, 4);
        hideInitially(clock, 8);
        hideInitially(clock2, 8);
        hideInitially(clock3, 8);
        hideInitially(viewRequireViewById3, 4);
        RepeatWhenAttachedKt.repeatWhenAttached$default(view, null, new AnonymousClass1(view, this, i, anonymousClass5, viewRequireViewById, homeStatusBarViewModel, clock2, clock, clock3, viewRequireViewById3, viewFindViewById, viewFindViewById2, viewRequireViewById2, function1, function12, null), 3);
    }
}
