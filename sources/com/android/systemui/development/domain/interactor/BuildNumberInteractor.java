package com.android.systemui.development.domain.interactor;

import android.R;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.res.Resources;
import android.os.Build;
import com.android.systemui.development.data.repository.DevelopmentSettingRepository;
import com.android.systemui.user.data.repository.UserRepositoryImpl;
import com.android.systemui.user.utils.UserScopedServiceImpl;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.SharingStarted;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
public final class BuildNumberInteractor {
    public final CoroutineDispatcher backgroundDispatcher;
    public final ReadonlyStateFlow buildNumber;
    public final String buildText;
    public final String clipLabel;
    public final UserScopedServiceImpl clipboardManagerProvider;
    public final UserRepositoryImpl userRepository;

    /* JADX INFO: renamed from: com.android.systemui.development.domain.interactor.BuildNumberInteractor$copyBuildNumber$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return BuildNumberInteractor.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass2 anonymousClass2 = (AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.INSTANCE;
            anonymousClass2.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BuildNumberInteractor buildNumberInteractor = BuildNumberInteractor.this;
            ClipboardManager clipboardManager = (ClipboardManager) buildNumberInteractor.clipboardManagerProvider.forUser(buildNumberInteractor.userRepository.getSelectedUserInfo().getUserHandle());
            BuildNumberInteractor buildNumberInteractor2 = BuildNumberInteractor.this;
            clipboardManager.setPrimaryClip(ClipData.newPlainText(buildNumberInteractor2.clipLabel, buildNumberInteractor2.buildText));
            return Unit.INSTANCE;
        }
    }

    public BuildNumberInteractor(DevelopmentSettingRepository developmentSettingRepository, Resources resources, UserRepositoryImpl userRepositoryImpl, UserScopedServiceImpl userScopedServiceImpl, CoroutineDispatcher coroutineDispatcher, CoroutineScope coroutineScope) {
        this.userRepository = userRepositoryImpl;
        this.clipboardManagerProvider = userScopedServiceImpl;
        this.backgroundDispatcher = coroutineDispatcher;
        FlowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1 flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1FlatMapConcat = FlowKt.flatMapConcat(userRepositoryImpl.selectedUserInfo, new BuildNumberInteractor$buildNumber$1(developmentSettingRepository, null));
        BuildNumberInteractor$special$$inlined$map$1 buildNumberInteractor$special$$inlined$map$1 = new BuildNumberInteractor$special$$inlined$map$1();
        buildNumberInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__MergeKt$flattenConcat$$inlined$unsafeFlow$1FlatMapConcat;
        buildNumberInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.buildNumber = FlowKt.stateIn(buildNumberInteractor$special$$inlined$map$1, coroutineScope, SharingStarted.Companion.WhileSubscribed((3 & 1) != 0 ? 0L : 1000L, (3 & 2) != 0 ? Long.MAX_VALUE : 0L), null);
        this.buildText = resources.getString(R.string.call_notification_answer_action, Build.VERSION.RELEASE_OR_CODENAME, Build.ID);
        this.clipLabel = resources.getString(com.android.wm.shell.R.string.build_number_clip_data_label);
    }

    public final Object copyBuildNumber(Continuation continuation) throws Throwable {
        Object objWithContext = BuildersKt.withContext(this.backgroundDispatcher, new AnonymousClass2(null), continuation);
        return objWithContext == CoroutineSingletons.COROUTINE_SUSPENDED ? objWithContext : Unit.INSTANCE;
    }
}
