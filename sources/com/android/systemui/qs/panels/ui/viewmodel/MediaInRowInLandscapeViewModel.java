package com.android.systemui.qs.panels.ui.viewmodel;

import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.appcompat.view.menu.SubMenuBuilder$$ExternalSyntheticOutline0;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractorImpl;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.media.controls.ui.controller.MediaHostStatesManager;
import com.android.systemui.media.remedia.ui.compose.MediaUiBehavior;
import com.android.systemui.shade.domain.interactor.ShadeModeInteractorImpl;
import com.android.systemui.shade.shared.model.ShadeMode;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.ReadonlyStateFlow;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class MediaInRowInLandscapeViewModel extends ExclusiveActivatable {
    public final Hydrator hydrator;
    public final int inLocation;
    public final ParcelableSnapshotMutableState inSingleShade$delegate;
    public final ParcelableSnapshotMutableState isLandscapeAndLong$delegate;
    public final ParcelableSnapshotMutableState isMediaVisible$delegate;
    public final MediaHostStatesManager mediaHostStatesManager;
    public final boolean usingMedia;

    /* JADX INFO: renamed from: com.android.systemui.qs.panels.ui.viewmodel.MediaInRowInLandscapeViewModel$onActivated$1, reason: invalid class name */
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
            MediaInRowInLandscapeViewModel.this.onActivated(this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    public MediaInRowInLandscapeViewModel(Resources resources, ConfigurationInteractor configurationInteractor, ShadeModeInteractorImpl shadeModeInteractorImpl, MediaHostStatesManager mediaHostStatesManager, boolean z, int i, MediaUiBehavior mediaUiBehavior) {
        this.mediaHostStatesManager = mediaHostStatesManager;
        this.usingMedia = z;
        this.inLocation = i;
        Hydrator hydrator = new Hydrator(SubMenuBuilder$$ExternalSyntheticOutline0.m(i, "MediaInRowInLanscapeViewModel - "), null);
        this.hydrator = hydrator;
        Object objValueOf = Boolean.valueOf(Intrinsics.areEqual(shadeModeInteractorImpl.shadeMode.$$delegate_0.getValue(), ShadeMode.Single.INSTANCE));
        ReadonlyStateFlow readonlyStateFlow = shadeModeInteractorImpl.shadeMode;
        boolean z2 = false;
        z2 = false;
        MediaInRowInLandscapeViewModel$special$$inlined$map$1 mediaInRowInLandscapeViewModel$special$$inlined$map$1 = new MediaInRowInLandscapeViewModel$special$$inlined$map$1(z2 ? 1 : 0);
        mediaInRowInLandscapeViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = readonlyStateFlow;
        VarHandle.storeStoreFence();
        this.inSingleShade$delegate = hydrator.hydratedStateOf("inSingleShade", objValueOf, mediaInRowInLandscapeViewModel$special$$inlined$map$1);
        Configuration configuration = resources.getConfiguration();
        int i2 = 1;
        if (configuration.orientation == 2 && (configuration.screenLayout & 48) == 32) {
            z2 = true;
        }
        Object objValueOf2 = Boolean.valueOf(z2);
        Flow flow = ((ConfigurationInteractorImpl) configurationInteractor).configurationValues;
        MediaInRowInLandscapeViewModel$special$$inlined$map$1 mediaInRowInLandscapeViewModel$special$$inlined$map$12 = new MediaInRowInLandscapeViewModel$special$$inlined$map$1(i2);
        mediaInRowInLandscapeViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flow;
        VarHandle.storeStoreFence();
        this.isLandscapeAndLong$delegate = hydrator.hydratedStateOf("isLandscapeAndLong", objValueOf2, mediaInRowInLandscapeViewModel$special$$inlined$map$12);
        this.isMediaVisible$delegate = hydrator.hydratedStateOf("isMediaVisible", Boolean.FALSE, FlowKt.onStart(FlowConflatedKt.conflatedCallbackFlow(new MediaInRowInLandscapeViewModel$isMediaVisible$2(this, null)), new MediaInRowInLandscapeViewModel$isMediaVisible$3(this, null)));
    }

    public final boolean getShouldMediaShowInRow() {
        return this.usingMedia && ((Boolean) this.inSingleShade$delegate.getValue()).booleanValue() && ((Boolean) this.isLandscapeAndLong$delegate.getValue()).booleanValue() && ((Boolean) this.isMediaVisible$delegate.getValue()).booleanValue();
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
            boolean r0 = r5 instanceof com.android.systemui.qs.panels.ui.viewmodel.MediaInRowInLandscapeViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.qs.panels.ui.viewmodel.MediaInRowInLandscapeViewModel$onActivated$1 r0 = (com.android.systemui.qs.panels.ui.viewmodel.MediaInRowInLandscapeViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L1a
        L13:
            com.android.systemui.qs.panels.ui.viewmodel.MediaInRowInLandscapeViewModel$onActivated$1 r0 = new com.android.systemui.qs.panels.ui.viewmodel.MediaInRowInLandscapeViewModel$onActivated$1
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
            r0.label = r3
            com.android.systemui.lifecycle.Hydrator r4 = r4.hydrator
            r4.activate(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.ui.viewmodel.MediaInRowInLandscapeViewModel.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
