package com.android.systemui.keyguard.ui.preview;

import android.os.Bundle;
import com.android.systemui.keyguard.data.repository.KeyguardPreviewRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardPreviewInteractor;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewClockViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewSmartspaceViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardPreviewViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes.dex */
final class KeyguardRemotePreviewManager$preview$preview$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Bundle $request;
    int label;
    final /* synthetic */ KeyguardRemotePreviewManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardRemotePreviewManager$preview$preview$2(KeyguardRemotePreviewManager keyguardRemotePreviewManager, Bundle bundle, Continuation continuation) {
        super(2, continuation);
        this.this$0 = keyguardRemotePreviewManager;
        this.$request = bundle;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KeyguardRemotePreviewManager$preview$preview$2(this.this$0, this.$request, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardRemotePreviewManager$preview$preview$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        KeyguardPreviewFactory keyguardPreviewFactory = this.this$0.previewFactory;
        KeyguardPreviewRepository keyguardPreviewRepositoryCreate = keyguardPreviewFactory.repositoryFactory.create(this.$request);
        KeyguardPreviewInteractor keyguardPreviewInteractorCreate = keyguardPreviewFactory.interactorFactory.create(keyguardPreviewRepositoryCreate);
        KeyguardPreviewViewModel keyguardPreviewViewModelCreate = keyguardPreviewFactory.viewModelFactory.create(keyguardPreviewInteractorCreate);
        KeyguardPreviewClockViewModel keyguardPreviewClockViewModelCreate = keyguardPreviewFactory.clockModelFactory.create(keyguardPreviewInteractorCreate);
        KeyguardPreviewSmartspaceViewModel keyguardPreviewSmartspaceViewModelCreate = keyguardPreviewFactory.smartspaceModelFactory.create(keyguardPreviewInteractorCreate, keyguardPreviewClockViewModelCreate);
        KeyguardPreviewRenderer keyguardPreviewRendererCreate = keyguardPreviewFactory.rendererFactory.create(keyguardPreviewViewModelCreate, keyguardPreviewClockViewModelCreate, keyguardPreviewSmartspaceViewModelCreate);
        KeyguardPreview keyguardPreview = new KeyguardPreview();
        keyguardPreview.repository = keyguardPreviewRepositoryCreate;
        keyguardPreview.interactor = keyguardPreviewInteractorCreate;
        keyguardPreview.viewModel = keyguardPreviewViewModelCreate;
        keyguardPreview.clockModel = keyguardPreviewClockViewModelCreate;
        keyguardPreview.smartspaceModel = keyguardPreviewSmartspaceViewModelCreate;
        keyguardPreview.renderer = keyguardPreviewRendererCreate;
        keyguardPreview.id = new Pair(keyguardPreviewRepositoryCreate.hostToken, Integer.valueOf(keyguardPreviewRepositoryCreate.displayId));
        VarHandle.storeStoreFence();
        return keyguardPreview;
    }
}
