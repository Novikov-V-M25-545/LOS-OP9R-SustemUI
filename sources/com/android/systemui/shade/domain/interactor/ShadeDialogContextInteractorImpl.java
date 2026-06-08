package com.android.systemui.shade.domain.interactor;

import android.content.Context;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import android.window.DesktopExperienceFlags;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.data.repository.DisplayWindowPropertiesRepositoryImpl;
import com.android.systemui.display.shared.model.DisplayWindowProperties;
import com.android.systemui.shade.data.repository.ShadeDisplaysRepositoryImpl;
import com.android.systemui.shade.shared.flag.ShadeWindowGoesAround;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlowImpl;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeDialogContextInteractorImpl implements CoreStartable {
    public final CoroutineScope bgScope;
    public final Context defaultContext;
    public final Provider displayWindowPropertyRepository;
    public final Provider shadeDisplaysRepository;

    /* JADX INFO: renamed from: com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractorImpl$start$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            /* synthetic */ int I$0;
            int label;
            final /* synthetic */ ShadeDialogContextInteractorImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(ShadeDialogContextInteractorImpl shadeDialogContextInteractorImpl, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shadeDialogContextInteractorImpl;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.I$0 = ((Number) obj).intValue();
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                AnonymousClass2 anonymousClass2 = (AnonymousClass2) create(Integer.valueOf(((Number) obj).intValue()), (Continuation) obj2);
                Unit unit = Unit.INSTANCE;
                anonymousClass2.invokeSuspend(unit);
                return unit;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int i = this.I$0;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.getContextOrDefault(i);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ShadeDialogContextInteractorImpl.this.new AnonymousClass1(continuation);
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
                StateFlowImpl stateFlowImpl = ((ShadeDisplaysRepositoryImpl) ShadeDialogContextInteractorImpl.this.shadeDisplaysRepository.get()).displayId;
                ShadeDialogContextInteractorImpl$start$1$invokeSuspend$$inlined$filter$1 shadeDialogContextInteractorImpl$start$1$invokeSuspend$$inlined$filter$1 = new ShadeDialogContextInteractorImpl$start$1$invokeSuspend$$inlined$filter$1();
                shadeDialogContextInteractorImpl$start$1$invokeSuspend$$inlined$filter$1.$this_unsafeTransform$inlined = stateFlowImpl;
                VarHandle.storeStoreFence();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(ShadeDialogContextInteractorImpl.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(shadeDialogContextInteractorImpl$start$1$invokeSuspend$$inlined$filter$1, anonymousClass2, this) == coroutineSingletons) {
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

    public ShadeDialogContextInteractorImpl(Context context, dagger.internal.Provider provider, dagger.internal.Provider provider2, CoroutineScope coroutineScope) {
        this.defaultContext = context;
        this.displayWindowPropertyRepository = provider;
        this.shadeDisplaysRepository = provider2;
        this.bgScope = coroutineScope;
    }

    public final Context getContext() {
        DesktopExperienceFlags.DesktopExperienceFlag desktopExperienceFlag = ShadeWindowGoesAround.FLAG;
        if (desktopExperienceFlag.isTrue()) {
            return getContextOrDefault(!desktopExperienceFlag.isTrue() ? 0 : ((Number) ((ShadeDisplaysRepositoryImpl) this.shadeDisplaysRepository.get()).displayId.getValue()).intValue());
        }
        return this.defaultContext;
    }

    public final Context getContextOrDefault(int i) {
        String str;
        Context context;
        try {
            if (Trace.isTagEnabled(4096L)) {
                str = "Getting dialog context for displayId=" + i;
            } else {
                str = null;
            }
            boolean z = str != null;
            if (z) {
                str.getClass();
                Trace.traceBegin(4096L, str);
            }
            try {
                DisplayWindowProperties displayWindowProperties = ((DisplayWindowPropertiesRepositoryImpl) this.displayWindowPropertyRepository.get()).get(i, 2017);
                if (displayWindowProperties == null) {
                    Log.e("ShadeDialogContextRepo", "DisplayWindowPropertiesRepository returned null for display " + i + ". Returning default one");
                    context = this.defaultContext;
                } else {
                    context = displayWindowProperties.context;
                }
                if (z) {
                    Trace.traceEnd(4096L);
                }
                return context;
            } catch (Throwable th) {
                if (z) {
                    Trace.traceEnd(4096L);
                }
                throw th;
            }
        } catch (Exception e) {
            Log.e("ShadeDialogContextRepo", "Couldn't get dialog context for displayId=" + i + ". Returning default one", e);
            return this.defaultContext;
        }
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        boolean zIsTrue = ShadeWindowGoesAround.FLAG.isTrue();
        if (!zIsTrue) {
            if (Log.isLoggable("RefactorFlagAssert", 7)) {
                Log.wtf("RefactorFlagAssert", "New code path expects com.android.systemui.shade_window_goes_around to be enabled.", Build.isDebuggable() ? new IllegalStateException("New code path expects com.android.systemui.shade_window_goes_around to be enabled.") : null);
            } else if (Log.isLoggable("RefactorFlag", 5)) {
                Log.w("RefactorFlag", "New code path expects com.android.systemui.shade_window_goes_around to be enabled.");
            }
        }
        if (zIsTrue) {
            CoroutineTracingKt.launchTraced$default(this.bgScope, "ShadeDialogContextRepo", null, null, new AnonymousClass1(null), 6);
        }
    }
}
