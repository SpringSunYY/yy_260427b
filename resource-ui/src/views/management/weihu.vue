<template>
  <div class="app-container">
    <el-card>
      <div class="toolbar">
        <el-button type="primary" icon="el-icon-refresh" @click="handleBackup">备份</el-button>
      </div>

      <el-table v-loading="loading" :data="dataList" border>
        <el-table-column label="备份文件名" align="center" prop="name" />
        <el-table-column label="操作" align="center" width="200">
          <template slot-scope="scope">
            <el-button type="primary" size="mini" @click="handleRestore(scope.row)">还原</el-button>
          </template>
        </el-table-column>
      </el-table>

      <pagination
        v-show="total > 0"
        :total="total"
        :page.sync="queryParams.pageNum"
        :limit.sync="queryParams.pageSize"
        @pagination="getList"
      />
    </el-card>
  </div>
</template>

<script>
import { getBackup, backup, restore } from "@/api/operation";

export default {
  name: "Weihu",
  data() {
    return {
      loading: false,
      dataList: [],
      total: 0,
      queryParams: {
        pageNum: 1,
        pageSize: 10
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    async getList() {
      this.loading = true;
      try {
        const res = await getBackup(this.queryParams);
        this.dataList = (res.rows || []).map(name => ({ name }));
        this.total = res.total || 0;
      } finally {
        this.loading = false;
      }
    },
    async handleBackup() {
      try {
        await backup();
        this.$message.success("备份成功");
        this.getList();
      } catch (e) {
        this.$message.error("备份失败");
      }
    },
    async handleRestore(row) {
      try {
        await this.$confirm('确定要还原该备份吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        });
        await restore(row.name);
        this.$message.success("还原成功");
      } catch (e) {
        if (e !== 'cancel') {
          this.$message.error("还原失败");
        }
      }
    }
  }
};
</script>

<style scoped>
.toolbar {
  margin-bottom: 15px;
}
</style>
