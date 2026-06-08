package com.android.systemui.statusbar.notification.collection.render;

import com.android.systemui.statusbar.notification.collection.PipelineDumpable;
import com.android.systemui.statusbar.notification.collection.PipelineDumper;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class ShadeViewManager implements PipelineDumpable {
    public BundleBarn bundleBarn;
    public RootNodeController rootController;
    public NodeSpecBuilder specBuilder;
    public NotifViewBarn viewBarn;
    public ShadeViewDiffer viewDiffer;
    public ShadeViewManager$viewRenderer$1 viewRenderer;

    @Override // com.android.systemui.statusbar.notification.collection.PipelineDumpable
    public final void dumpPipeline(PipelineDumper pipelineDumper) {
        pipelineDumper.dump(this.rootController, "rootController");
        pipelineDumper.dump(this.specBuilder, "specBuilder");
        pipelineDumper.dump(this.viewDiffer, "viewDiffer");
        pipelineDumper.dump(this.bundleBarn, "bundleBarn");
    }
}
