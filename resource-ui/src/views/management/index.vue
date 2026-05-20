<template>
  <div class="app-container">
    <el-card>
      <el-form ref="formRef" :model="form" label-width="200px" label-position="right">
        <el-form-item label="触屏端首页数据刷新频率(S)">
          <el-input v-model="form.indexRefresh" style="width: 200px" />
        </el-form-item>

        <el-form-item label="大数据端数据刷新频率(S)">
          <el-input v-model="form.bigDataRefresh" style="width: 200px" />
        </el-form-item>
      </el-form>

      <div style="text-align: center;">
        <el-button type="primary" @click="handleClick">保存</el-button>
      </div>
    </el-card>
  </div>
</template>

<script>
import { list, update } from "@/api/operation";

export default {
  name: "ManagementIndex",
  data() {
    return {
      form: {},
      change: true
    };
  },
  created() {
    this.getProductPage();
  },
  methods: {
    async getProductPage() {
      const res = await list();
      const data = res.rows || [];
      this.form = data[0] || {};
    },
    async handleClick() {
      if (!this.change) return;
      this.change = false;
      await update(this.form);
      this.change = true;
      this.$message.success("修改成功");
      this.getProductPage();
    }
  }
};
</script>
