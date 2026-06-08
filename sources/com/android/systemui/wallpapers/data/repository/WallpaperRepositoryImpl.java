package com.android.systemui.wallpapers.data.repository;

import android.app.WallpaperManager;
import android.content.Context;
import android.content.IntentFilter;
import android.os.UserHandle;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.shade.NotificationShadeWindowView;
import com.android.systemui.user.data.model.SelectedUserModel;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.util.settings.SecureSettings;
import com.android.systemui.util.settings.SettingsProxyExt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class WallpaperRepositoryImpl {
    public final CoroutineDispatcher bgDispatcher;
    public final Context context;
    public final ReadonlyStateFlow lockscreenWallpaperInfo;
    public NotificationShadeWindowView rootView;
    public final CoroutineScope scope;
    public final SecureSettings secureSettings;
    public final WallpaperRepositoryImpl$special$$inlined$filter$1 selectedUser;
    public final ReadonlyStateFlow shouldSendFocalArea;
    public final FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1 wallpaperChanged;
    public final ReadonlyStateFlow wallpaperInfo;
    public final WallpaperManager wallpaperManager;
    public final Flow wallpaperSupportsAmbientMode;
    public static final String TAG = Reflection.getOrCreateKotlinClass(WallpaperRepositoryImpl.class).getSimpleName();
    public static final boolean DEBUG = true;

    /* JADX INFO: renamed from: com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$getWallpaperInfo$3, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass3 extends AdaptedFunctionReference implements Function3 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(3, Pair.class, "<init>", "<init>(Ljava/lang/Object;Ljava/lang/Object;)V", 4);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            String str = WallpaperRepositoryImpl.TAG;
            return new Pair((Unit) obj, (SelectedUserModel) obj2);
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.wallpapers.data.repository.WallpaperRepositoryImpl$getWallpaperInfo$4, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $which;
        /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(int i, Continuation continuation) {
            super(2, continuation);
            this.$which = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass4 anonymousClass4 = WallpaperRepositoryImpl.this.new AnonymousClass4(this.$which, continuation);
            anonymousClass4.L$0 = obj;
            return anonymousClass4;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Pair pair = (Pair) this.L$0;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            SelectedUserModel selectedUserModel = (SelectedUserModel) pair.component2();
            WallpaperRepositoryImpl wallpaperRepositoryImpl = WallpaperRepositoryImpl.this;
            int i2 = this.$which;
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            Object objWithContext = BuildersKt.withContext(wallpaperRepositoryImpl.bgDispatcher, new WallpaperRepositoryImpl$getWallpaper$2(i2, wallpaperRepositoryImpl, selectedUserModel, null), this);
            return objWithContext == coroutineSingletons ? coroutineSingletons : objWithContext;
        }
    }

    public WallpaperRepositoryImpl(CoroutineScope coroutineScope, CoroutineDispatcher coroutineDispatcher, BroadcastDispatcher broadcastDispatcher, UserRepositoryImpl userRepositoryImpl, WallpaperManager wallpaperManager, Context context, SecureSettings secureSettings, ConfigurationInteractor configurationInteractor) {
        this.scope = coroutineScope;
        this.bgDispatcher = coroutineDispatcher;
        this.wallpaperManager = wallpaperManager;
        this.context = context;
        this.secureSettings = secureSettings;
        this.wallpaperChanged = FlowKt.onStart(BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, new IntentFilter("android.intent.action.WALLPAPER_CHANGED"), UserHandle.ALL, 12), new WallpaperRepositoryImpl$wallpaperChanged$1(2, null));
        ReadonlyStateFlow readonlyStateFlow = userRepositoryImpl.selectedUser;
        WallpaperRepositoryImpl$special$$inlined$filter$1 wallpaperRepositoryImpl$special$$inlined$filter$1 = new WallpaperRepositoryImpl$special$$inlined$filter$1();
        wallpaperRepositoryImpl$special$$inlined$filter$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.selectedUser = wallpaperRepositoryImpl$special$$inlined$filter$1;
        this.wallpaperInfo = getWallpaperInfo(1);
        ReadonlyStateFlow wallpaperInfo = getWallpaperInfo(2);
        this.lockscreenWallpaperInfo = wallpaperInfo;
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine = FlowKt.combine(FlowKt.onStart(SettingsProxyExt.observerFlow(secureSettings, -1, "doze_always_on_wallpaper_enabled"), new WallpaperRepositoryImpl$wallpaperSupportsAmbientMode$1(2, null)), FlowKt.onStart(SettingsProxyExt.observerFlow(secureSettings, -1, "doze_always_on"), new WallpaperRepositoryImpl$wallpaperSupportsAmbientMode$2(2, null)), ((ConfigurationInteractorImpl) configurationInteractor).onAnyConfigurationChange, WallpaperRepositoryImpl$wallpaperSupportsAmbientMode$5.INSTANCE);
        WallpaperRepositoryImpl$special$$inlined$map$1 wallpaperRepositoryImpl$special$$inlined$map$1 = new WallpaperRepositoryImpl$special$$inlined$map$1(0);
        wallpaperRepositoryImpl$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1Combine;
        wallpaperRepositoryImpl$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wallpaperSupportsAmbientMode = FlowKt.flowOn(wallpaperRepositoryImpl$special$$inlined$map$1, coroutineDispatcher);
        WallpaperRepositoryImpl$special$$inlined$map$1 wallpaperRepositoryImpl$special$$inlined$map$12 = new WallpaperRepositoryImpl$special$$inlined$map$1(1);
        wallpaperRepositoryImpl$special$$inlined$map$12.$this_unsafeTransform$inlined = wallpaperInfo;
        wallpaperRepositoryImpl$special$$inlined$map$12.this$0 = this;
        VarHandle.storeStoreFence();
        this.shouldSendFocalArea = FlowKt.stateIn(wallpaperRepositoryImpl$special$$inlined$map$12, coroutineScope, SharingStarted.Companion.Eagerly, Boolean.TRUE);
    }

    public final ReadonlyStateFlow getWallpaperInfo(int i) {
        if (!this.wallpaperManager.isWallpaperSupported()) {
            return new ReadonlyStateFlow(StateFlowKt.MutableStateFlow(null));
        }
        return FlowKt.stateIn(LatestConflatedKt.mapLatestConflated(FlowKt.flowCombine(this.wallpaperChanged, this.selectedUser, AnonymousClass3.INSTANCE), new AnonymousClass4(i, null)), this.scope, SharingStarted.Companion.Eagerly, null);
    }
}
