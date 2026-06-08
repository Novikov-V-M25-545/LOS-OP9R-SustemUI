package com.android.systemui.statusbar.pipeline.mobile.ui;

import androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0;
import com.android.keyguard.ActiveUnlockConfig$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.KairosActivatable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.kairos.BuildScope;
import com.android.systemui.kairos.BuildScopeKt;
import com.android.systemui.kairos.CombineKt;
import com.android.systemui.kairos.StateInit;
import com.android.systemui.kairos.internal.BuildScopeImpl;
import com.android.systemui.kairos.internal.BuildScopeImpl$effectScope$1$async$1$scope$1;
import com.android.systemui.kairos.util.PartialNameTag;
import com.android.systemui.kairos.util.TaggingKt;
import com.android.systemui.statusbar.phone.ui.StatusBarIconController;
import com.android.systemui.statusbar.pipeline.mobile.ui.viewmodel.MobileIconsViewModelKairos;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineDispatcher;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MobileUiAdapterKairos implements KairosActivatable, Dumpable {
    public final StatusBarIconController iconController;
    public boolean isCollecting;
    public List lastValue;
    public final MobileViewLogger logger;
    public final CoroutineDispatcher mainDispatcher;
    public final MobileIconsViewModelKairos mobileIconsViewModel;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.mobile.ui.MobileUiAdapterKairos$activate$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return MobileUiAdapterKairos.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((BuildScopeImpl$effectScope$1$async$1$scope$1) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            MobileUiAdapterKairos mobileUiAdapterKairos = MobileUiAdapterKairos.this;
            mobileUiAdapterKairos.isCollecting = true;
            MobileUiAdapterKairos$activate$1$$ExternalSyntheticLambda0 mobileUiAdapterKairos$activate$1$$ExternalSyntheticLambda0 = new MobileUiAdapterKairos$activate$1$$ExternalSyntheticLambda0();
            mobileUiAdapterKairos$activate$1$$ExternalSyntheticLambda0.f$0 = mobileUiAdapterKairos;
            VarHandle.storeStoreFence();
            this.label = 1;
            BuildScopeKt.awaitClose(mobileUiAdapterKairos$activate$1$$ExternalSyntheticLambda0, this);
            return coroutineSingletons;
        }
    }

    public MobileUiAdapterKairos(StatusBarIconController statusBarIconController, MobileIconsViewModelKairos mobileIconsViewModelKairos, MobileViewLogger mobileViewLogger, DumpManager dumpManager, CoroutineDispatcher coroutineDispatcher) {
        this.iconController = statusBarIconController;
        this.mobileIconsViewModel = mobileIconsViewModelKairos;
        this.logger = mobileViewLogger;
        this.mainDispatcher = coroutineDispatcher;
        dumpManager.registerNormalDumpable(this);
    }

    @Override // com.android.systemui.KairosActivatable
    public final void activate(BuildScope buildScope) {
        PartialNameTag partialNameTagNameTag = TaggingKt.nameTag("MobileUiAdapterKairos.isCollecting");
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(null);
        BuildScopeKt.launchEffect(buildScope, TaggingKt.toNameData(partialNameTagNameTag, "BuildScope.launchEffect"), EmptyCoroutineContext.INSTANCE, anonymousClass1);
        MobileIconsViewModelKairos mobileIconsViewModelKairos = this.mobileIconsViewModel;
        StateInit stateInitCombine = CombineKt.combine(mobileIconsViewModelKairos.subscriptionIds, mobileIconsViewModelKairos.interactor.isStackable, new MobileUiAdapterKairos$$ExternalSyntheticLambda0());
        PartialNameTag partialNameTagNameTag2 = TaggingKt.nameTag("MobileUiAdapterKairos.notifyIconController");
        MobileUiAdapterKairos$$ExternalSyntheticLambda1 mobileUiAdapterKairos$$ExternalSyntheticLambda1 = new MobileUiAdapterKairos$$ExternalSyntheticLambda1();
        mobileUiAdapterKairos$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ((BuildScopeImpl) buildScope).observe(stateInitCombine, this.mainDispatcher, partialNameTagNameTag2, mobileUiAdapterKairos$$ExternalSyntheticLambda1);
    }

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
        ActiveUnlockConfig$$ExternalSyntheticOutline0.m(printWriter, "isCollecting=", this.isCollecting);
        printWriter.println("Last values sent to icon controller: " + this.lastValue);
    }
}
