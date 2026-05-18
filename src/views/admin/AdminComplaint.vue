<script setup lang="ts">import { ref, onMounted } from 'vue';
import { ElButton, ElCard, ElDialog, ElDivider, ElEmpty, ElInput, ElTable, ElTableColumn, ElTag } from 'element-plus';
import { complaintApi } from '../../api';
import type { Complaint } from '../../types';
const complaints = ref<Complaint[]>([]);
const showReplyDialog = ref(false);
const currentComplaint = ref<Complaint | null>(null);
const replyContent = ref('');
const statusMap: Record<string, string> = {
 PENDING: '待处理',
 RESOLVED: '已处理'
};
const statusColorMap: Record<string, string> = {
 PENDING: 'orange',
 RESOLVED: 'green'
};
onMounted(async () => {
 await loadComplaints();
});
const loadComplaints = async () => {
 try {
 const response = await complaintApi.getAll();
 if (response.code === 200) {
 complaints.value = response.data;
 }
 }
 catch (error) {
 console.error('加载投诉列表失败');
 }
};
const handleReply = (complaint: Complaint) => {
 currentComplaint.value = complaint;
 replyContent.value = '';
 showReplyDialog.value = true;
};
const submitReply = async () => {
 if (!currentComplaint.value)
 return;
 try {
 const response = await complaintApi.reply(currentComplaint.value.id, replyContent.value);
 if (response.code === 200) {
 showReplyDialog.value = false;
 await loadComplaints();
 }
 }
 catch (error) {
 console.error('回复失败');
 }
};
</script>

<template>
  <div class="admin-complaint">
    <div class="header">
      <h2 class="page-title">投诉管理</h2>
    </div>

    <div v-if="complaints.length === 0" class="empty-wrap">
      <ElEmpty description="暂无投诉" />
    </div>

    <div v-else class="complaints-wrap">
      <ElTable :data="complaints" border>
        <ElTableColumn prop="id" label="ID" width="80" />
        <ElTableColumn prop="userId" label="用户ID" width="100" />
        <ElTableColumn prop="orderId" label="订单ID" width="100" />
        <ElTableColumn prop="content" label="投诉内容" />
        <ElTableColumn prop="reply" label="回复内容" />
        <ElTableColumn prop="status" label="状态" width="120">
          <template #default="{ row }">
            <ElTag :class="statusColorMap[row.status]">
              {{ statusMap[row.status] }}
            </ElTag>
          </template>
        </ElTableColumn>
        <ElTableColumn label="操作" width="120">
          <template #default="{ row }">
            <ElButton 
              v-if="row.status === 'PENDING'" 
              size="small" 
              type="primary" 
              @click="handleReply(row)"
            >
              回复
            </ElButton>
            <span v-else class="no-action">-</span>
          </template>
        </ElTableColumn>
      </ElTable>
    </div>

    <ElDialog title="回复投诉" v-model="showReplyDialog">
      <div v-if="currentComplaint" class="dialog-content">
        <p class="complaint-content">
          <span class="label">投诉内容：</span>
          {{ currentComplaint.content }}
        </p>
        <ElDivider />
        <ElInput 
          v-model="replyContent" 
          type="textarea" 
          placeholder="请输入回复内容" 
          :rows="4"
        />
      </div>
      <template #footer>
        <ElButton @click="showReplyDialog = false">取消</ElButton>
        <ElButton type="primary" @click="submitReply">提交回复</ElButton>
      </template>
    </ElDialog>
  </div>
</template>

<style scoped>
.admin-complaint {
  padding: 20px;
}

.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 20px;
}

.page-title {
  font-size: 20px;
  font-weight: bold;
}

.empty-wrap {
  padding: 60px 0;
}

.complaints-wrap {
  background: #fff;
  border-radius: 8px;
}

.no-action {
  color: #999;
}

.dialog-content {
  padding: 10px;
}

.complaint-content {
  font-size: 14px;
  line-height: 1.5;
}

.complaint-content .label {
  font-weight: bold;
  color: #666;
}

:deep(.el-tag.orange) {
  background: #fff7e6;
  color: #fa8c16;
  border-color: #ffd591;
}

:deep(.el-tag.green) {
  background: #f6ffed;
  color: #52c41a;
  border-color: #b7eb8f;
}
</style