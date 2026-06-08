package com.android.systemui.media.remedia.ui.viewmodel;

import android.content.Context;
import android.icu.text.MeasureFormat;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import androidx.compose.runtime.DerivedSnapshotState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.common.shared.model.Icon;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl;
import com.android.systemui.media.remedia.domain.interactor.MediaInteractorImpl$$ExternalSyntheticLambda1;
import com.android.systemui.media.remedia.domain.model.MediaActionModel;
import com.android.systemui.media.remedia.ui.viewmodel.MediaSecondaryActionViewModel;
import com.android.systemui.statusbar.notification.collection.provider.OnReorderingAllowedListener;
import com.android.systemui.statusbar.notification.collection.provider.VisualStabilityProvider;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaViewModel extends ExclusiveActivatable {
    public DerivedSnapshotState cards$delegate;
    public MediaCarouselVisibility carouselVisibility;
    public Context context;
    public DerivedSnapshotState currentIndex$delegate;
    public MediaFalsingSystemImpl falsingSystem;
    public MediaInteractorImpl interactor;
    public ParcelableSnapshotMutableState isGutsVisible$delegate;
    public ParcelableSnapshotMutableState isScrubbing$delegate;
    public DerivedSnapshotState scrollToFirst$delegate;
    public ParcelableSnapshotMutableFloatState seekProgress$delegate;
    public ParcelableSnapshotMutableIntState selectedCardIndex$delegate;
    public MediaSettingsButtonViewModel settingsButtonViewModel;
    public VisualStabilityProvider visualStabilityProvider;

    /* JADX INFO: renamed from: com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            MediaViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$onActivated$2, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AnonymousClass2 implements OnReorderingAllowedListener {
        public /* synthetic */ MediaViewModel this$0;

        @Override // com.android.systemui.statusbar.notification.collection.provider.OnReorderingAllowedListener
        public final void onReorderingAllowed() {
            this.this$0.interactor.repository.reorderMedia();
        }
    }

    public static final String access$formatTimeContentDescription(MediaViewModel mediaViewModel, long j) {
        int i = Duration.$r8$clinit;
        long jM2665toLongimpl = Duration.m2665toLongimpl(DurationKt.toDuration(j, DurationUnit.MILLISECONDS), DurationUnit.SECONDS);
        long j2 = jM2665toLongimpl >= 3600 ? jM2665toLongimpl / ((long) 3600) : 0L;
        long j3 = jM2665toLongimpl - (((long) 3600) * j2);
        long j4 = j3 >= 60 ? j3 / ((long) 60) : 0L;
        long j5 = j3 - (((long) 60) * j4);
        ArrayList arrayList = new ArrayList();
        if (j2 > 0) {
            arrayList.add(new Measure(Long.valueOf(j2), MeasureUnit.HOUR));
        }
        if (j4 > 0) {
            arrayList.add(new Measure(Long.valueOf(j4), MeasureUnit.MINUTE));
        }
        arrayList.add(new Measure(Long.valueOf(j5), MeasureUnit.SECOND));
        MeasureFormat measureFormat = MeasureFormat.getInstance(Locale.getDefault(), MeasureFormat.FormatWidth.WIDE);
        Measure[] measureArr = (Measure[]) arrayList.toArray(new Measure[0]);
        return measureFormat.formatMeasures((Measure[]) Arrays.copyOf(measureArr, measureArr.length));
    }

    public static final MediaSecondaryActionViewModel access$toSecondaryActionViewModel(MediaViewModel mediaViewModel, MediaActionModel mediaActionModel) {
        if (!(mediaActionModel instanceof MediaActionModel.Action)) {
            if (mediaActionModel instanceof MediaActionModel.ReserveSpace) {
                return MediaSecondaryActionViewModel.ReserveSpace.INSTANCE;
            }
            if (mediaActionModel instanceof MediaActionModel.None) {
                return MediaSecondaryActionViewModel.None.INSTANCE;
            }
            throw new NoWhenBranchMatchedException();
        }
        MediaActionModel.Action action = (MediaActionModel.Action) mediaActionModel;
        Icon.Loaded loaded = action.icon;
        MediaInteractorImpl$$ExternalSyntheticLambda1 mediaInteractorImpl$$ExternalSyntheticLambda1 = action.onClick;
        MediaViewModel$$ExternalSyntheticLambda4 mediaViewModel$$ExternalSyntheticLambda4 = new MediaViewModel$$ExternalSyntheticLambda4(0);
        mediaViewModel$$ExternalSyntheticLambda4.f$0 = mediaViewModel;
        mediaViewModel$$ExternalSyntheticLambda4.f$1 = mediaInteractorImpl$$ExternalSyntheticLambda1;
        VarHandle.storeStoreFence();
        return new MediaSecondaryActionViewModel.Action(loaded, mediaViewModel$$ExternalSyntheticLambda4);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object onActivated(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$onActivated$1 r0 = (com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$onActivated$1 r0 = new com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$onActivated$1
            kotlin.coroutines.jvm.internal.ContinuationImpl r5 = (kotlin.coroutines.jvm.internal.ContinuationImpl) r5
            r0.<init>(r5)
        L1a:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2d:
            kotlin.KotlinNothingValueException r4 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.statusbar.notification.collection.provider.VisualStabilityProvider r5 = r4.visualStabilityProvider
            com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$onActivated$2 r2 = new com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel$onActivated$2
            r2.<init>()
            r2.this$0 = r4
            java.lang.invoke.VarHandle.storeStoreFence()
            android.util.ArraySet r4 = r5.temporaryListeners
            r4.remove(r2)
            com.android.systemui.util.ListenerSet r4 = r5.allListeners
            r4.addIfAbsent(r2)
            r0.label = r3
            kotlinx.coroutines.DelayKt.awaitCancellation(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.viewmodel.MediaViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
