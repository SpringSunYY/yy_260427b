<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="关键词" prop="word">
        <el-input
          v-model="queryParams.word"
          placeholder="请输入关键词"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
        >新增
        </el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="civilizationList" @selection-change="handleSelectionChange">
      <el-table-column label="实践标题" align="center" prop="practiceTitle"/>
      <el-table-column label="实践内容" align="center" prop="practicalContent"/>
      <el-table-column label="实践时间" align="center" prop="practiceTime" width="180">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.practiceTime, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
          >修改
          </el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
          >删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改文明实践对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="实践标题" prop="practiceTitle">
          <el-input v-model="form.practiceTitle" placeholder="请输入实践标题"/>
        </el-form-item>
        <el-form-item label="实践时间" prop="practiceTime">
          <el-date-picker clearable
                          v-model="form.practiceTime"
                          type="date"
                          value-format="yyyy-MM-dd"
                          placeholder="请选择实践时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="实践内容">
          <editor v-model="form.practicalContent" :min-height="192"/>
        </el-form-item>
        <el-form-item label="文件路径">
          <MinIoFileUpload v-model="form" :form-data="form" photo-field="practicalFileurl" file-field="filePath"/>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  addCivilization,
  delCivilization,
  getCivilization,
  listCivilization,
  updateCivilization
} from "@/api/civilization/civilization";

export default {
  name: "Civilization",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 文明实践表格数据
      civilizationList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        practiceTitle: null,
        practicalContent: null,
        practiceTime: null,
        practicalFileurl: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        practiceTitle: [
          {required: true, message: "实践标题不能为空", trigger: "blur"}
        ],
        practiceTime: [
          {required: true, message: "实践时间不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询文明实践列表 */
    getList() {
      this.loading = true;
      listCivilization(this.queryParams).then(response => {
        this.civilizationList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        practiceTitle: null,
        practicalContent: null,
        practiceTime: null,
        practicalFileurl: null,
        createTime: null,
        updateTime: null
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加文明实践";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getCivilization(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改文明实践";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateCivilization(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addCivilization(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除文明实践编号为"' + ids + '"的数据项？').then(function () {
        return delCivilization(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
  }
};
</script>
