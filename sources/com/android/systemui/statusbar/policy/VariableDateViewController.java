package com.android.systemui.statusbar.policy;

import android.content.IntentFilter;
import android.icu.text.DateFormat;
import android.os.Handler;
import android.os.HandlerExecutor;
import android.os.UserHandle;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.shade.ShadeLogger;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.util.ViewController;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.impl.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.Date;
import kotlin.Function;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class VariableDateViewController extends ViewController {
    public BroadcastDispatcher broadcastDispatcher;
    public Date currentTime;
    public DateFormat dateFormat;
    public String datePattern;
    public VariableDateViewController$intentReceiver$1 intentReceiver;
    public boolean isQsExpanded;
    public String lastText;
    public int lastWidth;
    public VariableDateViewController$onMeasureListener$1 onMeasureListener;
    public ShadeInteractor shadeInteractor;
    public ShadeLogger shadeLogger;
    public SystemClock systemClock;
    public Handler timeTickHandler;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class Factory {
        public BroadcastDispatcher broadcastDispatcher;
        public Handler handler;
        public ShadeInteractor shadeInteractor;
        public ShadeLogger shadeLogger;
        public SystemClock systemClock;
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.VariableDateViewController$onViewAttached$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.VariableDateViewController$onViewAttached$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class C04531 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ VariableDateViewController this$0;

            /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.VariableDateViewController$onViewAttached$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
            public final /* synthetic */ class C04541 implements FlowCollector, FunctionAdapter {
                public /* synthetic */ VariableDateViewController $tmp0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    float fFloatValue = ((Number) obj).floatValue();
                    VariableDateViewController variableDateViewController = this.$tmp0;
                    variableDateViewController.getClass();
                    boolean z = ((double) fFloatValue) > 0.5d;
                    if (z != variableDateViewController.isQsExpanded) {
                        variableDateViewController.isQsExpanded = z;
                        VariableDateViewController$$ExternalSyntheticLambda0 variableDateViewController$$ExternalSyntheticLambda0 = new VariableDateViewController$$ExternalSyntheticLambda0();
                        variableDateViewController$$ExternalSyntheticLambda0.f$0 = variableDateViewController;
                        VarHandle.storeStoreFence();
                        variableDateViewController.post(variableDateViewController$$ExternalSyntheticLambda0);
                    }
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    return Unit.INSTANCE;
                }

                public final boolean equals(Object obj) {
                    if ((obj instanceof FlowCollector) && (obj instanceof FunctionAdapter)) {
                        return getFunctionDelegate().equals(((FunctionAdapter) obj).getFunctionDelegate());
                    }
                    return false;
                }

                @Override // kotlin.jvm.internal.FunctionAdapter
                public final Function getFunctionDelegate() {
                    return new AdaptedFunctionReference(2, this.$tmp0, VariableDateViewController.class, "onQsExpansionFractionChanged", "onQsExpansionFractionChanged(F)V", 4);
                }

                public final int hashCode() {
                    return getFunctionDelegate().hashCode();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C04531(VariableDateViewController variableDateViewController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = variableDateViewController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C04531(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((C04531) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                return CoroutineSingletons.COROUTINE_SUSPENDED;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow qsExpansion = ((ShadeInteractorImpl) this.this$0.shadeInteractor).baseShadeInteractor.getQsExpansion();
                    VariableDateViewController variableDateViewController = this.this$0;
                    C04541 c04541 = new C04541();
                    c04541.$tmp0 = variableDateViewController;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (qsExpansion.collect(c04541, this) == coroutineSingletons) {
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

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = VariableDateViewController.this.new AnonymousClass1((Continuation) obj3);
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
                Lifecycle.State state = Lifecycle.State.STARTED;
                C04531 c04531 = new C04531(VariableDateViewController.this, null);
                this.L$0 = null;
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, c04531, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.statusbar.policy.VariableDateViewController$onViewAttached$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0 {
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            VariableDateViewController.access$updateClock((VariableDateViewController) this.receiver);
            return Unit.INSTANCE;
        }
    }

    public static final void access$updateClock(VariableDateViewController variableDateViewController) {
        if (variableDateViewController.dateFormat == null) {
            variableDateViewController.dateFormat = VariableDateViewControllerKt.getFormatFromPattern(variableDateViewController.datePattern);
        }
        Date date = variableDateViewController.currentTime;
        ((SystemClockImpl) variableDateViewController.systemClock).getClass();
        date.setTime(System.currentTimeMillis());
        Date date2 = variableDateViewController.currentTime;
        DateFormat dateFormat = variableDateViewController.dateFormat;
        dateFormat.getClass();
        String textForFormat = VariableDateViewControllerKt.getTextForFormat(date2, dateFormat);
        if (Intrinsics.areEqual(textForFormat, variableDateViewController.lastText)) {
            return;
        }
        ((VariableDateView) variableDateViewController.mView).setText(textForFormat);
        variableDateViewController.lastText = textForFormat;
    }

    public final void changePattern(String str) {
        if (str.equals(this.datePattern) || Intrinsics.areEqual(this.datePattern, str)) {
            return;
        }
        this.datePattern = str;
        this.dateFormat = null;
        View view = this.mView;
        if (view == null || !view.isAttachedToWindow()) {
            return;
        }
        post(new VariableDateViewController$datePattern$1(0, this, VariableDateViewController.class, "updateClock", "updateClock()V", 0));
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewAttached() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.TIME_TICK");
        intentFilter.addAction("android.intent.action.TIME_SET");
        intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
        intentFilter.addAction("android.intent.action.LOCALE_CHANGED");
        BroadcastDispatcher.registerReceiver$default(this.broadcastDispatcher, this.intentReceiver, intentFilter, new HandlerExecutor(this.timeTickHandler), UserHandle.SYSTEM, 0, 48);
        RepeatWhenAttachedKt.repeatWhenAttached$default(this.mView, null, new AnonymousClass1(null), 3);
        post(new AnonymousClass2(0, this, VariableDateViewController.class, "updateClock", "updateClock()V", 0));
        ((VariableDateView) this.mView).onMeasureListener = this.onMeasureListener;
    }

    @Override // com.android.systemui.util.ViewController
    public final void onViewDetached() {
        this.dateFormat = null;
        ((VariableDateView) this.mView).onMeasureListener = null;
        this.broadcastDispatcher.unregisterReceiver(this.intentReceiver);
    }

    public final void post(Function0 function0) {
        Handler handler = ((VariableDateView) this.mView).getHandler();
        if (handler != null) {
            VariableDateViewControllerKt$sam$java_lang_Runnable$0 variableDateViewControllerKt$sam$java_lang_Runnable$0 = new VariableDateViewControllerKt$sam$java_lang_Runnable$0();
            variableDateViewControllerKt$sam$java_lang_Runnable$0.function = function0;
            VarHandle.storeStoreFence();
            handler.post(variableDateViewControllerKt$sam$java_lang_Runnable$0);
        }
    }
}
