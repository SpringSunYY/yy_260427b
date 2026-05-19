<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="关键词" prop="keyWord">
        <el-input
          v-model="queryParams.keyWord"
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

    <el-table v-loading="loading" :data="maodunList" @selection-change="handleSelectionChange">
      <el-table-column label="案件标题" align="center" prop="title"/>
      <el-table-column label="案件来源" align="center" prop="source">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.maodun_source" :value="scope.row.source"/>
        </template>
      </el-table-column>
      <el-table-column label="案件缘由" align="center" prop="reason">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.maodun_reason" :value="scope.row.reason"/>
        </template>
      </el-table-column>
      <el-table-column label="调节主体" align="center" prop="body"/>
      <el-table-column label="进展情况" align="center" prop="evolve">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.maodun_evolve" :value="scope.row.evolve"/>
        </template>
      </el-table-column>
      <el-table-column label="是否显示" align="center" prop="status" width="100">
        <template slot-scope="scope">
          <el-switch
            v-model="scope.row.status"
            active-value="0"
            inactive-value="1"
            @change="handleStatusChange(scope.row)"
          ></el-switch>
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

    <!-- 添加或修改矛盾调解对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="案件标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入案件标题"/>
        </el-form-item>
        <el-form-item label="案件来源" prop="source">
          <el-select v-model="form.source" placeholder="请选择案件来源">
            <el-option
              v-for="dict in dict.type.maodun_source"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="案件缘由" prop="reason">
          <el-select v-model="form.reason" placeholder="请选择案件缘由">
            <el-option
              v-for="dict in dict.type.maodun_reason"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="调节主体" prop="body">
          <el-input v-model="form.body" placeholder="请输入调节主体"/>
        </el-form-item>
        <el-form-item label="进展情况" prop="evolve">
          <el-select v-model="form.evolve" placeholder="请选择进展情况">
            <el-option
              v-for="dict in dict.type.maodun_evolve"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="调解情况">
          <editor v-model="form.basic" :min-height="192"/>
        </el-form-item>
        <el-form-item label="是否显示">
          <el-radio-group v-model="form.status">
            <el-radio
              v-for="dict in dict.type.is_yes_no"
              :key="dict.value"
              :label="dict.value"
            >{{ dict.label }}
            </el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="资料上传">
          <MinIoFileUpload v-model="form" :form-data="form" photo-field="file" file-field="filePath"/>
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
import {addMaodun, delMaodun, getMaodun, listMaodun, updateMaodun} from "@/api/country/maodun";

export default {
  name: "Maodun",
  dicts: ['is_yes_no', 'maodun_evolve', 'maodun_source', 'maodun_reason'],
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
      // 矛盾调解表格数据
      maodunList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        title: null,
        source: null,
        reason: null,
        body: null,
        evolve: null,
        basic: null,
        measure: null,
        status: null,
        file: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        title: [
          {required: true, message: "案件标题不能为空", trigger: "blur"}
        ],
        source: [
          {required: true, message: "案件来源不能为空", trigger: "change"}
        ],
        reason: [
          {required: true, message: "案件缘由不能为空", trigger: "change"}
        ],
        body: [
          {required: true, message: "调节主体不能为空", trigger: "blur"}
        ],
        evolve: [
          {required: true, message: "进展情况不能为空", trigger: "change"}
        ],
        basic: [
          {required: true, message: "调解情况不能为空", trigger: "blur"}
        ],
        status: [
          {required: true, message: "是否显示不能为空", trigger: "blur"}
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询矛盾调解列表 */
    getList() {
      this.loading = true;
      listMaodun(this.queryParams).then(response => {
        this.maodunList = response.rows;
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
        title: null,
        source: null,
        reason: null,
        body: null,
        evolve: null,
        basic: null,
        measure: null,
        status: "0",
        file: null,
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
      this.title = "添加矛盾调解";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getMaodun(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改矛盾调解";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateMaodun(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addMaodun(this.form).then(response => {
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
      this.$modal.confirm('是否确认删除矛盾调解编号为"' + ids + '"的数据项？').then(function () {
        return delMaodun(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {
      });
    },
    /** 状态切换 */
    handleStatusChange(row) {
      updateMaodun(row).then(response => {
        this.$modal.msgSuccess("状态修改成功");
      });
    }
  }
};
</script>
