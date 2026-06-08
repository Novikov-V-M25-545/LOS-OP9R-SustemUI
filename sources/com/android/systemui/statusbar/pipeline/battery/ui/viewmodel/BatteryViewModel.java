package com.android.systemui.statusbar.pipeline.battery.ui.viewmodel;

import android.content.Context;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.constraintlayout.widget.ConstraintSet;
import com.android.systemui.common.shared.model.ContentDescription;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.lifecycle.Hydrator;
import com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryAttributionModel;
import com.android.systemui.statusbar.pipeline.battery.domain.interactor.BatteryInteractor;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryColors;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryFrame;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.BatteryGlyph;
import com.android.systemui.statusbar.pipeline.battery.shared.ui.PathSpec;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
import kotlinx.coroutines.flow.FlowKt__ZipKt$combine$$inlined$unsafeFlow$1;
import kotlinx.coroutines.flow.ReadonlyStateFlow;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BatteryViewModel extends ExclusiveActivatable {
    public final FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 _colorProfile;
    public final ChannelFlowTransformLatest _glyphList;
    public final ParcelableSnapshotMutableState attribution$delegate;
    public final BatteryViewModel$special$$inlined$map$1 attributionGlyph;
    public final PathSpec batteryFrame;
    public final ParcelableSnapshotMutableState batteryIconStyle$delegate;
    public final ParcelableSnapshotMutableState batteryPercent$delegate;
    public final ParcelableSnapshotMutableState batteryTimeRemainingEstimate$delegate;
    public final ParcelableSnapshotMutableState colorProfile$delegate;
    public final ParcelableSnapshotMutableState contentDescription$delegate;
    public final ParcelableSnapshotMutableState glyphList$delegate;
    public final Hydrator hydrator;
    public final BatteryInteractor interactor;
    public final ParcelableSnapshotMutableState isBatteryPercentInsideIconSettingEnabled$delegate;
    public final ParcelableSnapshotMutableState isBatteryPercentSettingEnabled$delegate;
    public final ParcelableSnapshotMutableState isCharging$delegate;
    public final ParcelableSnapshotMutableState isFull$delegate;
    public final ParcelableSnapshotMutableState level$delegate;
    public final BatteryViewModel$special$$inlined$map$1 levelGlyphs;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class AlwaysShowPercent extends BatteryViewModel {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final class BasedOnUserSetting extends BatteryViewModel {
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract class Companion {
        public static List glyphRepresentation(int i) {
            Object obj;
            String strValueOf = String.valueOf(i);
            ArrayList arrayList = new ArrayList(strValueOf.length());
            for (int i2 = 0; i2 < strValueOf.length(); i2++) {
                char cCharAt = strValueOf.charAt(i2);
                switch (cCharAt) {
                    case '0':
                        obj = BatteryGlyph.Zero.INSTANCE;
                        break;
                    case '1':
                        obj = BatteryGlyph.One.INSTANCE;
                        break;
                    case '2':
                        obj = BatteryGlyph.Two.INSTANCE;
                        break;
                    case '3':
                        obj = BatteryGlyph.Three.INSTANCE;
                        break;
                    case '4':
                        obj = BatteryGlyph.Four.INSTANCE;
                        break;
                    case '5':
                        obj = BatteryGlyph.Five.INSTANCE;
                        break;
                    case '6':
                        obj = BatteryGlyph.Six.INSTANCE;
                        break;
                    case '7':
                        obj = BatteryGlyph.Seven.INSTANCE;
                        break;
                    case '8':
                        obj = BatteryGlyph.Eight.INSTANCE;
                        break;
                    case '9':
                        obj = BatteryGlyph.Nine.INSTANCE;
                        break;
                    default:
                        throw new IllegalArgumentException("cannot make glyph from char (" + cCharAt + ")");
                }
                arrayList.add(obj);
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface Factory {
        BatteryViewModel create();
    }

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BatteryAttributionModel.values().length];
            try {
                BatteryAttributionModel batteryAttributionModel = BatteryAttributionModel.Defend;
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                BatteryAttributionModel batteryAttributionModel2 = BatteryAttributionModel.Defend;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                BatteryAttributionModel batteryAttributionModel3 = BatteryAttributionModel.Defend;
                iArr[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                BatteryAttributionModel batteryAttributionModel4 = BatteryAttributionModel.Defend;
                iArr[3] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel$onActivated$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(ContinuationImpl continuationImpl) {
            super(continuationImpl);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= ConstraintSet.Layout.UNSET_GONE_MARGIN;
            BatteryViewModel.onActivated$suspendImpl(BatteryViewModel.this, this);
            return CoroutineSingletons.COROUTINE_SUSPENDED;
        }
    }

    public BatteryViewModel(BatteryInteractor batteryInteractor, Flow flow, Context context) {
        this.interactor = batteryInteractor;
        Hydrator hydrator = new Hydrator("BatteryViewModel.hydrator", null);
        this.hydrator = hydrator;
        this.batteryFrame = BatteryFrame.pathSpec;
        this.level$delegate = hydrator.hydratedStateOf("level", 0, batteryInteractor.level);
        Boolean bool = Boolean.FALSE;
        this.isFull$delegate = hydrator.hydratedStateOf("isFull", bool, batteryInteractor.isFull);
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1 = batteryInteractor.isCharging;
        this.isCharging$delegate = hydrator.hydratedStateOf("isCharging", bool, flowKt__ZipKt$combine$$inlined$unsafeFlow$1);
        ReadonlyStateFlow readonlyStateFlow = batteryInteractor.showPercentNextToIcon;
        this.isBatteryPercentSettingEnabled$delegate = hydrator.hydratedStateOf("isBatteryPercentSettingEnabled", readonlyStateFlow.$$delegate_0.getValue(), readonlyStateFlow);
        ReadonlyStateFlow readonlyStateFlow2 = batteryInteractor.showPercentInsideIcon;
        this.isBatteryPercentInsideIconSettingEnabled$delegate = hydrator.hydratedStateOf("isBatteryPercentInsideIconSettingEnabled", readonlyStateFlow2.$$delegate_0.getValue(), readonlyStateFlow2);
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$12 = batteryInteractor.level;
        BatteryViewModel$special$$inlined$map$1 batteryViewModel$special$$inlined$map$1 = new BatteryViewModel$special$$inlined$map$1(0);
        batteryViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$12;
        VarHandle.storeStoreFence();
        this.levelGlyphs = batteryViewModel$special$$inlined$map$1;
        ChannelFlowTransformLatest channelFlowTransformLatestTransformLatest = FlowKt.transformLatest(flow, new BatteryViewModel$special$$inlined$flatMapLatest$1(null, this));
        this._glyphList = channelFlowTransformLatestTransformLatest;
        this.glyphList$delegate = hydrator.hydratedStateOf("glyphList", EmptyList.INSTANCE, channelFlowTransformLatestTransformLatest);
        FlowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1 = batteryInteractor.batteryAttributionType;
        BatteryViewModel$special$$inlined$map$1 batteryViewModel$special$$inlined$map$12 = new BatteryViewModel$special$$inlined$map$1(2);
        batteryViewModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1;
        VarHandle.storeStoreFence();
        this.attributionGlyph = batteryViewModel$special$$inlined$map$12;
        this.attribution$delegate = hydrator.hydratedStateOf("attribution", null, batteryViewModel$special$$inlined$map$12);
        FlowKt__ZipKt$combine$$inlined$unsafeFlow$1 flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine = FlowKt.flowCombine(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1, batteryInteractor.isCritical, new BatteryViewModel$_colorProfile$1(3, null));
        this._colorProfile = flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine;
        this.colorProfile$delegate = hydrator.hydratedStateOf("colorProfile", new ColorProfile(BatteryColors.DarkTheme.Default.INSTANCE, BatteryColors.LightTheme.Default.INSTANCE), flowKt__ZipKt$combine$$inlined$unsafeFlow$1FlowCombine);
        this.contentDescription$delegate = hydrator.hydratedStateOf("contentDescription", new ContentDescription.Loaded(null), FlowKt.flowCombine(flowKt__ZipKt$combine$$inlined$combineUnsafe$FlowKt__ZipKt$1, flowKt__ZipKt$combine$$inlined$unsafeFlow$12, new BatteryViewModel$contentDescription$2(context, null)));
        this.batteryIconStyle$delegate = hydrator.hydratedStateOf("batteryIconStyle", 0, batteryInteractor.batteryIconStyle);
        this.batteryTimeRemainingEstimate$delegate = hydrator.hydratedStateOf("timeRemainingEstimate", null, FlowKt.transformLatest(flowKt__ZipKt$combine$$inlined$unsafeFlow$1, new BatteryViewModel$special$$inlined$flatMapLatest$2(null, this)));
        BatteryViewModel$special$$inlined$map$1 batteryViewModel$special$$inlined$map$13 = new BatteryViewModel$special$$inlined$map$1(1);
        batteryViewModel$special$$inlined$map$13.$this_unsafeTransform$inlined = flowKt__ZipKt$combine$$inlined$unsafeFlow$12;
        VarHandle.storeStoreFence();
        this.batteryPercent$delegate = hydrator.hydratedStateOf("batteryPercent", null, batteryViewModel$special$$inlined$map$13);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void onActivated$suspendImpl(com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel r4, kotlin.coroutines.jvm.internal.ContinuationImpl r5) {
        /*
            boolean r0 = r5 instanceof com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel$onActivated$1 r0 = (com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel$onActivated$1 r0 = new com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel$onActivated$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 == r2) goto L2b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2b:
            java.lang.Object r4 = r0.L$0
            com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel r4 = (com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel) r4
            kotlin.KotlinNothingValueException r4 = androidx.compose.foundation.text.input.internal.AndroidLegacyPlatformTextInputServiceAdapter$startInput$2$1$1$$ExternalSyntheticOutline0.m(r5)
            throw r4
        L34:
            kotlin.ResultKt.throwOnFailure(r5)
            com.android.systemui.lifecycle.Hydrator r4 = r4.hydrator
            r5 = 0
            r0.L$0 = r5
            r0.label = r2
            r4.activate(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel.onActivated$suspendImpl(com.android.systemui.statusbar.pipeline.battery.ui.viewmodel.BatteryViewModel, kotlin.coroutines.jvm.internal.ContinuationImpl):void");
    }

    public List getGlyphList() {
        return (List) this.glyphList$delegate.getValue();
    }

    public final boolean isBatteryPercentSettingEnabled() {
        return ((Boolean) this.isBatteryPercentSettingEnabled$delegate.getValue()).booleanValue();
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public final Object onActivated(Continuation continuation) {
        onActivated$suspendImpl(this, (ContinuationImpl) continuation);
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }
}
