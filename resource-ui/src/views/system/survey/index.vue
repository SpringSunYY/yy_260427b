<template>
  <div class="app-container">
    <el-form ref="form" :model="form" :rules="rules" label-width="100px">
      <el-form-item label="概况内容" prop="surveyContent">
        <editor v-model="form.surveyContent" :min-height="300" />
      </el-form-item>
      <el-form-item label="最后更新时间">
        <span>{{ form.updateTime || '未设置' }}</span>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" size="mini" @click="submitForm">保存</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script>
import { getSurvey, updateSurvey } from "@/api/village/survey";

export default {
  name: "Survey",
  data() {
    return {
      form: {
        surveyContent: undefined,
        updateTime: undefined
      },
      rules: {
        surveyContent: [{ required: true, message: "概况内容不能为空", trigger: "blur" }]
      }
    };
  },
  created() {
    this.getSurvey();
  },
  methods: {
    getSurvey() {
      getSurvey().then(response => {
        if (response.data) {
          this.form.surveyContent = response.data.surveyContent;
          this.form.updateTime = response.data.updateTime;
        }
      });
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          updateSurvey({ surveyContent: this.form.surveyContent }).then(response => {
            this.$modal.msgSuccess("保存成功");
            this.getSurvey();
          });
        }
      });
    }
  }
};
</script>
