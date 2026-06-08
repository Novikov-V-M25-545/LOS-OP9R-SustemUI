package com.android.systemui.wallpapers;

import android.app.Presentation;
import android.util.Log;
import android.view.Display;
import com.android.systemui.display.dagger.SystemUIDisplaySubcomponent$LifecycleListener;
import com.android.systemui.wallpapers.domain.interactor.DisplayWallpaperPresentationInteractor;
import com.android.systemui.wallpapers.ui.presentation.WallpaperPresentationFactory;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WallpaperPresentationManager implements SystemUIDisplaySubcomponent$LifecycleListener {
    public static final /* synthetic */ int $r8$clinit = 0;
    public CoroutineScope appCoroutineScope;
    public Display display;
    public CoroutineScope displayCoroutineScope;
    public CoroutineDispatcher mainDispatcher;
    public Presentation presentation;
    public Map presentationFactories;
    public DisplayWallpaperPresentationInteractor presentationInteractor;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static boolean getDEBUG() {
            return Log.isLoggable("WallpaperPresentation", 3);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wallpapers.WallpaperPresentationManager$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* JADX INFO: renamed from: com.android.systemui.wallpapers.WallpaperPresentationManager$start$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        final class AnonymousClass1 extends SuspendLambda implements Function3 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ WallpaperPresentationManager this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(WallpaperPresentationManager wallpaperPresentationManager, Continuation continuation) {
                super(3, continuation);
                this.this$0 = wallpaperPresentationManager;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, (Continuation) obj3);
                anonymousClass1.L$0 = (FlowCollector) obj;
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
                int i = WallpaperPresentationManager.$r8$clinit;
                boolean debug = Companion.getDEBUG();
                WallpaperPresentationManager wallpaperPresentationManager = this.this$0;
                if (debug) {
                    Log.println(3, "WallpaperPresentation", "Display: " + wallpaperPresentationManager.display.getDisplayId() + " collection ended.");
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.android.systemui.wallpapers.WallpaperPresentationManager$start$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C05012 implements FlowCollector {
            public /* synthetic */ WallpaperPresentationManager this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                DisplayWallpaperPresentationInteractor.WallpaperPresentationType wallpaperPresentationType = (DisplayWallpaperPresentationInteractor.WallpaperPresentationType) obj;
                WallpaperPresentationManager wallpaperPresentationManager = this.this$0;
                WallpaperPresentationFactory wallpaperPresentationFactory = (WallpaperPresentationFactory) wallpaperPresentationManager.presentationFactories.get(wallpaperPresentationType);
                if (wallpaperPresentationFactory != null) {
                    wallpaperPresentationManager.hidePresentation();
                    Presentation presentationCreate = wallpaperPresentationFactory.create(wallpaperPresentationManager.display);
                    int i = WallpaperPresentationManager.$r8$clinit;
                    if (Companion.getDEBUG()) {
                        Log.println(3, "WallpaperPresentation", "Show presentation " + presentationCreate + " for display " + wallpaperPresentationManager.display.getDisplayId());
                    }
                    presentationCreate.show();
                    wallpaperPresentationManager.presentation = presentationCreate;
                } else {
                    int i2 = WallpaperPresentationManager.$r8$clinit;
                    if (Companion.getDEBUG()) {
                        Log.println(3, "WallpaperPresentation", "Hiding presentation for type: " + wallpaperPresentationType);
                    }
                    wallpaperPresentationManager.hidePresentation();
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = WallpaperPresentationManager.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.onCompletion(WallpaperPresentationManager.this.presentationInteractor.getPresentationFactoryFlow(), new AnonymousClass1(WallpaperPresentationManager.this, null)));
                WallpaperPresentationManager wallpaperPresentationManager = WallpaperPresentationManager.this;
                C05012 c05012 = new C05012();
                c05012.this$0 = wallpaperPresentationManager;
                VarHandle.storeStoreFence();
                this.L$0 = null;
                this.label = 1;
                if (flowDistinctUntilChanged.collect(c05012, this) == coroutineSingletons) {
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

    /* JADX INFO: renamed from: com.android.systemui.wallpapers.WallpaperPresentationManager$stop$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class C08462 extends SuspendLambda implements Function2 {
        int label;

        public C08462(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WallpaperPresentationManager.this.new C08462(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            C08462 c08462 = (C08462) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            c08462.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            WallpaperPresentationManager wallpaperPresentationManager = WallpaperPresentationManager.this;
            int i = WallpaperPresentationManager.$r8$clinit;
            wallpaperPresentationManager.hidePresentation();
            return Unit.INSTANCE;
        }
    }

    public final void hidePresentation() {
        Presentation presentation = this.presentation;
        if (presentation != null) {
            if (Companion.getDEBUG()) {
                Log.println(3, "WallpaperPresentation", "Hide presentation " + presentation + " for display " + this.display.getDisplayId());
            }
            presentation.dismiss();
        }
        this.presentation = null;
    }

    @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent$LifecycleListener
    public final void start() {
        if (Companion.getDEBUG()) {
            Log.println(3, "WallpaperPresentation", "Display: " + this.display.getDisplayId() + " started.");
        }
        BuildersKt.launch$default(this.displayCoroutineScope, this.mainDispatcher, null, new AnonymousClass2(null), 2);
    }

    @Override // com.android.systemui.display.dagger.SystemUIDisplaySubcomponent$LifecycleListener
    public final void stop() {
        if (Companion.getDEBUG()) {
            Log.println(3, "WallpaperPresentation", "Display: " + this.display.getDisplayId() + " stopped");
        }
        BuildersKt.launch$default(this.appCoroutineScope, this.mainDispatcher, null, new C08462(null), 2);
    }
}
