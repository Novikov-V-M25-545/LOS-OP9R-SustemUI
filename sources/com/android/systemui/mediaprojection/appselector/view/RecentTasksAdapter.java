package com.android.systemui.mediaprojection.appselector.view;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.dagger.DaggerReferenceGlobalRootComponent;
import com.android.systemui.mediaprojection.appselector.data.RecentTask;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
/* JADX INFO: loaded from: classes2.dex */
public final class RecentTasksAdapter extends RecyclerView.Adapter {
    public List items;
    public RecentTaskClickListener listener;
    public DaggerReferenceGlobalRootComponent.MediaProjectionAppSelectorComponentImpl.SwitchingProvider.AnonymousClass2 viewHolderFactory;

    /* JADX INFO: compiled from: go/retraceme d216cbf7bd6da5fadd8345fbe3fba450be7b2c711b8b8030e4fc78aee7e619ab */
    public interface RecentTaskClickListener {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.items.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        RecentTaskViewHolder recentTaskViewHolder = (RecentTaskViewHolder) viewHolder;
        RecentTask recentTask = (RecentTask) this.items.get(i);
        RecentTasksAdapter$$ExternalSyntheticLambda0 recentTasksAdapter$$ExternalSyntheticLambda0 = new RecentTasksAdapter$$ExternalSyntheticLambda0();
        recentTasksAdapter$$ExternalSyntheticLambda0.f$0 = this;
        recentTasksAdapter$$ExternalSyntheticLambda0.f$1 = recentTask;
        recentTasksAdapter$$ExternalSyntheticLambda0.f$2 = recentTaskViewHolder;
        VarHandle.storeStoreFence();
        recentTaskViewHolder.taskViewSizeProvider.listeners.add(recentTaskViewHolder);
        Job job = recentTaskViewHolder.job;
        if (job != null) {
            job.cancel(null);
        }
        recentTaskViewHolder.job = CoroutineTracingKt.launchTraced$default(recentTaskViewHolder.scope, null, null, null, new RecentTaskViewHolder$bind$1(recentTask, recentTaskViewHolder, null), 7);
        ViewGroup viewGroup = recentTaskViewHolder.root;
        RecentTaskViewHolder$sam$android_view_View_OnClickListener$0 recentTaskViewHolder$sam$android_view_View_OnClickListener$0 = new RecentTaskViewHolder$sam$android_view_View_OnClickListener$0();
        recentTaskViewHolder$sam$android_view_View_OnClickListener$0.function = recentTasksAdapter$$ExternalSyntheticLambda0;
        VarHandle.storeStoreFence();
        viewGroup.setOnClickListener(recentTaskViewHolder$sam$android_view_View_OnClickListener$0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(int i, ViewGroup viewGroup) {
        return this.viewHolderFactory.create((ViewGroup) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.media_projection_task_item, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        RecentTaskViewHolder recentTaskViewHolder = (RecentTaskViewHolder) viewHolder;
        recentTaskViewHolder.taskViewSizeProvider.listeners.remove(recentTaskViewHolder);
        recentTaskViewHolder.iconView.setImageDrawable(null);
        recentTaskViewHolder.thumbnailView.bindTask(null, null);
        Job job = recentTaskViewHolder.job;
        if (job != null) {
            job.cancel(null);
        }
        recentTaskViewHolder.job = null;
    }
}
