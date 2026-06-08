package com.android.systemui.statusbar.phone;

import com.android.app.displaylib.PerDisplayRepository;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.display.dagger.ReferenceSysUIDisplaySubcomponent;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.domain.interactor.ShadeInteractorImpl;
import com.android.systemui.statusbar.CommandQueue;
import com.android.systemui.statusbar.core.StatusBarConnectedDisplays;
import com.android.systemui.statusbar.window.StatusBarWindowStateController;
import com.android.systemui.statusbar.window.StatusBarWindowStateListener;
import com.android.systemui.util.concurrency.DelayableExecutor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class StatusBarHideIconsForBouncerManager implements Dumpable {
    public boolean bouncerShowing;
    public boolean bouncerWasShowingWhenHidden;
    public final CommandQueue commandQueue;
    public int displayId;
    public boolean hideIconsForBouncer;
    public boolean isOccluded;
    public final DelayableExecutor mainExecutor;
    public final PerDisplayRepository perDisplaySubcomponentRepository;
    public final ShadeInteractor shadeInteractor;
    public boolean statusBarWindowHidden;
    public StatusBarWindowStateController statusBarWindowStateController;
    public final AnonymousClass1 statusBarWindowStateListener;
    public boolean topAppHidesStatusBar;
    public boolean wereIconsJustHidden;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusBarHideIconsForBouncerManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements StatusBarWindowStateListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ StatusBarHideIconsForBouncerManager this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.systemui.statusbar.window.StatusBarWindowStateListener
        public final void onStatusBarWindowStateChanged(int i) {
            switch (this.$r8$classId) {
                case 0:
                    StatusBarHideIconsForBouncerManager statusBarHideIconsForBouncerManager = this.this$0;
                    statusBarHideIconsForBouncerManager.statusBarWindowHidden = i == 2;
                    statusBarHideIconsForBouncerManager.updateHideIconsForBouncer(false);
                    break;
                default:
                    StatusBarHideIconsForBouncerManager statusBarHideIconsForBouncerManager2 = this.this$0;
                    statusBarHideIconsForBouncerManager2.statusBarWindowHidden = i == 2;
                    statusBarHideIconsForBouncerManager2.updateHideIconsForBouncer(false);
                    break;
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusBarHideIconsForBouncerManager$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusBarHideIconsForBouncerManager$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class AnonymousClass1 implements FlowCollector {
            public /* synthetic */ StatusBarHideIconsForBouncerManager this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                ((Boolean) obj).booleanValue();
                this.this$0.updateHideIconsForBouncer(false);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StatusBarHideIconsForBouncerManager.this.new AnonymousClass2(continuation);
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
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsAnyExpanded = ((ShadeInteractorImpl) StatusBarHideIconsForBouncerManager.this.shadeInteractor).baseShadeInteractor.isAnyExpanded();
                StatusBarHideIconsForBouncerManager statusBarHideIconsForBouncerManager = StatusBarHideIconsForBouncerManager.this;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = statusBarHideIconsForBouncerManager;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsAnyExpanded.collect(anonymousClass1, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.statusbar.phone.StatusBarHideIconsForBouncerManager$updateHideIconsForBouncer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class RunnableC07951 implements Runnable {
        public /* synthetic */ StatusBarHideIconsForBouncerManager this$0;

        @Override // java.lang.Runnable
        public final void run() {
            StatusBarHideIconsForBouncerManager statusBarHideIconsForBouncerManager = this.this$0;
            statusBarHideIconsForBouncerManager.wereIconsJustHidden = false;
            statusBarHideIconsForBouncerManager.commandQueue.recomputeDisableFlags(statusBarHideIconsForBouncerManager.displayId, true);
        }
    }

    public StatusBarHideIconsForBouncerManager(CoroutineScope coroutineScope, CommandQueue commandQueue, DelayableExecutor delayableExecutor, PerDisplayRepository perDisplayRepository, ShadeInteractor shadeInteractor, DumpManager dumpManager) {
        this.commandQueue = commandQueue;
        this.mainExecutor = delayableExecutor;
        this.perDisplaySubcomponentRepository = perDisplayRepository;
        this.shadeInteractor = shadeInteractor;
        dumpManager.registerDumpable(this);
        if (!StatusBarConnectedDisplays.FLAG.isTrue()) {
            Object obj = perDisplayRepository.get(0);
            obj.getClass();
            StatusBarWindowStateController statusBarWindowStateController = ((ReferenceSysUIDisplaySubcomponent) obj).getStatusBarWindowStateController();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            statusBarWindowStateController.listeners.add(anonymousClass1);
        }
        CoroutineTracingKt.launchTraced$default(coroutineScope, null, null, null, new AnonymousClass2(null), 7);
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        this.statusBarWindowStateListener = anonymousClass12;
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("---- State variables set externally ----");
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "isShadeOrQsExpanded=", ((Boolean) ((ShadeInteractorImpl) this.shadeInteractor).baseShadeInteractor.isAnyExpanded().getValue()).booleanValue());
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "isOccluded=", this.isOccluded);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "bouncerShowing=", this.bouncerShowing);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "topAppHideStatusBar=", this.topAppHidesStatusBar);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "statusBarWindowHidden=", this.statusBarWindowHidden);
        printWriter.println("displayId=" + this.displayId);
        printWriter.println("---- State variables calculated internally ----");
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "hideIconsForBouncer=", this.hideIconsForBouncer);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "bouncerWasShowingWhenHidden=", this.bouncerWasShowingWhenHidden);
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "wereIconsJustHidden=", this.wereIconsJustHidden);
    }

    public final void updateHideIconsForBouncer(boolean z) {
        boolean z2 = (this.topAppHidesStatusBar && this.isOccluded && (this.statusBarWindowHidden || this.bouncerShowing)) || (!((Boolean) ((ShadeInteractorImpl) this.shadeInteractor).baseShadeInteractor.isAnyExpanded().getValue()).booleanValue() && !this.isOccluded && this.bouncerShowing);
        if (this.hideIconsForBouncer != z2) {
            this.hideIconsForBouncer = z2;
            if (z2 || !this.bouncerWasShowingWhenHidden) {
                this.commandQueue.recomputeDisableFlags(this.displayId, z);
            } else {
                this.wereIconsJustHidden = true;
                RunnableC07951 runnableC07951 = new RunnableC07951();
                runnableC07951.this$0 = this;
                VarHandle.storeStoreFence();
                this.mainExecutor.executeDelayed(runnableC07951, 500L);
            }
        }
        if (z2) {
            this.bouncerWasShowingWhenHidden = this.bouncerShowing;
        }
    }
}
