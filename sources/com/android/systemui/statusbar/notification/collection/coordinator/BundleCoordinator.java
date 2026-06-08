package com.android.systemui.statusbar.notification.collection.coordinator;

import android.os.Build;
import android.os.SystemProperties;
import androidx.compose.runtime.SnapshotStateKt;
import com.android.systemui.statusbar.notification.OnboardingAffordanceManager;
import com.android.systemui.statusbar.notification.collection.BundleEntry;
import com.android.systemui.statusbar.notification.collection.BundleSpec;
import com.android.systemui.statusbar.notification.collection.ListEntry;
import com.android.systemui.statusbar.notification.collection.NotifPipeline;
import com.android.systemui.statusbar.notification.collection.PipelineEntry;
import com.android.systemui.statusbar.notification.collection.ShadeListBuilder;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener;
import com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeRenderListListener;
import com.android.systemui.statusbar.notification.collection.render.BundleBarn;
import com.android.systemui.statusbar.notification.collection.render.NodeController;
import com.android.systemui.statusbar.notification.icon.IconPack;
import com.android.systemui.statusbar.notification.row.data.repository.BundleRepository;
import com.android.systemui.util.Assert;
import com.android.systemui.util.time.SystemClock;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class BundleCoordinator implements Coordinator {
    public static final String debugBundleAppName;
    public BundleCoordinator$bundleAppDataUpdater$1 bundleAppDataUpdater;
    public BundleBarn bundleBarn;
    public AnonymousClass1 bundleCountUpdater;
    public BundleCoordinator$bundleFilter$1 bundleFilter;
    public BundleCoordinator$bundleAppDataUpdater$1 bundleMembershipUpdater;
    public BundleCoordinator$bundler$1 bundler;
    public CoroutineScope coroutineScope;
    public NodeController newsHeaderController;
    public BundleCoordinator$newsSectioner$1 newsSectioner;
    public OnboardingAffordanceManager onboardingAffordanceManager;
    public NodeController promoHeaderController;
    public BundleCoordinator$newsSectioner$1 promoSectioner;
    public NodeController recsHeaderController;
    public BundleCoordinator$newsSectioner$1 recsSectioner;
    public NodeController socialHeaderController;
    public BundleCoordinator$newsSectioner$1 socialSectioner;
    public SystemClock systemClock;

    /* JADX INFO: renamed from: com.android.systemui.statusbar.notification.collection.coordinator.BundleCoordinator$attach$1, reason: invalid class name */
    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public final /* synthetic */ class AnonymousClass1 implements OnBeforeFinalizeFilterListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ BundleCoordinator $tmp0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // com.android.systemui.statusbar.notification.collection.listbuilder.OnBeforeFinalizeFilterListener
        public final void onBeforeFinalizeFilter(List list) {
            switch (this.$r8$classId) {
                case 0:
                    BundleCoordinator bundleCoordinator = this.$tmp0;
                    BundleCoordinator$$ExternalSyntheticLambda0 bundleCoordinator$$ExternalSyntheticLambda0 = new BundleCoordinator$$ExternalSyntheticLambda0();
                    bundleCoordinator$$ExternalSyntheticLambda0.f$0 = bundleCoordinator;
                    VarHandle.storeStoreFence();
                    BundleCoordinator.forEachBundleEntry(list, bundleCoordinator$$ExternalSyntheticLambda0);
                    break;
                default:
                    list.getClass();
                    BundleCoordinator.forEachBundleEntry(list, new BundleCoordinator$bundleCountUpdater$1$$ExternalSyntheticLambda0(0));
                    break;
            }
        }
    }

    static {
        debugBundleAppName = (Build.IS_USERDEBUG || Build.IS_ENG) ? SystemProperties.get("persist.debug.notification_bundle_ui_debug_app_name") : null;
    }

    public static void forEachBundleEntry(List list, Function1 function1) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PipelineEntry pipelineEntry = (PipelineEntry) it.next();
            if (pipelineEntry instanceof BundleEntry) {
                function1.invoke(pipelineEntry);
            }
        }
    }

    public static BundleEntry getBundleOrNull(PipelineEntry pipelineEntry) {
        if (pipelineEntry instanceof BundleEntry) {
            return (BundleEntry) pipelineEntry;
        }
        if (!(pipelineEntry instanceof ListEntry)) {
            throw new NoWhenBranchMatchedException();
        }
        PipelineEntry pipelineEntry2 = pipelineEntry.attachState.parent;
        if (pipelineEntry2 != null) {
            return getBundleOrNull(pipelineEntry2);
        }
        return null;
    }

    @Override // com.android.systemui.statusbar.notification.collection.coordinator.Coordinator
    public final void attach(NotifPipeline notifPipeline) {
        BundleCoordinator$bundler$1 bundleCoordinator$bundler$1 = this.bundler;
        ShadeListBuilder shadeListBuilder = notifPipeline.mShadeListBuilder;
        shadeListBuilder.getClass();
        Assert.isMainThread();
        shadeListBuilder.mPipelineState.requireState();
        shadeListBuilder.mNotifBundler = bundleCoordinator$bundler$1;
        if (bundleCoordinator$bundler$1 == null) {
            throw new IllegalStateException("ShadeListBuilder.setBundler: null");
        }
        shadeListBuilder.mIdToBundleEntry.clear();
        int i = 0;
        ListIterator listIterator = shadeListBuilder.mNotifBundler.bundleSpecs.listIterator(0);
        while (true) {
            ListBuilder.Itr itr = (ListBuilder.Itr) listIterator;
            if (!itr.hasNext()) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
                anonymousClass1.$tmp0 = this;
                VarHandle.storeStoreFence();
                notifPipeline.addOnBeforeFinalizeFilterListener(anonymousClass1);
                notifPipeline.addOnBeforeFinalizeFilterListener(this.bundleCountUpdater);
                notifPipeline.addFinalizeFilter(this.bundleFilter);
                notifPipeline.addOnBeforeRenderListListener(this.bundleMembershipUpdater);
                notifPipeline.addOnBeforeRenderListListener(this.bundleAppDataUpdater);
                BundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 bundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1 = new BundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1("bundle onboarding");
                notifPipeline.addPreRenderInvalidator(bundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1);
                BuildersKt.launch$default(this.coroutineScope, null, null, new BundleCoordinator$bindOnboardingAffordanceInvalidator$1(this, bundleCoordinator$bindOnboardingAffordanceInvalidator$invalidator$1, null), 3);
                return;
            }
            BundleSpec bundleSpec = (BundleSpec) itr.next();
            Map map = shadeListBuilder.mIdToBundleEntry;
            String str = bundleSpec.key;
            BundleEntry bundleEntry = new BundleEntry(str);
            bundleEntry.bucket = bundleSpec.bucket;
            int i2 = bundleSpec.titleText;
            int i3 = bundleSpec.icon;
            int i4 = bundleSpec.summaryText;
            int i5 = bundleSpec.bundleType;
            BundleRepository bundleRepository = new BundleRepository();
            bundleRepository.titleText = i2;
            bundleRepository.bundleIcon = i3;
            bundleRepository.summaryText = i4;
            bundleRepository.bundleType = i5;
            bundleRepository.numberOfChildren$delegate = SnapshotStateKt.mutableStateOf$default(0);
            bundleRepository.appDataList = StateFlowKt.MutableStateFlow(EmptyList.INSTANCE);
            bundleRepository.state$delegate = SnapshotStateKt.mutableStateOf$default(null);
            bundleRepository.lastCollapseTime$delegate = SnapshotStateKt.mutableStateOf$default(0L);
            VarHandle.storeStoreFence();
            bundleEntry.bundleRepository = bundleRepository;
            bundleEntry.isSensitive = StateFlowKt.MutableStateFlow(Boolean.FALSE);
            bundleEntry.icons = new IconPack(false, null, null, null, null, null);
            ArrayList arrayList = new ArrayList();
            bundleEntry._children = arrayList;
            bundleEntry.rawChildren = arrayList;
            bundleEntry.children = Collections.unmodifiableList(arrayList);
            VarHandle.storeStoreFence();
            map.put(str, bundleEntry);
        }
    }

    public final OnBeforeRenderListListener getBundleAppDataUpdater() {
        return this.bundleAppDataUpdater;
    }

    public final OnBeforeFinalizeFilterListener getBundleCountUpdater() {
        return this.bundleCountUpdater;
    }

    public final OnBeforeRenderListListener getBundleMembershipUpdater() {
        return this.bundleMembershipUpdater;
    }
}
