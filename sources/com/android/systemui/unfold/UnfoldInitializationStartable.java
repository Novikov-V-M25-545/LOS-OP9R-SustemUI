package com.android.systemui.unfold;

import android.view.Display;
import com.android.systemui.CoreStartable;
import com.android.systemui.unfold.UnfoldTransitionWallpaperController;
import com.android.systemui.unfold.progress.UnfoldTransitionProgressForwarder;
import com.android.systemui.unfold.updates.DeviceFoldStateProvider;
import com.android.systemui.unfold.updates.RotationChangeProvider;
import com.android.systemui.unfold.util.NaturalRotationUnfoldProgressProvider;
import com.android.systemui.unfold.util.NaturalRotationUnfoldProgressProvider$rotationListener$1;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.Optional;
import java.util.function.Consumer;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class UnfoldInitializationStartable implements CoreStartable {
    public final Optional foldStateLoggerOptional;
    public final Optional foldStateLoggingProviderOptional;
    public final Optional unfoldBgTransitionProgressProviderOptional;
    public final Optional unfoldComponentOptional;
    public final Optional unfoldTransitionProgressForwarder;

    /* JADX INFO: renamed from: com.android.systemui.unfold.UnfoldInitializationStartable$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass1 implements Consumer {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            SysUIUnfoldComponent sysUIUnfoldComponent = (SysUIUnfoldComponent) obj;
            Iterator it = sysUIUnfoldComponent.getFullScreenLightRevealAnimations().iterator();
            while (it.hasNext()) {
                ((FullscreenLightRevealAnimation) it.next()).init();
            }
            UnfoldTransitionWallpaperController unfoldTransitionWallpaperController = sysUIUnfoldComponent.getUnfoldTransitionWallpaperController();
            UnfoldTransitionProgressProvider unfoldTransitionProgressProvider = unfoldTransitionWallpaperController.unfoldTransitionProgressProvider;
            UnfoldTransitionWallpaperController.TransitionListener transitionListener = new UnfoldTransitionWallpaperController.TransitionListener();
            transitionListener.this$0 = unfoldTransitionWallpaperController;
            VarHandle.storeStoreFence();
            unfoldTransitionProgressProvider.addCallback(transitionListener);
            sysUIUnfoldComponent.getUnfoldHapticsPlayer();
            NaturalRotationUnfoldProgressProvider naturalRotationUnfoldProgressProvider = sysUIUnfoldComponent.getNaturalRotationUnfoldProgressProvider();
            RotationChangeProvider rotationChangeProvider = naturalRotationUnfoldProgressProvider.rotationChangeProvider;
            NaturalRotationUnfoldProgressProvider$rotationListener$1 naturalRotationUnfoldProgressProvider$rotationListener$1 = naturalRotationUnfoldProgressProvider.rotationListener;
            rotationChangeProvider.addCallback((RotationChangeProvider.RotationListener) naturalRotationUnfoldProgressProvider$rotationListener$1);
            Display display = naturalRotationUnfoldProgressProvider.context.getDisplay();
            if (display != null) {
                naturalRotationUnfoldProgressProvider$rotationListener$1.onRotationChanged(display.getRotation());
            }
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.unfold.UnfoldInitializationStartable$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements Consumer {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            FoldStateLoggingProviderImpl foldStateLoggingProviderImpl = (FoldStateLoggingProviderImpl) obj;
            DeviceFoldStateProvider deviceFoldStateProvider = (DeviceFoldStateProvider) foldStateLoggingProviderImpl.foldStateProvider;
            deviceFoldStateProvider.addCallback(foldStateLoggingProviderImpl);
            deviceFoldStateProvider.start();
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.unfold.UnfoldInitializationStartable$start$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass3 implements Consumer {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            FoldStateLogger foldStateLogger = (FoldStateLogger) obj;
            foldStateLogger.foldStateLoggingProvider.addCallback(foldStateLogger);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.unfold.UnfoldInitializationStartable$start$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass4 implements Consumer {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object this$0;

        public /* synthetic */ AnonymousClass4(int i) {
            this.$r8$classId = i;
        }

        @Override // java.util.function.Consumer
        public final void accept(Object obj) {
            switch (this.$r8$classId) {
                case 0:
                    Optional optional = ((UnfoldInitializationStartable) this.this$0).unfoldTransitionProgressForwarder;
                    AnonymousClass4 anonymousClass4 = new AnonymousClass4(1);
                    anonymousClass4.this$0 = (UnfoldTransitionProgressProvider) obj;
                    VarHandle.storeStoreFence();
                    optional.ifPresent(anonymousClass4);
                    break;
                default:
                    ((UnfoldTransitionProgressProvider) this.this$0).addCallback((UnfoldTransitionProgressForwarder) obj);
                    break;
            }
        }
    }

    public UnfoldInitializationStartable(Optional optional, Optional optional2, Optional optional3, Optional optional4, Optional optional5, Optional optional6) {
        this.unfoldComponentOptional = optional;
        this.foldStateLoggingProviderOptional = optional2;
        this.foldStateLoggerOptional = optional3;
        this.unfoldBgTransitionProgressProviderOptional = optional4;
        this.unfoldTransitionProgressForwarder = optional6;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        this.unfoldComponentOptional.ifPresent(AnonymousClass1.INSTANCE);
        this.foldStateLoggingProviderOptional.ifPresent(AnonymousClass2.INSTANCE);
        this.foldStateLoggerOptional.ifPresent(AnonymousClass3.INSTANCE);
        Optional optional = this.unfoldBgTransitionProgressProviderOptional;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4(0);
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        optional.ifPresent(anonymousClass4);
    }
}
