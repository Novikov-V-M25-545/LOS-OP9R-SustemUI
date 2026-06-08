package com.android.systemui.shade;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Trace;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.app.tracing.TraceStateLogger;
import com.android.app.tracing.TrackGroupUtils;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.common.ui.data.repository.ConfigurationRepository;
import com.android.systemui.common.ui.data.repository.ConfigurationRepositoryImpl;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.LogMessageImpl;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import com.android.systemui.shade.shared.model.ShadeMode;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeStateTraceLogger implements CoreStartable {
    public final ConfigurationRepository configurationRepository;
    public final Context context;
    public final LogBuffer logBuffer;
    public final CoroutineScope scope;
    public final Lazy shadeDisplaysRepository;
    public final ShadeInteractor shadeInteractor;
    public final ShadeModeInteractorImpl shadeModeInteractor;

    /* JADX INFO: renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C03331 extends SuspendLambda implements Function2 {
            Object L$0;
            int label;
            final /* synthetic */ ShadeStateTraceLogger this$0;

            /* JADX INFO: renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C03341 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ TraceStateLogger $stateLogger;

                public /* synthetic */ C03341(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            this.$stateLogger.log(String.valueOf(((Boolean) obj).booleanValue()));
                            break;
                        default:
                            this.$stateLogger.log(((ShadeMode) obj).toString());
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03331(ShadeStateTraceLogger shadeStateTraceLogger, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeStateTraceLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C03331(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((C03331) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getClass();
                    TraceStateLogger traceStateLogger = new TraceStateLogger(14, TrackGroupUtils.trackGroup("shade", "isFullWidthShade"), false);
                    ReadonlyStateFlow readonlyStateFlow = this.this$0.shadeModeInteractor.isFullWidthShade;
                    C03341 c03341 = new C03341(0);
                    c03341.$stateLogger = traceStateLogger;
                    VarHandle.storeStoreFence();
                    this.L$0 = null;
                    this.label = 1;
                    if (readonlyStateFlow.$$delegate_0.collect(c03341, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            Object L$0;
            int label;
            final /* synthetic */ ShadeStateTraceLogger this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ShadeStateTraceLogger shadeStateTraceLogger, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeStateTraceLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.this$0.getClass();
                    TraceStateLogger traceStateLogger = new TraceStateLogger(14, TrackGroupUtils.trackGroup("shade", "shadeMode"), false);
                    ReadonlyStateFlow readonlyStateFlow = this.this$0.shadeModeInteractor.shadeMode;
                    C03331.C03341 c03341 = new C03331.C03341(i2);
                    c03341.$stateLogger = traceStateLogger;
                    VarHandle.storeStoreFence();
                    this.L$0 = null;
                    this.label = 1;
                    if (readonlyStateFlow.$$delegate_0.collect(c03341, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$3, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeStateTraceLogger this$0;

            /* JADX INFO: renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$3$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C03351 implements FlowCollector {
                public static final C03351 INSTANCE = new C03351(0);
                public static final C03351 INSTANCE$1 = new C03351(1);
                public final /* synthetic */ int $r8$classId;

                public /* synthetic */ C03351(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            Trace.traceCounter(4096L, TrackGroupUtils.trackGroup("shade", "shadeExpansion"), (int) (((Number) obj).floatValue() * 100));
                            break;
                        default:
                            Trace.traceCounter(4096L, TrackGroupUtils.trackGroup("shade", "displayId"), ((Number) obj).intValue());
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(ShadeStateTraceLogger shadeStateTraceLogger, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeStateTraceLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow shadeExpansion = ((ShadeInteractorImpl) this.this$0.shadeInteractor).baseShadeInteractor.getShadeExpansion();
                    C03351 c03351 = C03351.INSTANCE;
                    this.label = 1;
                    if (shadeExpansion.collect(c03351, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$4, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass4 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeStateTraceLogger this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(ShadeStateTraceLogger shadeStateTraceLogger, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeStateTraceLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass4(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
                StateFlowImpl stateFlowImpl = ((ShadeDisplaysRepositoryImpl) this.this$0.shadeDisplaysRepository.get()).displayId;
                AnonymousClass3.C03351 c03351 = AnonymousClass3.C03351.INSTANCE$1;
                this.label = 1;
                stateFlowImpl.collect(c03351, this);
                return coroutineSingletons;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$5, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass5 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeStateTraceLogger this$0;

            /* JADX INFO: renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$5$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final class C03361 implements FlowCollector {
                public final /* synthetic */ int $r8$classId;
                public /* synthetic */ ShadeStateTraceLogger this$0;

                public /* synthetic */ C03361(int i) {
                    this.$r8$classId = i;
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    switch (this.$r8$classId) {
                        case 0:
                            Configuration configuration = (Configuration) obj;
                            Trace.traceCounter(4096L, TrackGroupUtils.trackGroup("shade", "configurationChange#smallestScreenWidthDp"), configuration.smallestScreenWidthDp);
                            LogBuffer logBuffer = this.this$0.logBuffer;
                            final int i = 0;
                            LogMessage logMessageObtain = logBuffer.obtain("ShadeStateTraceLogger", LogLevel.DEBUG, new Function1() { // from class: com.android.systemui.shade.ShadeStateTraceLogger$start$1$5$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int int1;
                                    int int2;
                                    String str;
                                    String str2;
                                    LogMessage logMessage = (LogMessage) obj2;
                                    switch (i) {
                                        case 0:
                                            int1 = logMessage.getInt1();
                                            int2 = logMessage.getInt2();
                                            str = "New configuration change from Shade window. smallestScreenWidthDp: ";
                                            str2 = ", densityDpi: ";
                                            break;
                                        default:
                                            int1 = logMessage.getInt1();
                                            int2 = logMessage.getInt2();
                                            str = "New shadeHeaderHeight: ";
                                            str2 = ", displayId: ";
                                            break;
                                    }
                                    return TextFieldBuffer$$ExternalSyntheticOutline0.m(str, int1, int2, str2);
                                }
                            }, null);
                            LogMessageImpl logMessageImpl = (LogMessageImpl) logMessageObtain;
                            logMessageImpl.int1 = configuration.smallestScreenWidthDp;
                            logMessageImpl.int2 = configuration.densityDpi;
                            logBuffer.commit(logMessageObtain);
                            break;
                        default:
                            Pair pair = (Pair) obj;
                            int iIntValue = ((Number) pair.component1()).intValue();
                            int iIntValue2 = ((Number) pair.component2()).intValue();
                            Trace.traceCounter(4096L, TrackGroupUtils.trackGroup("shade", "shadeHeaderHeight"), iIntValue);
                            LogBuffer logBuffer2 = this.this$0.logBuffer;
                            final int i2 = 1;
                            LogMessage logMessageObtain2 = logBuffer2.obtain("ShadeStateTraceLogger", LogLevel.DEBUG, new Function1() { // from class: com.android.systemui.shade.ShadeStateTraceLogger$start$1$5$1$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int int1;
                                    int int2;
                                    String str;
                                    String str2;
                                    LogMessage logMessage = (LogMessage) obj2;
                                    switch (i2) {
                                        case 0:
                                            int1 = logMessage.getInt1();
                                            int2 = logMessage.getInt2();
                                            str = "New configuration change from Shade window. smallestScreenWidthDp: ";
                                            str2 = ", densityDpi: ";
                                            break;
                                        default:
                                            int1 = logMessage.getInt1();
                                            int2 = logMessage.getInt2();
                                            str = "New shadeHeaderHeight: ";
                                            str2 = ", displayId: ";
                                            break;
                                    }
                                    return TextFieldBuffer$$ExternalSyntheticOutline0.m(str, int1, int2, str2);
                                }
                            }, null);
                            LogMessageImpl logMessageImpl2 = (LogMessageImpl) logMessageObtain2;
                            logMessageImpl2.int1 = iIntValue;
                            logMessageImpl2.int1 = iIntValue2;
                            logBuffer2.commit(logMessageObtain2);
                            break;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(ShadeStateTraceLogger shadeStateTraceLogger, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeStateTraceLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass5(this.this$0, continuation);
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
                    ShadeStateTraceLogger shadeStateTraceLogger = this.this$0;
                    Flow flow = ((ConfigurationRepositoryImpl) shadeStateTraceLogger.configurationRepository).configurationValues;
                    C03361 c03361 = new C03361(0);
                    c03361.this$0 = shadeStateTraceLogger;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flow.collect(c03361, this) == coroutineSingletons) {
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

        /* JADX INFO: renamed from: com.android.systemui.shade.ShadeStateTraceLogger$start$1$6, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass6 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShadeStateTraceLogger this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(ShadeStateTraceLogger shadeStateTraceLogger, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeStateTraceLogger;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass6(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                int i2 = 1;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ShadeStateTraceLogger shadeStateTraceLogger = this.this$0;
                    Flow flow = ((ConfigurationRepositoryImpl) shadeStateTraceLogger.configurationRepository).onAnyConfigurationChange;
                    ShadeStateTraceLogger$start$1$6$invokeSuspend$$inlined$map$1 shadeStateTraceLogger$start$1$6$invokeSuspend$$inlined$map$1 = new ShadeStateTraceLogger$start$1$6$invokeSuspend$$inlined$map$1();
                    shadeStateTraceLogger$start$1$6$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = flow;
                    shadeStateTraceLogger$start$1$6$invokeSuspend$$inlined$map$1.this$0 = shadeStateTraceLogger;
                    VarHandle.storeStoreFence();
                    Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(shadeStateTraceLogger$start$1$6$invokeSuspend$$inlined$map$1);
                    ShadeStateTraceLogger shadeStateTraceLogger2 = this.this$0;
                    AnonymousClass5.C03361 c03361 = new AnonymousClass5.C03361(i2);
                    c03361.this$0 = shadeStateTraceLogger2;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (flowDistinctUntilChanged.collect(c03361, this) == coroutineSingletons) {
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

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = ShadeStateTraceLogger.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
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
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new C03331(ShadeStateTraceLogger.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(ShadeStateTraceLogger.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(ShadeStateTraceLogger.this, null), 3);
            if (ShadeWindowGoesAround.FLAG.isTrue()) {
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(ShadeStateTraceLogger.this, null), 3);
            }
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass5(ShadeStateTraceLogger.this, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass6(ShadeStateTraceLogger.this, null), 3);
            return Unit.INSTANCE;
        }
    }

    public ShadeStateTraceLogger(ShadeInteractor shadeInteractor, ShadeModeInteractorImpl shadeModeInteractorImpl, Lazy lazy, ConfigurationRepository configurationRepository, CoroutineScope coroutineScope, LogBuffer logBuffer, Context context) {
        this.shadeInteractor = shadeInteractor;
        this.shadeModeInteractor = shadeModeInteractorImpl;
        this.shadeDisplaysRepository = lazy;
        this.configurationRepository = configurationRepository;
        this.scope = coroutineScope;
        this.logBuffer = logBuffer;
        this.context = context;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, "ShadeStateTraceLogger", null, null, new AnonymousClass1(null), 6);
    }
}
