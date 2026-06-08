package com.android.systemui.wallpapers.domain.interactor;

import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.android.systemui.CoreStartable;
import com.android.systemui.keyguard.domain.interactor.KeyguardSmartspaceInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.scene.domain.interactor.SceneInteractor;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.wallpapers.data.repository.WallpaperFocalAreaRepository;
import com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WallpaperFocalAreaInteractor implements CoreStartable {
    public static final String TAG = Reflection.getOrCreateKotlinClass(WallpaperFocalAreaInteractor.class).getSimpleName();
    public final CoroutineScope backgroundScope;
    public final Context context;
    public final StateFlow hasFocalArea;
    public final KeyguardTransitionInteractor keyguardTransitionInteractor;
    public final ChannelFlowTransformLatest shouldCollectFocalArea;
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 topAreaSectionBottom;
    public final Flow wallpaperFocalAreaBounds;
    public final ChannelFlowTransformLatest wallpaperFocalAreaBoundsOnLockscreen;
    public final WallpaperFocalAreaRepository wallpaperFocalAreaRepository;
    public final WallpaperInteractor wallpaperInteractor;

    /* JADX INFO: renamed from: com.android.systemui.wallpapers.domain.interactor.WallpaperFocalAreaInteractor$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* JADX INFO: renamed from: com.android.systemui.wallpapers.domain.interactor.WallpaperFocalAreaInteractor$start$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
        public final class C05021 implements FlowCollector {
            public /* synthetic */ WallpaperFocalAreaInteractor this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                RectF rectF = (RectF) obj;
                WallpaperRepositoryImpl wallpaperRepositoryImpl = this.this$0.wallpaperInteractor.wallpaperRepository;
                if (WallpaperRepositoryImpl.DEBUG) {
                    wallpaperRepositoryImpl.getClass();
                    Log.d(WallpaperRepositoryImpl.TAG, "sendLockScreenLayoutChangeCommand " + rectF);
                }
                WallpaperManager wallpaperManager = wallpaperRepositoryImpl.wallpaperManager;
                NotificationShadeWindowView notificationShadeWindowView = wallpaperRepositoryImpl.rootView;
                IBinder windowToken = notificationShadeWindowView != null ? notificationShadeWindowView.getWindowToken() : null;
                Bundle bundle = new Bundle();
                bundle.putFloat("wallpaperFocalAreaLeft", rectF.left);
                bundle.putFloat("wallpaperFocalAreaRight", rectF.right);
                bundle.putFloat("wallpaperFocalAreaTop", rectF.top);
                bundle.putFloat("wallpaperFocalAreaBottom", rectF.bottom);
                wallpaperManager.sendWallpaperCommand(windowToken, "android.wallpaper.lockscreen_layout_changed", 0, 0, 0, bundle);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WallpaperFocalAreaInteractor.this.new AnonymousClass1(continuation);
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
                WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor = WallpaperFocalAreaInteractor.this;
                ChannelFlowTransformLatest channelFlowTransformLatest = wallpaperFocalAreaInteractor.wallpaperFocalAreaBoundsOnLockscreen;
                C05021 c05021 = new C05021();
                c05021.this$0 = wallpaperFocalAreaInteractor;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (channelFlowTransformLatest.collect(c05021, this) == coroutineSingletons) {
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

    public WallpaperFocalAreaInteractor(Context context, WallpaperFocalAreaRepository wallpaperFocalAreaRepository, ShadeModeInteractorImpl shadeModeInteractorImpl, KeyguardSmartspaceInteractor keyguardSmartspaceInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, SceneInteractor sceneInteractor, CoroutineScope coroutineScope, WallpaperInteractor wallpaperInteractor) {
        this.context = context;
        this.wallpaperFocalAreaRepository = wallpaperFocalAreaRepository;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.backgroundScope = coroutineScope;
        this.wallpaperInteractor = wallpaperInteractor;
        StateFlow stateFlow = wallpaperInteractor.hasFocalArea;
        this.hasFocalArea = stateFlow;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(stateFlow, new WallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$1(this, null));
        this.shouldCollectFocalArea = channelFlowTransformLatestTransformLatest;
        this.wallpaperFocalAreaBoundsOnLockscreen = FlowKt.transformLatest(channelFlowTransformLatestTransformLatest, new WallpaperFocalAreaInteractor$special$$inlined$flatMapLatest$2(this, null));
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(wallpaperFocalAreaRepository.notificationDefaultTop, keyguardSmartspaceInteractor.bcSmartspaceVisibility, new WallpaperFocalAreaInteractor$topAreaSectionBottom$3(this, null));
        this.topAreaSectionBottom = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(shadeModeInteractorImpl.isFullWidthShade, wallpaperFocalAreaRepository.notificationStackAbsoluteBottom, wallpaperFocalAreaRepository.shortcutAbsoluteTop, flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine, new WallpaperFocalAreaInteractor$wallpaperFocalAreaBounds$1(this, null));
        WallpaperFocalAreaInteractor$special$$inlined$filter$2 wallpaperFocalAreaInteractor$special$$inlined$filter$2 = new WallpaperFocalAreaInteractor$special$$inlined$filter$2(0);
        wallpaperFocalAreaInteractor$special$$inlined$filter$2.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        VarHandle.storeStoreFence();
        this.wallpaperFocalAreaBounds = FlowKt.distinctUntilChanged(wallpaperFocalAreaInteractor$special$$inlined$filter$2);
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
        BuildersKt.launch$default(this.backgroundScope, null, null, new AnonymousClass1(null), 3);
    }

    public static /* synthetic */ void getWallpaperFocalAreaBounds$annotations() {
    }
}
