package com.android.systemui.statusbar.notification.row.domain.interactor;

import android.content.pm.PackageManager;
import android.util.Log;
import androidx.compose.runtime.saveable.SaverKt$$ExternalSyntheticLambda1;
import com.android.systemui.statusbar.notification.row.data.model.AppData;
import com.android.systemui.statusbar.notification.row.icon.AppIconProvider;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.sequences.DistinctSequence;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
final class BundleInteractor$convertAppDataToDrawables$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ List $filteredAppDataList;
    int label;
    final /* synthetic */ BundleInteractor this$0;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.row.domain.interactor.BundleInteractor$convertAppDataToDrawables$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            AppData appData = (AppData) obj;
            BundleInteractor bundleInteractor = (BundleInteractor) this.receiver;
            bundleInteractor.getClass();
            try {
                AppIconProvider appIconProvider = bundleInteractor.appIconProvider;
                String str = appData.packageName;
                return appIconProvider.getOrFetchAppIcon(appData.user, str, "bundle:" + bundleInteractor.repository.bundleType);
            } catch (PackageManager.NameNotFoundException e) {
                Log.w("BundleInteractor", "Failed to load app icon for " + appData.packageName, e);
                return null;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleInteractor$convertAppDataToDrawables$2(List list, BundleInteractor bundleInteractor, Continuation continuation) {
        super(2, continuation);
        this.$filteredAppDataList = list;
        this.this$0 = bundleInteractor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BundleInteractor$convertAppDataToDrawables$2(this.$filteredAppDataList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BundleInteractor$convertAppDataToDrawables$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1 collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence = CollectionsKt.asSequence(this.$filteredAppDataList);
        SaverKt$$ExternalSyntheticLambda1 saverKt$$ExternalSyntheticLambda1 = new SaverKt$$ExternalSyntheticLambda1();
        DistinctSequence distinctSequence = new DistinctSequence();
        distinctSequence.source = collectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1AsSequence;
        distinctSequence.keySelector = saverKt$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        return SequencesKt.toList(SequencesKt.take(SequencesKt.mapNotNull(distinctSequence, new AnonymousClass1(1, this.this$0, BundleInteractor.class, "fetchAppIcon", "fetchAppIcon(Lcom/android/systemui/statusbar/notification/row/data/model/AppData;)Landroid/graphics/drawable/Drawable;", 0)), 3));
    }
}
